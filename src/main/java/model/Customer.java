package model;

public class Customer extends User {
   private double totalBilling;

    public Customer(String name, String cpf, String email, String password, double totalBilling) {
        super(name, cpf, email, password);
        this.totalBilling = totalBilling;
    }

    public double getTotalBilling() {
        return totalBilling;
    }

    public void setTotalBilling(double totalBilling) {
        this.totalBilling = totalBilling;
    }
}
