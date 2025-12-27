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
    private final static AuthService authService = new AuthService(users);

    public static boolean isTimeSlotFree(Professional prof, LocalDateTime newStart, LocalDateTime newEnd) {
        return schedulings.stream().filter(s -> s.getProfessional().equals(prof)).filter(s -> s.getStatus() != SchedulingStatus.CANCELADO).noneMatch(s -> newStart.isBefore(s.getEndDateTime()) && s.getStartDateTime().isBefore(newEnd));
    }

    public static void main(String[] args) throws DomainException {
        int option;

        try {
            authService.signUp(new Customer("Paulo Sérgio", "123.123.123-12", "paulosergio@gmail.com", "minha senha", 0));
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }

        while (true) {
            if (authService.isLogged()) {
                System.out.printf("""
                        === MENU DE USUÁRIO LOGADO ===
                        BEM-VINDO, %s!
                        OPÇÕES GERAIS:
                        0 - SAIR DO LOGIN
                        """, authService.getCurrentUser());
                option = sc.nextInt();
                switch (option) {
                    case 0 -> authService.signOut();
                    default -> System.out.println("OPCAO INVALIDA!");
                }
            } else {
                System.out.println("""
                        === MENU ===
                        0 - SAIR DO SISTEMA
                        1 - LOGIN
                        2 - CADASTRO
                        """);
                option = sc.nextInt();
                switch (option) {
                    case 0 -> System.exit(0);
                    case 1 -> authService.signIn("paulosergio@gmail.com", "minha senha");
                    case 2 -> authService.signUp(new Professional("Foo", "Bar", "email", "senha", 0, new Policy("Política", 20, 20)));
                }
            }
        }
    }
}
