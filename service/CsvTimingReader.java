package service;

import model.TimingEvent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

public class CsvTimingReader {

    public List<TimingEvent> read(String fileName)
            throws IOException {

        return Files.lines(Path.of(fileName))
                .skip(1)
                .map(line -> line.split(","))
                .map(parts -> new TimingEvent(
                        Integer.parseInt(parts[0]),
                        LocalDateTime.parse(parts[1])
                ))
                .toList();
    }
}