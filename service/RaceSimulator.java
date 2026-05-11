package service;

import model.TimingEvent;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class RaceSimulator {

    private final int numberOfDrivers;

    public RaceSimulator(int numberOfDrivers) {
        this.numberOfDrivers = numberOfDrivers;
    }

    public List<TimingEvent> generateRace(int laps) {

        List<TimingEvent> events = new ArrayList<>();
        Map<Integer, LocalDateTime> currentTimes = new HashMap<>();

        LocalDateTime raceStart = LocalDateTime.now();

        // Initial crossings
        for (int kart = 1; kart <= numberOfDrivers; kart++) {
            LocalDateTime startTime = raceStart.plusSeconds(kart);
            currentTimes.put(kart, startTime);
            events.add(new TimingEvent(kart, startTime));
        }

        // Generate laps
        for (int lap = 0; lap < laps; lap++) {
            for (int kart = 1; kart <= numberOfDrivers; kart++) {
                int lapTime = ThreadLocalRandom.current().nextInt(45, 61);
                LocalDateTime nextCrossing = currentTimes.get(kart).plusSeconds(lapTime);
                currentTimes.put(kart, nextCrossing);
                events.add(new TimingEvent(kart, nextCrossing));
            }
        }
        events.sort(Comparator.comparing(TimingEvent::timestamp));
        return events;
    }
}