package model;

public class Job {
    private String name;
    private int estimatedTime;
    private double price;

    public Job(String name, int estimatedTime, double price) {
        this.name = name;
        this.estimatedTime = estimatedTime;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEstimatedTime() {
        return estimatedTime;
    }

    public void setEstimatedTime(int estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("%s - R$ %.2f - %dh", name, price, estimatedTime);
    }
}
