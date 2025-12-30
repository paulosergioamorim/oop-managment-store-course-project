package models;

public class Resource {
    private String name;
    private boolean isConsumable;

    public Resource(String name, boolean isConsumable) {
        this.name = name;
        this.isConsumable = isConsumable;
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
}
