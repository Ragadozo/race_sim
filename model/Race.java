package model;

import java.util.HashMap;
import java.util.Map;

public class Race {

    private final int totalLaps;
    private final Map<Integer, Driver> drivers = new HashMap<>();

    private boolean finished;

    public Race(int totalLaps) {
        this.totalLaps = totalLaps;
    }

    public int getTotalLaps() {
        return totalLaps;
    }

    public Map<Integer, Driver> getDrivers() {
        return drivers;
    }

    public boolean isFinished() {
        return finished;
    }

    public void finish() {
        this.finished = true;
    }
}
