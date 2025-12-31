package models;

import exceptions.DomainException;

public class ResourceStock {
    private int count;

    public ResourceStock() throws DomainException {
        setCount(count);
    }

    public ResourceStock(int count) throws DomainException {
        setCount(count);
    }

    private void setCount(int count) throws DomainException {
        if (count < 0)
            throw new DomainException("Quantidade de estoque não pode ser negativa!");

        this.count = count;
    }

    public int getStock() {
        return count;
    }

    public void consume(int amount) throws DomainException {
        if (count == 0)
            throw new DomainException("Não é possível consumir um recurso sem estoque!");

        count -= amount;
    }

    public void increase(int amount) {
        count += amount;
    }

    public boolean isEmpty() {
        return count == 0;
    }
}
