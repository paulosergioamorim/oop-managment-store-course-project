package services;

import exceptions.DomainException;
import models.Job;
import models.Resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ResourcesService {
    private final List<Resource> resources = new ArrayList<>();
    private final JobsService jobsService;

    public ResourcesService(JobsService jobsService) {
        this.jobsService = jobsService;
    }

    public void add(Resource resource) throws DomainException {
        Optional<Resource> existingResource =
                resources.stream().filter(r -> r.getName().equals(resource.getName())).findFirst();

        if (existingResource.isPresent())
            throw new DomainException("JA EXISTE UM RECURSO COM ESSE NOME!");

        resources.add(resource);
    }

    public List<Resource> getResources() {
        return resources;
    }

    public Resource getResourceByIdx(int idx) throws IndexOutOfBoundsException {
        return resources.get(idx);
    }

    public void remove(int idx)  throws IndexOutOfBoundsException, DomainException {
        Resource resourceToRemove = resources.get(idx);

        List<Job> jobs = jobsService.getJobs();

        if (jobs.stream().anyMatch(j -> j.isDependent(resourceToRemove)))
            throw new DomainException("NAO É POSSÍVEL REMOVER ESSE RECURSO POIS HÁ SERVIÇOS QUE DEPENDEM DELE!");

        resources.remove(idx);
    }
}
