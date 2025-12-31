package menus;

import services.AuthService;

public class CustomerMenu extends AbstractMenu {
    private final AuthService authService;

    public CustomerMenu(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public void handle() {
        while (true) {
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
}
