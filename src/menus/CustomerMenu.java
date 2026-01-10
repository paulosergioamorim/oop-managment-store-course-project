package menus;

import exceptions.DomainException;
import models.*;
import services.AuthService;
import services.JobsService;
import services.SchedulingsService;
import services.UsersService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class CustomerMenu extends AbstractMenu {
    private final AuthService authService;
    private final JobsService jobsService;
    private final SchedulingsService schedulingsService;
    private final UsersService usersService;

    public CustomerMenu(AuthService authService, JobsService jobsService, SchedulingsService schedulingsService, UsersService usersService) {
        this.authService = authService;
        this.jobsService = jobsService;
        this.schedulingsService = schedulingsService;
        this.usersService = usersService;
    }

    private Customer getCustomer() {
        return (Customer) authService.getCurrentUser();
    }

    private void displayMySchedulings() {
        System.out.println("MEUS AGENDAMENTOS:");
        List<Scheduling> list = schedulingsService.getSchedulingsByCustomer(getCustomer());

        if (list.isEmpty()) {
            System.out.println("NENHUM AGENDAMENTO ENCONTRADO.");
        } else {
            for (int i = 0; i < list.size(); i++) {
                Scheduling s = list.get(i);
                System.out.printf("%d - %s | %s | %s | Status: %s\n", i, s.getStartDateTime().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")), s.getJob().getName(), s.getProfessional().getName(), s.getStatus());
            }
        }
    }

    private void requestScheduling() {
        System.out.println("=== SOLICITAR AGENDAMENTO ===");

        List<Job> jobs = jobsService.getJobs();
        if (jobs.isEmpty()) {
            System.out.println("NENHUM SERVIÇO DISPONÍVEL NO SISTEMA.");
            return;
        }

        for (int i = 0; i < jobs.size(); i++) System.out.printf("%d - %s\n", i, jobs.get(i));
        System.out.print("SELECIONE O ÍNDICE DO SERVIÇO: ");

        try {
            int jobIdx = Integer.parseInt(sc.nextLine());
            Job selectedJob = jobsService.getJobByIdx(jobIdx);

            List<Professional> availablePros = usersService.getProfessionalsByJob(selectedJob);

            if (availablePros.isEmpty()) {
                System.out.println("NENHUM PROFISSIONAL REALIZA ESSE SERVIÇO NO MOMENTO.");
                return;
            }

            System.out.println("PROFISSIONAIS DISPONÍVEIS PARA " + selectedJob.getName() + ":");
            for (int i = 0; i < availablePros.size(); i++) {
                Professional p = availablePros.get(i);
                System.out.printf("%d - %s (R$ %.2f)\n", i, p.getName(), selectedJob.getPrice());
                System.out.println("\tDisponibilidades Semanais:");
                for (Availability a : p.getAvailabilities()) System.out.printf("\t%d -> %s\n", i, a);
            }

            System.out.print("SELECIONE O ÍNDICE DO PROFISSIONAL: ");
            int proIdx = Integer.parseInt(sc.nextLine());
            Professional selectedPro = availablePros.get(proIdx);

            System.out.print("DIGITE A DATA E HORA DESEJADA (dd/MM/yyyy HH:mm): ");
            String dateStr = sc.nextLine();
            LocalDateTime startDateTime = LocalDateTime.parse(dateStr, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

            LocalDateTime endDateTime = startDateTime.plusHours(selectedJob.getEstimatedTime());

            if (!selectedPro.checkAvailability(startDateTime, selectedJob.getEstimatedTime())) {
                System.out.println("O PROFISSIONAL NÃO ATENDE NESTE DIA DA SEMANA OU HORÁRIO.");
                return;
            }

            System.out.print("É URGENTE? (s/n): ");
            boolean isUrgent = sc.nextLine().equalsIgnoreCase("s");

            Scheduling newScheduling = new Scheduling(isUrgent, startDateTime, endDateTime, selectedPro, getCustomer(), selectedJob);

            schedulingsService.add(newScheduling);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE INVÁLIDO.");
        } catch (NumberFormatException | DateTimeParseException e) {
            System.out.println("ENTRADA INVÁLIDA (VERIFIQUE O FORMATO DA DATA).");
        } catch (DomainException e) {
            System.out.println("ERRO AO AGENDAR: " + e.getMessage());
        }
    }

    private void cancelScheduling() {
        displayMySchedulings();
        System.out.print("SELECIONE O ÍNDICE DO AGENDAMENTO PARA CANCELAR: ");
        try {
            int idx = Integer.parseInt(sc.nextLine());
            List<Scheduling> list = schedulingsService.getSchedulingsByCustomer(getCustomer());
            Scheduling s = list.get(idx);
            s.cancel();
            System.out.println("AGENDAMENTO CANCELADO.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void finalizeScheduling() {
        displayMySchedulings();
        System.out.print("SELECIONE O ÍNDICE DO AGENDAMENTO PARA FINALIZAR (SOMENTE CONFIRMADOS): ");
        try {
            int idx = Integer.parseInt(sc.nextLine());
            List<Scheduling> list = schedulingsService.getSchedulingsByCustomer(getCustomer());
            Scheduling s = list.get(idx);

            if (s.getStatus() == SchedulingStatus.CONFIRMADO) {
                s.finalize();
                System.out.println("AGENDAMENTO FINALIZADO COM SUCESSO. OBRIGADO!");
            } else {
                System.out.println("APENAS AGENDAMENTOS CONFIRMADOS PODEM SER FINALIZADOS PELO CLIENTE.");
            }
        } catch (Exception e) {
            System.out.println("OPERAÇÃO INVÁLIDA.");
        }
    }

    private void realizePayment() throws DomainException{
        Customer c = getCustomer();

        if (c.getTotalBilling() <= 0) {
            System.out.println("NADA A PAGAR");
            return;
        }

        System.out.println("VALOR TOTAL DA CONTA (A PAGAR): R$" + c.getTotalBilling());
        System.out.println("DIGITE O VALOR A SER PAGO: ");
        Double value = Double.parseDouble(sc.nextLine());

        if (value <= 0) {
            System.out.println("O valor a ser pago deve ser positivo");
            return;
        }

        if (value > c.getTotalBilling()) {
            System.out.println("O VALOR FORNECIDO É MAIOR DO QUE A CONTA. TROCO: " + (value - c.getTotalBilling()));
            c.setTotalBilling(0);
            return;
        }

        c.setTotalBilling(c.getTotalBilling() - value);
    }

    @Override
    public void handle() {
        while (true) {
            System.out.printf("""
                    === MENU DE CLIENTE ===
                    BEM-VINDO, %s!
                    OPÇÕES GERAIS:
                    0 - REALIZAR LOGOUT
                    1 - VER MEUS AGENDAMENTOS
                    2 - REALIZAR AGENDAMENTO
                    3 - CANCELAR AGENDAMENTO
                    4 - MARCAR AGENDAMENTO COMO FINALIZADO
                    5 - REALIZAR PAGAMENTO
                    """, authService.getCurrentUser());

            try {
                option = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("OPÇÃO INVÁLIDA");
                continue;
            }

            switch (option) {
                case 0 -> {
                    authService.signOut();
                    return;
                }
                case 1 -> displayMySchedulings();
                case 2 -> requestScheduling();
                case 3 -> cancelScheduling();
                case 4 -> finalizeScheduling();
                case 5 -> realizePayment();
                default -> System.out.println("OPÇÃO INVÁLIDA!");
            }
        }
    }
}