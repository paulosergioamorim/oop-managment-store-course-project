package menus;

import exceptions.DomainException;
import models.Resource;
import services.ResourcesService;

import java.util.List;

public class ResourcesMenu extends AbstractMenu {
    private final ResourcesService resourcesService;

    public ResourcesMenu(ResourcesService resourcesService) {
        this.resourcesService = resourcesService;
    }

    public void displayAll() {
        System.out.println("RECURSOS CADASTRADOS");
        List<Resource> resources = resourcesService.getResources();

        if (resources.isEmpty()) {
            System.out.println("NENHUM RECURSO CADASTRADO!");
            return;
        }

        for (int i = 0; i < resources.size(); i++)
            System.out.printf("%d - %s", i, resources.get(i));

        System.out.println("===");
    }

    private void addResource() {
        System.out.print("INSIRA O NOME DO RECURSO: ");
        String name = sc.nextLine();
        System.out.print("INSIRA SE O RECURSO É CONSUMÍVEL (s/n): ");
        String str = sc.nextLine().toLowerCase();
        boolean isConsumable = !str.equals("n");
        System.out.print("INSIRA A QUANTIDADE DE ESTOQUE INICIAL: ");
        int stock = Integer.parseInt(sc.nextLine());

        try {
            Resource resource = new Resource(name, isConsumable, stock);
            resourcesService.add(resource);
            System.out.println("RECURSO CADASTRADO COM SUCESSO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeResource() {
        System.out.println("INSIRA O ÍNDICE DO RECURSO A SER REMOVIDO (CONSULTE VER TODAS OS RECURSOS SE NECESSÁRIO)");
        int idx = Integer.parseInt(sc.nextLine());
        try {
            resourcesService.remove(idx);
            System.out.println("RECURSO REMOVIDO COM SUCESSO!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE DE RECURSO INVALIDO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private void increaseStockResource() {
        System.out.println("INSIRA O ÍNDICE DO RECURSO (CONSULTE VER TODOS OS RECURSOS SE NECESSÁRIO)");
        int idx = Integer.parseInt(sc.nextLine());

        System.out.print("INSIRA A QUANTIDADE A SER ADICIONADA: ");
        int amount = Integer.parseInt(sc.nextLine());

        try {
            Resource resource = resourcesService.getResourceByIdx(idx);
            resource.getStock().increase(amount);
            System.out.println("ESTOQUE AUMENTADO COM SUCESSO!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE DE RECURSO INVALIDO!");
        }
    }

    private void decreaseStockResource() {
        System.out.println("INSIRA O ÍNDICE DO RECURSO (CONSULTE VER TODOS OS RECURSOS SE NECESSÁRIO)");
        int idx = Integer.parseInt(sc.nextLine());
        System.out.print("INSIRA A QUANTIDADE A SER REMOVIDA: ");
        int amount = Integer.parseInt(sc.nextLine());

        try {
            Resource resource = resourcesService.getResourceByIdx(idx);
            int newAmount = resource.getStock().getStock() - amount;
            resource.getStock().setCount(newAmount);
            System.out.println("ESTOQUE DIMINUÍDO COM SUCESSO!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE DE RECURSO INVALIDO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private void defineStockResource() {
        System.out.println("INSIRA O ÍNDICE DO RECURSO (CONSULTE VER TODOS OS RECURSOS SE NECESSÁRIO)");
        int idx = Integer.parseInt(sc.nextLine());
        System.out.print("INSIRA A NOVA QUANTIDADE DE ESTOQUE: ");
        int amount = Integer.parseInt(sc.nextLine());

        try {
            Resource resource = resourcesService.getResourceByIdx(idx);
            resource.getStock().setCount(amount);
            System.out.println("ESTOQUE DEFINIDO COM SUCESSO!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE DE RECURSO INVALIDO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void handle() {
        while (true) {
            System.out.println("""
                    === MENU RECURSOS ===
                    0 - SAIR
                    1 - VER RECURSOS
                    2 - CADASTRAR RECURSO
                    3 - REMOVER RECURSO
                    4 - AUMENTAR O ESTOQUE DE UM RECURSO
                    5 - DIMINUIR O ESTOQUE DE UM RECURSO
                    6 - DEFINIR O ESTOQUE DE UM RECURSO
                    """);
            option = Integer.parseInt(sc.nextLine());
            switch (option) {
                case 0 -> {
                    return;
                }
                case 1 -> displayAll();
                case 2 -> addResource();
                case 3 -> removeResource();
                case 4 -> increaseStockResource();
                case 5 -> decreaseStockResource();
                case 6 -> defineStockResource();
                default -> System.out.println("OPÇÃO INVALIDA!");
            }
        }
    }
}
