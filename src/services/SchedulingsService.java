package services;

import exceptions.DomainException;
import models.Job;
import models.Professional;
import models.Scheduling;
import models.SchedulingStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SchedulingsService {
    private final List<Scheduling> schedulings = new ArrayList<>();
    private final UsersService usersService;

    public SchedulingsService(UsersService usersService) {
        this.usersService = usersService;
    }

    public List<Scheduling> getSchedulings() {
        return schedulings;
    }

    public List<Professional> getAvailableProfessionals(Job job, LocalDateTime startDateTime) {
        int duration = job.getEstimatedTime();
        LocalDateTime endDateTime = startDateTime.plusHours(duration);

        return usersService.getProfessionals().stream().filter(p -> p.canExecuteJob(job)).filter(p -> p.checkAvailability(startDateTime, duration)).filter(p -> !hasConflict(p, startDateTime, endDateTime)).collect(Collectors.toList());
    }

    private boolean hasConflict(Professional p, LocalDateTime start, LocalDateTime end) {
        return schedulings.stream().filter(s -> s.getProfessional().equals(p)).filter(s -> s.getStatus() != SchedulingStatus.CANCELADO && s.getStatus() != SchedulingStatus.REJEITADO).anyMatch(existing -> start.isBefore(existing.getEndDateTime()) && end.isAfter(existing.getStartDateTime()));
    }

    public void add(Scheduling scheduling) throws DomainException {
        if (!scheduling.getProfessional().canExecuteJob(scheduling.getJob()))
            throw new DomainException("O profissional selecionado não realiza este tipo de serviço!");

        if (hasConflict(scheduling.getProfessional(), scheduling.getStartDateTime(), scheduling.getEndDateTime()))
            throw new DomainException("O profissional já possui outro agendamento neste horário!");

        schedulings.add(scheduling);
        System.out.println("Agendamento solicitado com sucesso!");
    }

    public List<Scheduling> getSchedulingsByProfessional(Professional professional) {
        return schedulings.stream().filter(s -> s.getProfessional().equals(professional)).toList();
    }
}