package service;

import java.util.Comparator;
import java.util.Optional;
import model.*;

public class RaceService {

    private Race currentRace;

    public void startRace(int totalLaps) {
        currentRace = new Race(totalLaps);
        currentRace.start();
    }

    public void processTimingEvent(TimingEvent event) {
        Driver driver = currentRace.getDrivers().computeIfAbsent(event.kartNumber(), Driver::new);

        driver.registerCrossing(event.timestamp());

        if (driver.completedLaps() >= currentRace.getTotalLaps()) {
            currentRace.finish();
        }
    }

    public boolean isRaceFinished() {
        return currentRace != null && currentRace.isFinished();
    }

    public WinnerResult getWinner() {
        Optional<WinnerResult> result = currentRace.getDrivers()
                .values()
                .stream()
                .flatMap(driver ->
                        driver.getLaps().stream()
                                .map(lap -> new WinnerResult(
                                        driver.getKartNumber(),
                                        lap
                                )))
                .min(Comparator.comparing(
                        winner -> winner.fastestLap().getDuration()
                ));

        return result.orElseThrow();
    }
}