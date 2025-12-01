package model;

import java.util.ArrayList;
import java.util.List;

public class Professional extends User {
    private double billing;
    private List<Avaliability> avaliabilities = new ArrayList<>();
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

    public boolean checkAvaliability(Avaliability avaliability) {
        return avaliabilities.contains(avaliability);
    }
}
