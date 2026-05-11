package model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Driver {

    private final int kartNumber;
    private final List<Lap> laps = new ArrayList<>();
    private LocalDateTime lastCrossing;

    public Driver(int kartNumber) {
        this.kartNumber = kartNumber;
    }

    public void registerCrossing(LocalDateTime timestamp) {
        if (lastCrossing != null) {
            Duration lapDuration = Duration.between(lastCrossing, timestamp);
            laps.add(new Lap(laps.size() + 1, lastCrossing, lapDuration));
        }
        lastCrossing = timestamp;
    }

    public int getKartNumber() {
        return kartNumber;
    }

    public List<Lap> getLaps() {
        return laps;
    }

    public int completedLaps() {
        return laps.size();
    }
}