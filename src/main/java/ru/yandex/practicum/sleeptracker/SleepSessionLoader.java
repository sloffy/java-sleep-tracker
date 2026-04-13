package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SleepSessionLoader {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public static List<SleepSession> loadSleepLog(String path) throws IOException {
        try {
            return Files.readAllLines(Path.of(path)).stream()
                    .map(SleepSessionLoader::parseSession)
                    .toList();
        } catch (IOException exception) {
            throw new IOException("Ошибка чтения логов из файла");
        }
    }

    private static SleepSession parseSession(String line) {
        String[] parts = line.split(";");

        LocalDateTime start = LocalDateTime.parse(parts[0], DATE_TIME_FORMATTER);
        LocalDateTime end = LocalDateTime.parse(parts[1], DATE_TIME_FORMATTER);
        SleepSessionState state = SleepSessionState.valueOf(parts[2]);

        return new SleepSession(start, end, state);
    }
}
