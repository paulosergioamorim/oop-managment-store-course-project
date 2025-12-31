package menus;

import exceptions.DomainException;
import models.Job;
import models.Resource;
import services.JobsService;
import services.ResourcesService;

import java.util.List;

public class JobsMenu extends AbstractMenu {
    private final JobsService jobsService;
    private final ResourcesService resourcesService;

    public JobsMenu(JobsService jobsService, ResourcesService resourcesService) {
        this.jobsService = jobsService;
        this.resourcesService = resourcesService;
    }

    private void displayAll() {
        System.out.println("SERVIÇOS CADASTRADOS");
        List<Job> jobs = jobsService.getJobs();

        if (jobs.isEmpty()) {
            System.out.println("NENHUM SERVIÇO CADASTRADO!");
            return;
        }

        for (int i = 0; i < jobs.size(); i++)
            System.out.printf("%d - %s", i, jobs.get(i));

        System.out.println("===");
    }

    private void addJob() {
        System.out.print("INSIRA O NOME DO SERVIÇO: ");
        String name = sc.nextLine();
        System.out.print("INSIRA O TEMPO ESTIMADO DO SERVIÇO (HORAS): ");
        int estimatedTime = Integer.parseInt(sc.nextLine());
        System.out.print("INSIRA O PREÇO DO SERVIÇO: ");
        double price = Double.parseDouble(sc.nextLine());

        try {
            Job job = new Job(name, estimatedTime, price);
            jobsService.add(job);
            System.out.println("SERVIÇO CADASTRADO COM SUCESSO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeJob() {
        System.out.println("INSIRA O ÍNDICE DO SERVIÇO A SER REMOVIDO (CONSULTE VER TODOS OS SERVIÇOS SE NECESSÁRIO)");
        int idx = Integer.parseInt(sc.nextLine());
        try {
            jobsService.remove(idx);
            System.out.println("SERVIÇO REMOVIDO COM SUCESSO!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE DE SERVIÇO INVALIDO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private void addResourceJob() {
        System.out.println("INSIRA O ÍNDICE DO SERVIÇO: ");
        int idx1 = Integer.parseInt(sc.nextLine());
        System.out.println("INSIRA O ÍNDICE DO RECURSO: ");
        int idx2 = Integer.parseInt(sc.nextLine());
        System.out.println("INSIRA A QUANTIDADE DE UNIDADES QUE ESSE SERVIÇO USA DO RECURSO: ");
        int usingCount = Integer.parseInt(sc.nextLine());

        try {
            Job job = jobsService.getJobByIdx(idx1);
            Resource resource = resourcesService.getResourceByIdx(idx2);
            job.addResource(resource, usingCount);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE INVÁLIDO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeResourceJob() {
        System.out.println("INSIRA O ÍNDICE DO SERVIÇO: ");
        int idx1 = Integer.parseInt(sc.nextLine());
        System.out.println("INSIRA O ÍNDICE DO RECURSO: ");
        int idx2 = Integer.parseInt(sc.nextLine());

        try {
            Job job = jobsService.getJobByIdx(idx1);
            Resource resource = resourcesService.getResourceByIdx(idx2);
            job.removeResource(resource);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE INVÁLIDO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void handle() {
        while (true) {
            System.out.println("""
                    === MENU SERVIÇOS ===
                    0 - SAIR
                    1 - VER SERVIÇOS
                    2 - CADASTRAR SERVIÇOS
                    3 - REMOVER SERVIÇOS
                    4 - ADICIONAR RECURSO COMO DEPENDENTE EM UM SERVIÇO
                    5 - REMOVER RECURSO COMO DEPENDENTE EM UM SERVIÇO
                    """);
            option = Integer.parseInt(sc.nextLine());
            switch (option) {
                case 0 -> {
                    return;
                }
                case 1 -> displayAll();
                case 2 -> addJob();
                case 3 -> removeJob();
                case 4 -> addResourceJob();
                case 5 -> removeResourceJob();
                default -> System.out.println("OPÇÃO INVALIDA!");
            }
        }
    }
}
