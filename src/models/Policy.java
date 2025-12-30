package models;

public class Policy {
    private String name;
    private int noticeTime;
    private double fine;

    public Policy(String name, int noticeTime, double fine) {
        this.name = name;
        this.noticeTime = noticeTime;
        this.fine = fine;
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

    public void setNoticeTime(int noticeTime) {
        this.noticeTime = noticeTime;
    }

    public double getFine() {
        return fine;
    }

    public void setFine(double fine) {
        this.fine = fine;
    }
}
