package model;

import java.util.Date;

public class Scheduling {
    private boolean isUrgent;
    private double extra;
    private Date date;
    private SchedulingStatus status;

    public Scheduling(boolean isUrgent, double extra, Date date) {
        this.isUrgent = isUrgent;
        this.extra = extra;
        this.date = date;
        status = SchedulingStatus.CONFIRMADO;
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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public SchedulingStatus getStatus() {
        return status;
    }

    public void setStatus(SchedulingStatus status) {
        this.status = status;
    }
}
