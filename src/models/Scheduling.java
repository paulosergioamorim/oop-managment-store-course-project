package models;

import exceptions.DomainException;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Queue;

public class Scheduling {
    private boolean isUrgent;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private SchedulingStatus status;
    private final Professional professional;
    private final Customer customer;
    private final Job job;

    public Scheduling(boolean isUrgent, LocalDateTime startDateTime, LocalDateTime endDateTime, Professional professional, Customer customer, Job job) {
        setUrgent(isUrgent);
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

        /* no fee if the professional hasnt confirmed yet */
        if (status != SchedulingStatus.PENDENTE) {
            Policy policy = professional.getPolicy();
            if (policy != null) {
                System.out.println("O cliente " + this.customer + " reberá uma multa de R$" + policy.getFine(this) + " por esse cancelamento");
                customer.setTotalBilling(customer.getTotalBilling() + policy.getFine(this));
            }
        }

        status = SchedulingStatus.CANCELADO;
    }

    /*
     * Used by system automatic cancelation (urgent schedulings)
     * does not apply any fee.
     */
    public void cancel(String msg) {
        if (status == SchedulingStatus.FINALIZADO || status == SchedulingStatus.CANCELADO)
            throw new DomainException("ESTE AGENDAMENTO NÃO PODE SER CANCELADO.");

        status = SchedulingStatus.CANCELADO;

        System.out.println("O sistema cancelou automáticamete o agendamento:");
        System.out.println(this);
        System.out.println("Motivo: " + msg);
    }

    /*
     * O profissional confirma o agendamento
     */
    public void confirm() {
        Queue<JobUseResource> tx = new LinkedList<>(); // fila para transação
        for (int i = 0; i < job.getUsingResources().size(); i++) {
            JobUseResource usingResource = job.getUsingResources().get(i);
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
        // customer.setTotalBilling(customer.getTotalBilling() + job.getPrice());
        /* the payment is confirmed when the schedulling is finalized by the custumer. */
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

    public Boolean isActive() {
        SchedulingStatus s = this.getStatus();
        return s != SchedulingStatus.CANCELADO && s != SchedulingStatus.FINALIZADO && s != SchedulingStatus.REJEITADO;
    }

    public double getPrice() {
        if (this.isUrgent()) {
            return job.getPrice() + (job.getPrice() * 0.5);
        }

        return job.getPrice();
    }

    public void finalize() {
        for (int i = 0; i < job.getUsingResources().size(); i++) {
            JobUseResource usingResource = job.getUsingResources().get(i);
            Resource r = usingResource.getResource();
            ResourceStock stock = r.getStock();
            if (!r.isConsumable()) {
                /* devolve o recurso para o estoque */
                stock.increase(usingResource.getUsingCount());
            }
        }

        this.setStatus(SchedulingStatus.FINALIZADO);
        customer.setTotalBilling(customer.getTotalBilling() + this.getPrice());
        professional.setBilling(professional.getBilling() + this.getPrice());
    }
}
