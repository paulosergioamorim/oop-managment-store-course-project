package models;

import java.time.LocalDateTime;

import exceptions.DomainException;

public class Policy {
    private String name;
    private int noticeTime;
    private double fine;

    public Policy(String name, int noticeTime, double fine) throws DomainException {
        setName(name);
        setNoticeTime(noticeTime);
        setFine(fine);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNoticeTime() {
        return noticeTime;
    }

    public void setNoticeTime(int noticeTime) throws DomainException {
        if (noticeTime < 0) throw new DomainException("Tempo de notificação não pode ser negativa!");

        this.noticeTime = noticeTime;
    }

    public double getFine(Scheduling s) {
        if (LocalDateTime.now().isAfter(s.getStartDateTime().minusHours(noticeTime))){
            return fine;
        } else {
            return 0;
        }
    }

    public void setFine(double fine) throws DomainException {
        if (fine < 0) throw new DomainException("Multa não pode ser negativa!");

        this.fine = fine;
    }

    @Override
    public String toString() {
        return String.format("%s - até %dh antes - R$ %f", name, noticeTime, fine);
    }
}
