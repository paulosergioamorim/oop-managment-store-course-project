import menus.AbstractMenu;
import menus.MainMenu;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Stack;

public class Main {
    private final static List<User> users = new ArrayList<>();
    private final static List<Resource> resources = new ArrayList<>();
    private final static List<Job> jobs = new ArrayList<>();
    private final static List<JobUseResource> jobUseResources = new ArrayList<>();
    private final static List<Scheduling> schedulings = new ArrayList<>();
    private final static List<ResourceStock> resourceStocks = new ArrayList<>();
    private final static List<Policy> policies = new ArrayList<>();
    private final static Stack<AbstractMenu> menuStack = new Stack<>();

    public static boolean isTimeSlotFree(Professional prof, LocalDateTime newStart, LocalDateTime newEnd) {
        return schedulings.stream()
                .filter(s -> s.getProfessional().equals(prof))
                .filter(s -> s.getStatus() != SchedulingStatus.CANCELADO)
                .noneMatch(s -> newStart.isBefore(s.getEndDateTime()) && s.getStartDateTime()
                        .isBefore(newEnd));
    }

    public static void main(String[] args) {
        menuStack.add(new MainMenu());

        while (!menuStack.isEmpty()) {
            AbstractMenu menu = menuStack.pop();
            menu.displayMenu();
            menu.readInput();
            Optional<AbstractMenu> menuOpt = menu.execute();
            menuOpt.ifPresent(menuStack::push);
        }
    }
}
