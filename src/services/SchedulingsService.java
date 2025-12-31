package services;

import models.Scheduling;

import java.util.ArrayList;
import java.util.List;

public class SchedulingsService {
    private final List<Scheduling> schedulings = new ArrayList<>();

    public List<Scheduling> getSchedulings() {
        return schedulings;
    }
}
