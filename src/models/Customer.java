package models;

import exceptions.DomainException;

public class Customer extends User {
   private double totalBilling;

    public Customer(String name, String cpf, String email, String password) throws DomainException {
        super(name, cpf, email, password);
        setTotalBilling(0);
    }

    public Customer(String name, String cpf, String email, String password, double totalBilling) throws DomainException {
        super(name, cpf, email, password);
        setTotalBilling(totalBilling);
    }

    public double getTotalBilling() {
        return totalBilling;
    }

    public void setTotalBilling(double totalBilling) {
        this.totalBilling = totalBilling;
    }
}
