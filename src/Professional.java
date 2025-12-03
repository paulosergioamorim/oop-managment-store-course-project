import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Professional extends User {
    private double billing;
    private final List<Avaliability> avaliabilities = new ArrayList<>();
    private Policy policy;

    public Professional(String name, String cpf, String email, String password, double billing) {
        super(name, cpf, email, password);
        this.billing = billing;
    }

    public Professional(String name, String cpf, String email, String password, double billing, Policy policy) {
        super(name, cpf, email, password);
        this.billing = billing;
        this.policy = policy;
    }

    public Iterable<Avaliability> getAvaliabilities() {
        return avaliabilities;
    }

    public void addAvaliability(Avaliability avaliability) {
        avaliabilities.add(avaliability);
    }

    public void removeAvaliability(Avaliability avaliability) {
        avaliabilities.remove(avaliability);
    }

    public Policy getPolicy() {
        return policy;
    }

    public void setPolicy(Policy policy) {
        this.policy = policy;
    }

    public boolean checkAvaliability(LocalDateTime date, int durationInHours) {
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        int startHour = date.getHour();
        int endHour = date.getHour() + durationInHours;

        return avaliabilities.stream().filter(a -> a.getDayOfWeek() == dayOfWeek).anyMatch(a -> a.getStartHour() == startHour && a.getEndHour() == endHour);
    }

    public double getBilling() {
        return billing;
    }

    public void setBilling(double billing) {
        this.billing = billing;
    }
}
