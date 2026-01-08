package models;

import exceptions.DomainException;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Queue;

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
        setUrgent(isUrgent);
        setExtra(extra);
        setStartDateTime(startDateTime);
        setEndDateTime(endDateTime);
        setStatus(SchedulingStatus.PENDENTE);
        this.professional = professional;
        this.customer = customer;
        this.job = job;
    }

    public void cancel() {
        if (status == SchedulingStatus.FINALIZADO || status == SchedulingStatus.CANCELADO)
            throw new DomainException("ESTE AGENDAMENTO NÃO PODE SER CANCELADO.");

        status = SchedulingStatus.CANCELADO;
        Policy policy = professional.getPolicy();

        if (policy != null) {
            customer.setTotalBilling(customer.getTotalBilling() + policy.getFine());
        }
    }

    /*
     * O profissional confirma o agendamento
     */
    public void confirm() {
        Queue<JobUseResource> tx = new LinkedList<>(); // fila para transação
        /*
         * O código garante atomicidade na operação de descontar do estoque de todos os recursos
         */
        for (JobUseResource usingResource : job.getUsingResources()) {
            ResourceStock stock = usingResource.getResource().getStock();
            try {
                stock.consume(usingResource.getUsingCount()); // tenta consumir a quantidade de cada recurso
                tx.add(usingResource); // adiciona na transação
            } catch (DomainException e) {
                System.out.println(e.getMessage());
                for (JobUseResource x : tx) {
                    ResourceStock stock1 = x.getResource().getStock();
                    stock1.increase(x.getUsingCount());
                } // em caso de erro, devolve os estoques bem sucedidos
                return;
            }
        }
        status = SchedulingStatus.CONFIRMADO;
        customer.setTotalBilling(customer.getTotalBilling() + job.getPrice());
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

    @Override
    public String toString() {
        return String.format("%s | Status: %s | Cliente: %s", job.getUsingResources(), status, customer);
    }
}
