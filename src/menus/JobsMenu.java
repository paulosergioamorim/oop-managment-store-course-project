package menus;

import exceptions.DomainException;
import models.Job;
import models.JobUseResource;
import models.Resource;
import services.JobsService;
import services.ResourcesService;

import java.util.List;

public class JobsMenu extends AbstractMenu {
    private final JobsService jobsService;
    private final ResourcesService resourcesService;
    private final Runnable displayResources;

    public JobsMenu(JobsService jobsService, ResourcesService resourcesService, Runnable displayResources) {
        this.jobsService = jobsService;
        this.resourcesService = resourcesService;
        this.displayResources = displayResources;
    }

    private void displayAll() {
        System.out.println("SERVIÇOS CADASTRADOS");
        List<Job> jobs = jobsService.getJobs();

        if (jobs.isEmpty()) {
            System.out.println("NENHUM SERVIÇO CADASTRADO!");
            return;
        }

        for (int i = 0; i < jobs.size(); i++)
            System.out.printf("%d - %s\n", i, jobs.get(i));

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
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeJob() {
        displayAll();
        System.out.print("INSIRA O ÍNDICE DO SERVIÇO A SER REMOVIDO: ");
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
        displayAll();
        System.out.print("INSIRA O ÍNDICE DO SERVIÇO: ");
        int idx1 = Integer.parseInt(sc.nextLine());
        displayResources.run();
        System.out.print("INSIRA O ÍNDICE DO RECURSO: ");
        int idx2 = Integer.parseInt(sc.nextLine());
        System.out.print("INSIRA A QUANTIDADE DE UNIDADES QUE ESSE SERVIÇO USA DO RECURSO: ");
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
        displayAll();
        System.out.print("INSIRA O ÍNDICE DO SERVIÇO: ");
        int idx1 = Integer.parseInt(sc.nextLine());
        System.out.print("INSIRA O ÍNDICE DO RECURSO: ");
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

    private void displayJobUseResources() {
        displayAll();
        System.out.print("INSIRA O ÍNDICE DO SERVIÇO: ");
        int idx1 = Integer.parseInt(sc.nextLine());

        try {
            Job job = jobsService.getJobByIdx(idx1);
            List<JobUseResource> jobResources = job.getUsingResources();

            System.out.println("=== RECURSOS UTILIZADOS ===");
            for (JobUseResource resource : jobResources)
                System.out.printf("%s - QUANTIDADE UTILIZADA: %d\n", resource.getResource().getName(), resource.getUsingCount());
            System.out.println("===");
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
                    6 - VER RECURSOS DEPENDENTES DE UM SERVIÇO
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
                case 6 -> displayJobUseResources();
                default -> System.out.println("OPÇÃO INVALIDA!");
            }
        }
    }
}
