package models;

public class ResourceStock {
    private int count;
    private Resource resource;

    public ResourceStock(Resource resource) {
        this.resource = resource;
        this.count = 0;
    }

    public ResourceStock(int count, Resource resource) {
        this.count = count;
        this.resource = resource;
    }

    public void consume(int amount) {
        count -= amount;
    }

    public void increase(int amount) {
        count += amount;
    }

    public boolean isEmpty() {
        return count == 0;
    }
}
