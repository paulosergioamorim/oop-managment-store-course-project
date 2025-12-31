package models;

import exceptions.DomainException;

public class Resource {
    private String name;
    private boolean isConsumable;
    private final ResourceStock stock;

    public Resource(String name, boolean isConsumable, int initialStock) throws DomainException {
        setName(name);
        setConsumable(isConsumable);
        stock = new ResourceStock(initialStock);
    }

    public ResourceStock getStock() {
        return stock;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isConsumable() {
        return isConsumable;
    }

    public void setConsumable(boolean consumable) {
        isConsumable = consumable;
    }

    @Override
    public String toString() {
        if (isConsumable) {
            return String.format("%s (consumivel): %d em estoque", name, stock.getStock());
        }

        return String.format("%s: %d em estoque", name, stock.getStock());
    }
}
