import exceptions.DomainException;
import menus.*;
import models.Admin;
import models.Availability;
import models.Customer;
import models.Professional;
import services.*;

import java.time.DayOfWeek;
import java.util.List;

public class Main {
    private final static UsersService usersService = new UsersService();
    private final static PoliciesService policiesService = new PoliciesService(usersService);
    private final static AuthService authService = new AuthService(usersService);
    private final static SchedulingsService schedulingServices = new SchedulingsService(usersService);
    private final static JobsService jobsService = new JobsService(usersService, schedulingServices);
    private final static ResourcesService resourcesService = new ResourcesService(jobsService);

    private final static PoliciesMenu policiesMenu = new PoliciesMenu(policiesService);
    private final static NoUserMenu noUserMenu = new NoUserMenu(authService);
    private final static CustomerMenu customerMenu = new CustomerMenu(authService);
    private final static ProfessionalMenu professionalMenu = new ProfessionalMenu(authService, schedulingServices, jobsService, policiesService);
    private final static ResourcesMenu resourcesMenu = new ResourcesMenu(resourcesService);
    private final static JobsMenu jobsMenu = new JobsMenu(jobsService, resourcesService);
    private final static AdminMenu adminMenu = new AdminMenu(authService, policiesMenu, resourcesMenu, jobsMenu);

    private static void seed() {
        try {
            System.out.println("---- PREPARANDO AMBIENTE (SERVIÇOS DOMÉSTICOS) ----");

            // 1. Administrador
            Admin admin = new Admin("ADMIN", "000.000.000-00", "admin@gmail.com", "admin");

            // 2. Clientes (Quem contrata o serviço)
            Customer clara = new Customer("Clara Silva", "111.111.111-11", "clara@gmail.com", "clara");
            Customer roberto = new Customer("Roberto Costa", "222.222.222-22", "roberto@gmail.com", "roberto");

            // 3. Profissionais e Disponibilidades

            // --- Profissional 1: Encanador (Mário) - Agenda Cheia ---
            // Profissional muito requisitado, com vários horários
            Professional mario = new Professional("Mário Bros", "333.333.333-33", "mario@gmail.com", "mario");

            mario.addAvailability(new Availability(DayOfWeek.MONDAY, 8, 12));  // Amanhã manhã
            mario.addAvailability(new Availability(DayOfWeek.THURSDAY, 13, 18)); // Amanhã tarde
            mario.addAvailability(new Availability(DayOfWeek.THURSDAY, 9, 11));
            mario.addAvailability(new Availability(DayOfWeek.FRIDAY, 8, 17));

            // --- Profissional 2: Diarista (Dona Maria) - Agenda Leve ---
            // Disponível apenas em turnos específicos
            Professional maria = new Professional("Maria Auxiliadora", "444.444.444-44", "maria.limpeza@gmail.com", "maria");

            maria.addAvailability(new Availability(DayOfWeek.MONDAY, 13, 17));
            maria.addAvailability(new Availability(DayOfWeek.WEDNESDAY, 7, 12));

            // --- Profissional 3: Eletricista (Jorge) - Sem Agenda ---
            // Para testar o caso de um profissional cadastrado mas sem horários livres no sistema
            Professional jorge = new Professional("Jorge Eletro", "555.555.555-55", "jorge@gmail.com", "jorge");

            // 4. Persistência
            List.of(admin, clara, roberto, mario, maria, jorge).forEach(usersService::add);

            System.out.println("Dados de serviços domésticos carregados com sucesso!");

        } catch (DomainException e) {
            System.out.println("FALHA AO SEMEAR ENTIDADES!");
            System.out.println(e.getMessage());
            System.exit(1);
        }
    }

    public static void main(String[] args) {
        seed();

        while (true) {
            if (!authService.isLogged()) {
                noUserMenu.handle();
                if (noUserMenu.canExit())
                    break;
            }

            if (authService.getCurrentUser() instanceof Customer) customerMenu.handle();
            else if (authService.getCurrentUser() instanceof Professional) professionalMenu.handle();
            else if (authService.getCurrentUser() instanceof Admin) adminMenu.handle();
        }

        policiesMenu.close();
        noUserMenu.close();
        customerMenu.close();
        professionalMenu.close();
        resourcesMenu.close();
        jobsMenu.close();
        adminMenu.close();
        System.out.println("SAINDO DO SISTEMA!");
    }
}
