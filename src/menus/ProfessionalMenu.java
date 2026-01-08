package menus;

import models.*;
import services.AuthService;
import services.JobsService;
import services.PoliciesService;
import services.SchedulingsService;

import java.time.DayOfWeek;
import java.util.List;

public class ProfessionalMenu extends AbstractMenu {
    private final AuthService authService;
    private final SchedulingsService schedulingsService;
    private final JobsService jobsService;
    private final PoliciesService policiesService;

    public ProfessionalMenu(AuthService authService, SchedulingsService schedulingsService, JobsService jobsService, PoliciesService policiesService) {
        this.authService = authService;
        this.schedulingsService = schedulingsService;
        this.jobsService = jobsService;
        this.policiesService = policiesService;
    }

    private Professional getProfessional() {
        return (Professional) authService.getCurrentUser();
    }

    private void displayAvailabilities() {
        System.out.println("MINHAS DISPONIBILIDADES:");
        List<Availability> list = getProfessional().getAvailabilities();
        if (list.isEmpty()) System.out.println("NENHUMA DISPONIBILIDADE CADASTRADA.");
        else for (int i = 0; i < list.size(); i++) System.out.printf("%d - %s\n", i, list.get(i));
    }

    private void addAvailability() {
        System.out.println("ADICIONAR DISPONIBILIDADE");
        System.out.println("SELECIONE O DIA DA SEMANA (1-SEGUNDA ... 7-DOMINGO): ");
        int day = Integer.parseInt(sc.nextLine());
        System.out.println("HORA DE INICIO (0-23): ");
        int start = Integer.parseInt(sc.nextLine());
        System.out.println("HORA DE FIM (0-23): ");
        int end = Integer.parseInt(sc.nextLine());

        try {
            DayOfWeek dayOfWeek = DayOfWeek.of(day);
            Availability avaliability = new Availability(dayOfWeek, start, end);
            getProfessional().addAvailability(avaliability);
            System.out.println("DISPONIBILIDADE ADICIONADA!");
        } catch (Exception e) {
            System.out.println("DADOS INVÁLIDOS: " + e.getMessage());
        }
    }

    private void removeAvailability() {
        displayAvailabilities();
        System.out.println("SELECIONE O ÍNDICE PARA REMOVER:");
        int idx = Integer.parseInt(sc.nextLine());
        try {
            Availability a = getProfessional().getAvailabilities().get(idx);
            getProfessional().removeAvailability(a);
            System.out.println("REMOVIDO COM SUCESSO.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE INVÁLIDO.");
        }
    }

    private void displayMyJobs() {
        System.out.println("SERVIÇOS QUE EXECUTO:");
        List<Job> jobs = getProfessional().getJobs();
        if (jobs.isEmpty()) System.out.println("NENHUM SERVIÇO ATRIBUÍDO.");
        else for (int i = 0; i < jobs.size(); i++) System.out.printf("%d - %s\n", i, jobs.get(i).getName());
    }

    private void addMyJob() {
        System.out.println("SERVIÇOS DISPONÍVEIS NO SISTEMA:");
        List<Job> allJobs = jobsService.getJobs();
        for (int i = 0; i < allJobs.size(); i++) System.out.printf("%d - %s\n", i, allJobs.get(i).getName());
        System.out.println("SELECIONE O ÍNDICE DO SERVIÇO PARA ADICIONAR:");
        int idx = Integer.parseInt(sc.nextLine());
        try {
            Job job = jobsService.getJobByIdx(idx);
            if (getProfessional().canExecuteJob(job)) System.out.println("VOCÊ JÁ EXECUTA ESSE SERVIÇO.");
            else {
                getProfessional().getJobs().add(job);
                System.out.println("SERVIÇO ADICIONADO AO SEU PERFIL.");
            }
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE INVÁLIDO.");
        }
    }

    private void removeMyJob() {
        displayMyJobs();
        System.out.println("SELECIONE O ÍNDICE DO SERVIÇO PARA REMOVER:");
        int idx = Integer.parseInt(sc.nextLine());
        try {
            getProfessional().getJobs().remove(idx);
            System.out.println("SERVIÇO REMOVIDO DO SEU PERFIL.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE INVÁLIDO.");
        }
    }

    private void displaySchedulings() {
        System.out.println("MEUS AGENDAMENTOS:");
        List<Scheduling> list = schedulingsService.getSchedulingsByProfessional(getProfessional());
        if (list.isEmpty()) System.out.println("NENHUM AGENDAMENTO ENCONTRADO.");
        else for (int i = 0; i < list.size(); i++) {
            Scheduling scheduling = list.get(i);
            System.out.printf("%d - %scheduling", i, scheduling);
        }
    }

    private void confirmScheduling() {
        displaySchedulings();
        System.out.println("SELECIONE O ÍNDICE DO AGENDAMENTO PARA CONFIRMAR:");
        int idx = Integer.parseInt(sc.nextLine());
        try {
            Professional professional = getProfessional();
            List<Scheduling> list = schedulingsService.getSchedulingsByProfessional(professional);
            Scheduling s = list.get(idx);
            s.confirm();
            professional.setBilling(professional.getBilling() + s.getJob().getPrice() + s.getExtra());
            System.out.println("AGENDAMENTO PROCESSADO. STATUS ATUAL: " + s.getStatus());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE INVÁLIDO.");
        }
    }

    private void rejectScheduling() {
        displaySchedulings();
        System.out.println("SELECIONE O ÍNDICE DO AGENDAMENTO PARA REJEITAR:");
        int idx = Integer.parseInt(sc.nextLine());
        try {
            List<Scheduling> list = schedulingsService.getSchedulingsByProfessional(getProfessional());
            Scheduling s = list.get(idx);
            s.reject();
            System.out.println("AGENDAMENTO REJEITADO.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE INVÁLIDO.");
        }
    }

    private void definePolicy() {
        System.out.println("POLÍTICAS DISPONÍVEIS:");
        List<Policy> policies = policiesService.getPolicies();
        for (int i = 0; i < policies.size(); i++) System.out.printf("%d - %s\n", i, policies.get(i));
        System.out.println("SELECIONE O ÍNDICE DA POLÍTICA:");
        int idx = Integer.parseInt(sc.nextLine());
        try {
            Policy p = policies.get(idx);
            getProfessional().setPolicy(p);
            System.out.println("POLÍTICA DEFINIDA COM SUCESSO.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE INVÁLIDO.");
        }
    }

    private void viewPolicy() {
        Policy p = getProfessional().getPolicy();
        if (p == null) System.out.println("NENHUMA POLÍTICA DEFINIDA.");
        else System.out.println("SUA POLÍTICA ATUAL: " + p);
    }

    @Override
    public void handle() {
        while (true) {
            System.out.printf("""
                    === MENU DE PROFISSIONAL ===
                    BEM-VINDO, %s!
                    OPÇÕES:
                    0 - REALIZAR LOGOUT
                    1 - VER MEUS AGENDAMENTOS
                    2 - VER MINHAS DISPONIBILIDADES
                    3 - ADICIONAR DISPONIBILIDADE
                    4 - REMOVER DISPONIBILIDADE
                    5 - VER SERVIÇOS QUE EXECUTO
                    6 - ADICIONAR UM SERVIÇO QUE EXECUTO
                    7 - REMOVER SERVIÇO QUE EXECUTO
                    8 - CONFIRMAR AGENDAMENTO
                    9 - REJEITAR AGENDAMENTO
                    10 - DEFINIR MINHA POLITICA DE CANCELAMENTO
                    11 - VER MINHA POLÍTICA DE CANCELAMENTO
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
                case 1 -> displaySchedulings();
                case 2 -> displayAvailabilities();
                case 3 -> addAvailability();
                case 4 -> removeAvailability();
                case 5 -> displayMyJobs();
                case 6 -> addMyJob();
                case 7 -> removeMyJob();
                case 8 -> confirmScheduling();
                case 9 -> rejectScheduling();
                case 10 -> definePolicy();
                case 11 -> viewPolicy();
                default -> System.out.println("OPÇÃO INVÁLIDA!");
            }
        }
    }
}