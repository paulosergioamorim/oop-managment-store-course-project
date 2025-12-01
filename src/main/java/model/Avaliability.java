package model;

import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.Locale;

public class Avaliability {
    private DayOfWeek dayOfWeek;
    private int startHour;
    private int endHour;

    public Avaliability(DayOfWeek dayOfWeek, int startHour, int endHour) {
        this.dayOfWeek = dayOfWeek;
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public int getStartHour() {
        return startHour;
    }

    public void setStartHour(int startHour) {
        this.startHour = startHour;
    }

    public int getEndHour() {
        return endHour;
    }

    public void setEndHour(int endHour) {
        this.endHour = endHour;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Avaliability))
            return false;

        Avaliability avaliability = (Avaliability) obj;

        return this.dayOfWeek == avaliability.dayOfWeek && this.endHour == avaliability.endHour && this.startHour == avaliability.startHour;
    }

    @Override
    public String toString() {
        return String.format("%s : %dh - %dh", dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.ENGLISH), startHour, endHour);
    }
}
