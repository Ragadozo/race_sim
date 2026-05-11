package model;

import java.time.LocalDateTime;

public record TimingEvent(
        int kartNumber,
        LocalDateTime timestamp
) {}