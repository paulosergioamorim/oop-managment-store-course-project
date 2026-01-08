package services;

import exceptions.DomainException;
import models.Job;
import models.Professional;
import models.Scheduling;

import java.util.ArrayList;
import java.util.List;

public class JobsService {
    private final List<Job> jobs = new ArrayList<>();
    private final UsersService usersService;
    private final SchedulingsService schedulingsService;

    public JobsService(UsersService usersService, SchedulingsService schedulingsService) {
        this.usersService = usersService;
        this.schedulingsService = schedulingsService;
    }

    public List<Job> getJobs() {
        return jobs;
    }

    public Job getJobByIdx(int idx) throws IndexOutOfBoundsException {
        return jobs.get(idx);
    }

    public void add(Job job) throws DomainException {
        if (jobs.stream().anyMatch(j -> j.getName().equals(job.getName())))
            throw new DomainException("JA EXISTE UM SERVIÇO CADASTRADO COM ESSE NOME!");

        jobs.add(job);
        System.out.println("SERVIÇO CADASTRADO COM SUCESSO!");
    }

    public void remove(int idx) throws IndexOutOfBoundsException, DomainException {
        Job jobToRemove = jobs.get(idx);

        List<Professional> professionals = usersService.getProfessionals();

        if (professionals.stream().anyMatch(p -> p.getJobs().contains(jobToRemove)))
            throw new DomainException("NÃO É POSSÍVEL REMOVER ESSE SERVIÇO POIS HÁ FUNCIONÁRIOS QUE EXECUTAM ESSE SERVIÇO!");

        List<Scheduling> schedulings = schedulingsService.getSchedulings();

        if (schedulings.stream().anyMatch(s -> s.getJob().equals(jobToRemove)))
            throw new DomainException("NÃO É POSSÍVEL REMOVER ESSE SERVIÇO POIS HÁ AGENDAMENTOS DESSE SERVIÇO!");

        jobs.remove(idx);
    }
}
