package menus;

import services.AuthService;

public class ProfessionalMenu extends AbstractMenu {
    private final AuthService authService;

    public ProfessionalMenu(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public void handle() {
        while (true) {
            System.out.printf("""
                    === MENU DE PROFISSIONAL ===
                    BEM-VINDO, %s!
                    OPÇÕES:
                    0 - REALIZAR LOGOUT
                    1 - VER MEUS AGENDAMENTOS
                    2 - DEFINIR QUAIS SERVIÇOS EU EXECUTO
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
}
