package models;

import exceptions.DomainException;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Professional extends User {
    private final List<Job> jobs = new ArrayList<>();
    private final List<Avaliability> avaliabilities = new ArrayList<>();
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

    public List<Avaliability> getAvaliabilities() {
        return avaliabilities;
    }

    public List<Job> getJobs() {
        return jobs;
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

    public boolean canExecuteJob(Job job) {
        return jobs.contains(job);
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

    public void setBilling(double billing) throws DomainException {
        if (billing < 0)
            throw new DomainException("Faturamento do profissional não pode ser negativo");

        this.billing = billing;
    }
}
