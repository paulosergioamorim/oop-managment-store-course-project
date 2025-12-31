package menus;

import java.io.Console;
import java.util.Scanner;

public abstract class AbstractMenu implements AutoCloseable {
    protected int option;
    protected final Scanner sc = new Scanner(System.in);
    protected final Console console = System.console();

    public abstract void handle();

    @Override
    public void close() {
        sc.close();
    }
}
