package menus;

import services.AuthService;

public class AdminMenu extends AbstractMenu {
    private final AuthService authService;
    private final PoliciesMenu policiesMenu;
    private final ResourcesMenu resourcesMenu;
    private final JobsMenu jobsMenu;

    public AdminMenu(AuthService authService, PoliciesMenu policiesMenu, ResourcesMenu resourcesMenu, JobsMenu jobsMenu) {
        this.authService = authService;
        this.policiesMenu = policiesMenu;
        this.resourcesMenu = resourcesMenu;
        this.jobsMenu = jobsMenu;
    }

    @Override
    public void handle() {
        while (true) {
            System.out.printf("""
                    === MENU DE ADMIN ===
                    BEM-VINDO, %s!
                    OPÇÕES:
                    0 - REALIZAR LOGOUT
                    1 - MENU SERVIÇOS
                    2 - MENU RECURSOS
                    3 - MENU POLITICAS
                    """, authService.getCurrentUser());
            option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 0 -> {
                    authService.signOut();
                    return;
                }
                case 1 -> jobsMenu.handle();
                case 2 -> resourcesMenu.handle();
                case 3 -> policiesMenu.handle();
                default -> System.out.println("OPÇÃO INVALIDA!");
            }
        }
    }
}
