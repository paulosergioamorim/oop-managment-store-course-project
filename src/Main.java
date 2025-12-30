import exceptions.DomainException;
import models.*;
import services.AuthService;

import java.io.Console;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private final static List<User> users = new ArrayList<>();
    private final static List<Resource> resources = new ArrayList<>();
    private final static List<Job> jobs = new ArrayList<>();
    private final static List<JobUseResource> jobUseResources = new ArrayList<>();
    private final static List<Scheduling> schedulings = new ArrayList<>();
    private final static List<ResourceStock> resourceStocks = new ArrayList<>();
    private final static List<Policy> policies = new ArrayList<>();
    private final static Scanner sc = new Scanner(System.in);
    private final static Console console = System.console();
    private final static AuthService authService = new AuthService(users);

    public static boolean isTimeSlotFree(Professional prof, LocalDateTime newStart, LocalDateTime newEnd) {
        return schedulings.stream().filter(s -> s.getProfessional().equals(prof)).filter(s -> s.getStatus() != SchedulingStatus.CANCELADO).noneMatch(s -> newStart.isBefore(s.getEndDateTime()) && s.getStartDateTime().isBefore(newEnd));
    }

    private static String readPassword() {
        String password;

        if (console == null) {
            System.out.print("DIGITE SUA SENHA: ");
            password = sc.nextLine();
        } else {
            char[] passwordBytes = console
                    .readPassword("DIGITE SUA SENHA: ");
            password = new String(passwordBytes);
        }

        return password;
    }

    private static void signIn() {
        System.out.print("DIGITE SEU EMAIL: ");
        String email = sc.nextLine();
        String password = readPassword();

        try {
            authService.signIn(email, password);
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void signUp() {
        System.out.print("DIGITE SEU NOME: ");
        String name = sc.nextLine();
        System.out.print("DIGITE SEU EMAIL: ");
        String email = sc.nextLine();
        System.out.print("DIGITE SEU CPF: ");
        String cpf = sc.nextLine();
        String password = readPassword();

        try {
            User user = new Customer(name, cpf, email, password);
            authService.signUp(user);
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void customerMenu() {
        int option;

        while(true) {
            System.out.printf("""
                    === MENU DE CLIENTE ===
                    BEM-VINDO, %s!
                    OPÇÕES GERAIS:
                    0 - REALIZAR LOGOUT
                    1 - VER MEUS AGENDAMENTOS
                    2 - REALIZAR AGENDAMENTO
                    """, authService.getCurrentUser());
            option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 0 -> {
                    authService.signOut();
                    return;
                }
                default -> {

                }
            }
        }
    }

    private static void professionalMenu() {
        int option;

        while(true) {
            System.out.printf("""
                    === MENU DE PROFISSIONAL ===
                    BEM-VINDO, %s!
                    OPÇÕES:
                    0 - REALIZAR LOGOUT
                    1 - VER MEUS AGENDAMENTOS
                    2 - DEFINIR QUAIS SERVICOS EU EXECUTO
                    3 - DEFINIR MINHA POLITICA DE CANCELAMENTO
                    """, authService.getCurrentUser());
            option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 0 -> {
                    authService.signOut();
                    return;
                }
                default -> {

                }
            }
        }
    }

    private static void adminMenu() {
        int option;

        while(true) {
            System.out.printf("""
                    === MENU DE ADMIN ===
                    BEM-VINDO, %s!
                    OPÇÕES:
                    0 - REALIZAR LOGOUT
                    1 - MENU PROFISSIONAIS
                    2 - MENU SERVICOS
                    3 - MENU RECURSOS
                    4 - MENU POLITICAS
                    """, authService.getCurrentUser());
            option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 0 -> {
                    authService.signOut();
                    return;
                }
                default -> {

                }
            }
        }
    }

    private static void noUserMenu() {
        int option;
        System.out.println("""
                        === MENU ===
                        0 - SAIR DO SISTEMA
                        1 - LOGIN
                        2 - CADASTRO (PARA CLIENTES)
                        """);
        option = Integer.parseInt(sc.nextLine());

        switch (option) {
            case 0 -> System.exit(0);
            case 1 -> signIn();
            case 2 -> signUp();
            default -> System.out.println("OPCAO INVALIDA!");
        }
    }


    public static void main(String[] args) {
        try {
            Admin admin = new Admin("ADMIN", "000.000.000-00", "admin@gmail.com", "admin");
            users.add(admin);
        } catch (DomainException e) {
            throw new RuntimeException(e);
        }

        // noinspection InfiniteLoopStatement
        while (true) {
            if (!authService.isLogged())
                noUserMenu();

            if (authService.getCurrentUser() instanceof Customer)
                customerMenu();

            else if (authService.getCurrentUser() instanceof Professional)
                professionalMenu();

            else if (authService.getCurrentUser() instanceof Admin)
                adminMenu();
        }
    }
}
