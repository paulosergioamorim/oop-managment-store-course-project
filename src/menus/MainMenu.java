package menus;

import java.util.InputMismatchException;
import java.util.Optional;

public class MainMenu extends AbstractMenu {
    private int res;

    @Override
    public void displayMenu() {
        System.out.print("""
                === MENU PRINCIPAL ===
                0 - Voltar
                1 - Menu Admin
                2 - Login
                3 - Cadastro
                ======================
                """);
    }

    @Override
    public void readInput() {
        System.out.println("Insira uma opcao: ");
        res = sc.nextInt();
    }

    @Override
    public Optional<AbstractMenu> execute() {
        return switch (res) {
            case 0, 1, 2 -> Optional.empty();
            default -> Optional.of(this);
        };
    }
}
