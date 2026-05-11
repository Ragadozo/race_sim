package model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Lap {    private final int lapNumber;
    private final LocalDateTime startTime;
    private final Duration duration;

    public Lap(int lapNumber, LocalDateTime startTime, Duration duration) {
        this.lapNumber = lapNumber;
        this.startTime = startTime;
        this.duration = duration;
    }

    public int getLapNumber() {
        return lapNumber;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public Long getDuration() {
        return duration.toSeconds();
    }
    
}