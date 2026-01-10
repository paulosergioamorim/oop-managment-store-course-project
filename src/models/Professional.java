package models;

import exceptions.DomainException;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Professional extends User {
    private final List<Job> jobs = new ArrayList<>();
    private final List<Availability> availabilities = new ArrayList<>();
    private double billing;
    private Policy policy;

    public Professional(String name, String cpf, String email, String password) throws DomainException {
        super(name, cpf, email, password);
        setBilling(0);
        setPolicy(null);
    }

    public Professional(String name, String cpf, String email, String password, double billing) throws DomainException {
        super(name, cpf, email, password);
        setBilling(billing);
    }

    public Professional(String name, String cpf, String email, String password, double billing, Policy policy) throws DomainException {
        super(name, cpf, email, password);
        setBilling(billing);
        setPolicy(policy);
    }

    public List<Availability> getAvailabilities() {
        return availabilities;
    }

    public List<Job> getJobs() {
        return jobs;
    }

    public void addAvailability(Availability availability) {
        availabilities.add(availability);
    }

    public void removeAvailability(Availability availability) {
        availabilities.remove(availability);
    }

    public Policy getPolicy() {
        return policy;
    }

    public void setPolicy(Policy policy) {
        this.policy = policy;
    }

    public boolean canExecuteJob(Job job) {
        return jobs.contains(job);
    }

    public boolean checkAvailability(LocalDateTime date, int durationInHours) {
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        int startHour = date.getHour();
        int endHour = date.getHour() + durationInHours;
        
        // tava dando algum erro (testei criando um agendamento para o mário no dia 12/01/2026 às 8:00)
        //return availabilities.stream().filter(a -> a.getDayOfWeek() == dayOfWeek).anyMatch(a -> a.getStartHour() == startHour && a.getEndHour() == endHour);
       
        for (int i = 0; i < availabilities.size(); i++) {
            Availability a = availabilities.get(i);

            if (!a.getDayOfWeek().equals(dayOfWeek)) continue; // doesnt work that day
            if (!(a.getStartHour() <= startHour && a.getEndHour() >= endHour)) continue; // doesnt work that hour

            return true;
        }
        
        return false;
    }

    public double getBilling() {
        return billing;
    }

    public void setBilling(double billing) throws DomainException {
        if (billing < 0)
            throw new DomainException("Faturamento do profissional não pode ser negativo");

        this.billing = billing;
    }
}
