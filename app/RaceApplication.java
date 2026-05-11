package app;

import model.TimingEvent;
import model.WinnerResult;

import service.CsvTimingReader;
import service.RaceService;
import service.RaceSimulator;

import java.util.List;
import java.util.Scanner;

public class RaceApplication {
    private final Scanner scanner = new Scanner(System.in);

    public void start() throws Exception {
        while (true) {
            printMenu();
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("x")) {
                System.out.println("Exiting...");
                break;
            }
            runRace(choice);
        }
        scanner.close();
    }

    private void printMenu() {

        System.out.println("\n=== MYLAPS Race System ===");
        System.out.println("1 - Simulate race");
        System.out.println("2 - Load race from CSV");
        System.out.println("X - Exit");
        System.out.print("Choose option: ");
    }

    private void runRace(String choice) throws Exception {

        RaceService raceService = new RaceService();

        raceService.startRace(3);

        List<TimingEvent> events;

        switch (choice) {
            case "1":
                RaceSimulator simulator = new RaceSimulator(3);
                events = simulator.generateRace(3);
                break;

            case "2":
                CsvTimingReader reader = new CsvTimingReader();
                events = reader.read("karttimes.csv");
                break;

            default:
                System.out.println( "Invalid option.");
                return;
        }

        for (TimingEvent event : events) {
            if (raceService.isRaceFinished()) {
                break;
            }
            raceService.processTimingEvent(
                    event
            );
        }

        printWinner(raceService.getWinner());
    }

    private void printWinner(WinnerResult winner) {
        long seconds = winner.fastestLap().getDuration();

        System.out.println("\nRace finished!");

        System.out.println("Winner kart: " + winner.kartNumber());

        System.out.println("Fastest lap: " + seconds + " seconds" );

        System.out.println("Lap number: " + winner.fastestLap().getLapNumber());

        System.out.println("Started at: " + winner.fastestLap().getStartTime());
    }
}