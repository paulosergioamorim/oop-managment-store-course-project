package menus;

import java.util.Optional;
import java.util.Scanner;

public abstract class AbstractMenu {
    protected final Scanner sc =  new Scanner(System.in);
    public abstract void displayMenu();
    public abstract void readInput();
    public abstract Optional<AbstractMenu> execute();
}
