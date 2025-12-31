package menus;

import exceptions.DomainException;
import models.Policy;
import services.PoliciesService;

import java.util.List;

public class PoliciesMenu extends AbstractMenu {
    private final PoliciesService policiesService;

    public PoliciesMenu(PoliciesService policiesService) {
        this.policiesService = policiesService;
    }

    private void displayAll() {
        System.out.println("POLITICAS CADASTRADAS");
        List<Policy> policies = policiesService.getPolicies();

        if (policies.isEmpty()) {
            System.out.println("NENHUMA POLITICA CADASTRADA!");
            return;
        }

        for (int i = 0; i < policies.size(); i++)
            System.out.printf("%d - %s", i, policies.get(i));

        System.out.println("===");
    }

    private void addPolicy() {
        System.out.print("INSIRA O NOME DA POLITICA: ");
        String name = sc.nextLine();
        System.out.print("INSIRA O TEMPO DE TOLERANCIA DA POLITICA: ");
        int noticeTime = Integer.parseInt(sc.nextLine());
        System.out.print("INSIRA A MULTA DA POLITICA: ");
        double fine = Double.parseDouble(sc.nextLine());

        try {
            Policy policy = new Policy(name, noticeTime, fine);
            policiesService.add(policy);
            System.out.println("POLITICA CADASTRADA COM SUCESSO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removePolicy() {
        System.out.println("INSIRA O ÍNDICE DA POLITICA A SER REMOVIDA (CONSULTE VER TODAS AS POLITICAS SE NECESSÁRIO)");
        int idx = Integer.parseInt(sc.nextLine());
        try {
            policiesService.remove(idx);
            System.out.println("POLITICA REMOVIDA COM SUCESSO!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("ÍNDICE DE POLITICA INVALIDO!");
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void handle() {
        while (true) {
            System.out.println("""
                    === MENU POLITICAS DE CANCELAMENTO ===
                    0 - SAIR
                    1 - VER POLITICAS
                    2 - CADASTRAR POLITICA
                    3 - REMOVER POLITICA
                    """);
            option = Integer.parseInt(sc.nextLine());
            switch (option) {
                case 0 -> {
                    return;
                }
                case 1 -> displayAll();
                case 2 -> addPolicy();
                case 3 -> removePolicy();
                default -> System.out.println("OPÇÃO INVALIDA!");
            }
        }
    }
}
