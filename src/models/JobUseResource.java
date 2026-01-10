package models;

import exceptions.DomainException;

public class JobUseResource {
    private Resource resource;
    private int usingCount;

    public JobUseResource(Resource resource, int usingCount) throws DomainException {
        setResource(resource);
        setUsingCount(usingCount);
    }

    public Resource getResource() {
        return resource;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public int getUsingCount() {
        return usingCount;
    }

    public void setUsingCount(int usingCount) throws DomainException {
        if (usingCount < 0)
            throw new DomainException("Quantidade de uso de recurso não pode ser negativa!");

        this.usingCount = usingCount;
    }

    @Override
    public String toString() {
        return String.format("%s (%d)", resource.getName(), usingCount);
    }
}
