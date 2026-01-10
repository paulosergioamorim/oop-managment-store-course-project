package services;

import exceptions.DomainException;
import models.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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

    public List<Scheduling> getSchedulingsByCustomer(Customer customer) {
        return schedulings.stream().filter(s -> Objects.equals(s.getCustomer(), customer)).toList();
    }

    private List<Scheduling> getConflict(Professional p, LocalDateTime start, LocalDateTime end) {
        /* there should possibly be only one conflicting scheduling, returning a list for safety */
        return schedulings.stream().filter(s -> s.getProfessional().equals(p)).filter(s -> s.getStatus() != SchedulingStatus.CANCELADO && s.getStatus() != SchedulingStatus.REJEITADO).filter(existing -> start.isBefore(existing.getEndDateTime()) && end.isAfter(existing.getStartDateTime())).toList();
    }

    public void add(Scheduling scheduling) throws DomainException {
        if (!scheduling.getProfessional().canExecuteJob(scheduling.getJob()))
            throw new DomainException("O profissional selecionado não realiza este tipo de serviço!");
        
        List<Scheduling> conflicting = getConflict(scheduling.getProfessional(), scheduling.getStartDateTime(), scheduling.getEndDateTime());
        if (!conflicting.isEmpty()) {
            if (scheduling.isUrgent()) {
                /* checks if any conflicting scheduling is also urgent */
                for (int i = 0; i < conflicting.size(); i++) {
                    if(conflicting.get(i).isUrgent()) {
                        throw new DomainException("O profissional já possui outro agendamento URGENTE neste horário!");
                    }
                }

                /* cancel any conflicting scheduling */
                for (int i = 0; i < conflicting.size(); i++) {
                    if(conflicting.get(i).isActive()) {
                        conflicting.get(i).cancel("Surgiu um agendamento urgente no mesmo horário.");
                    }
                }
            } else {
                throw new DomainException("O profissional já possui outro agendamento neste horário!");
            }
        }

        schedulings.add(scheduling);
        System.out.println("Agendamento solicitado com sucesso!");
    }

    public List<Scheduling> getSchedulingsByProfessional(Professional professional) {
        return schedulings.stream().filter(s -> s.getProfessional().equals(professional)).toList();
    }
}