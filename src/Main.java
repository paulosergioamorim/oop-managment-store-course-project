import exceptions.DomainException;
import menus.*;
import models.*;
import services.*;

public class Main {
    private final static UsersService usersService = new UsersService();
    private final static PoliciesService policiesService = new PoliciesService(usersService);
    private final static AuthService authService = new AuthService(usersService);
    private final static SchedulingsService schedulingServices = new SchedulingsService();
    private final static JobsService jobsService = new JobsService(usersService, schedulingServices);
    private final static ResourcesService resourcesService = new ResourcesService(jobsService);

    private final static PoliciesMenu policiesMenu = new PoliciesMenu(policiesService);
    private final static NoUserMenu noUserMenu = new NoUserMenu(authService);
    private final static CustomerMenu customerMenu = new CustomerMenu(authService);
    private final static ProfessionalMenu professionalMenu = new ProfessionalMenu(authService);
    private final static ResourcesMenu resourcesMenu = new ResourcesMenu(resourcesService);
    private final static JobsMenu jobsMenu = new JobsMenu(jobsService, resourcesService);
    private final static AdminMenu adminMenu = new AdminMenu(authService, policiesMenu, resourcesMenu, jobsMenu);

    public static void main(String[] args) {
        try {
            Admin admin = new Admin("ADMIN", "000.000.000-00", "admin@gmail.com", "admin");
            usersService.add(admin);
        } catch (DomainException e) {
            throw new RuntimeException(e);
        }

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
        adminMenu.close();
        System.out.println("SAINDO DO SISTEMA!");
    }
}
