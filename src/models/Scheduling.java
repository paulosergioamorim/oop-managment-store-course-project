package models;

import java.time.LocalDateTime;

public class Scheduling {
    private boolean isUrgent;
    private double extra;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private SchedulingStatus status;
    private final Professional professional;
    private final Customer customer;
    private final Job job;

    public Scheduling(boolean isUrgent, double extra, LocalDateTime startDateTime, LocalDateTime endDateTime, Professional professional, Customer customer, Job job) {
        this.isUrgent = isUrgent;
        this.extra = extra;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.professional = professional;
        this.customer = customer;
        this.job = job;
        this.status = SchedulingStatus.CONFIRMADO;
    }

    public void cancel() {
        status = SchedulingStatus.CANCELADO;
    }

    public void confirm() {
        status = SchedulingStatus.CONFIRMADO;
    }

    public void reject() {
        status = SchedulingStatus.REJEITADO;
    }

    public boolean isUrgent() {
        return isUrgent;
    }

    public void setUrgent(boolean urgent) {
        isUrgent = urgent;
    }

    public double getExtra() {
        return extra;
    }

    public void setExtra(double extra) {
        this.extra = extra;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public SchedulingStatus getStatus() {
        return status;
    }

    public void setStatus(SchedulingStatus status) {
        this.status = status;
    }

    public Professional getProfessional() {
        return professional;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Job getJob() {
        return job;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }
}
