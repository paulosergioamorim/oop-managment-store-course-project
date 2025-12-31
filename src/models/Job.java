package models;

import exceptions.DomainException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Job {
    private String name;
    private int estimatedTime;
    private double price;
    private final List<JobUseResource> usingResources = new ArrayList<>();

    public Job(String name, int estimatedTime, double price) throws DomainException {
        setName(name);
        setEstimatedTime(estimatedTime);
        setPrice(price);
    }

    public void addResource(Resource resource, int usingCount) throws DomainException {
        if (usingResources.stream().anyMatch(x -> Objects.equals(x.getResource(), resource)))
            throw new DomainException("Recurso já adicionado para serviço!");

        usingResources.add(new JobUseResource(resource, usingCount));
    }

    public void removeResource(Resource resource) throws DomainException {
        if (usingResources.stream().noneMatch(x -> Objects.equals(x.getResource(), resource)))
            throw new DomainException("Recurso não encontrado para serviço!");

        usingResources.removeIf(x -> Objects.equals(x.getResource(), resource));
    }

    public boolean isDependent(Resource resource) {
        return usingResources.stream().anyMatch(x -> x.getResource().equals(resource));
    }

    public List<JobUseResource> getUsingResources() {
        return usingResources;
    }

    public List<Resource> getResources() {
        return usingResources.stream().map(JobUseResource::getResource).toList();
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

    public void setEstimatedTime(int estimatedTime) throws DomainException {
        if (estimatedTime < 0) throw new DomainException("Tempo estimado não pode ser negativo!");

        this.estimatedTime = estimatedTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) throws DomainException {
        if (price < 0) throw new DomainException("Preço não pode ser negativo!");

        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("%s - R$ %.2f - %dh", name, price, estimatedTime);
    }
}
