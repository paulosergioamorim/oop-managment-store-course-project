package models;

public class Job {
    private String name;
    private int estimatedTime;
    private double price;

    public Job(String name, int estimatedTime, double price) {
        setName(name);
        setEstimatedTime(estimatedTime);
        setPrice(price);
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
