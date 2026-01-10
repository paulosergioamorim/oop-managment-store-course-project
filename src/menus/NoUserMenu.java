package menus;

import exceptions.DomainException;
import models.Customer;
import models.Professional;
import models.User;
import services.AuthService;

public class NoUserMenu extends AbstractMenu {
    private final AuthService authService;

    public NoUserMenu(AuthService authService) {
        this.authService = authService;
    }

    private String readPassword() {
        String password;

        if (console == null) {
            System.out.print("DIGITE SUA SENHA: ");
            password = sc.nextLine();
        } else {
            char[] passwordBytes = console.readPassword("DIGITE SUA SENHA: ");
            password = new String(passwordBytes);
        }

        return password;
    }

    private void signIn() {
        System.out.print("DIGITE SEU EMAIL: ");
        String email = sc.nextLine();
        String password = readPassword();

        try {
            authService.signIn(email, password);
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private void signUp() {
        System.out.print("DIGITE SEU NOME: ");
        String name = sc.nextLine();
        System.out.print("DIGITE SEU EMAIL (NESTE FORMATO algumacoisa@gmail.com): ");
        String email = sc.nextLine();
        System.out.print("DIGITE SEU CPF (NESTE FORMATO 111.222.333-44): ");
        String cpf = sc.nextLine();
        String password = readPassword();
        System.out.println("DIGITE O TIPO DE USUÁRIO ('c' PARA CLIENTE e 'p' PARA PROFISSIONAL): ");
        char userType = Character.toLowerCase(sc.nextLine().charAt(0));

        try {
            User user;

            if (userType == 'p') {
                user = new Professional(name, cpf, email, password);
            } else if (userType == 'c') {
                user = new Customer(name, cpf, email, password);
            } else {
                System.out.println("OPÇÃO INVALIDA!");
                return;
            }

            authService.signUp(user);
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    public boolean canExit() {
        return option == 0;
    }

    public void handle() {
        while (true) {
            System.out.println("""
                    === MENU ===
                    0 - SAIR DO SISTEMA
                    1 - LOGIN
                    2 - CADASTRO
                    """);
            option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 0 -> System.exit(0);
                case 1 -> {
                    signIn();
                    return;
                }
                case 2 -> signUp();
                default -> System.out.println("OPÇÃO INVALIDA!");
            }
        }
    }
}
