package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.util.List;

public class SleepTrackerApp {

    private static final String SLEEP_LOG_PATH = "src/main/resources/sleep_log.txt";

    private static List<SleepSession> sleepSessionsList;

    private static List<NamedFunction<List<SleepSession>, Long>> functions = List.of(
            new NamedFunction<>("Количество сесссий", list -> (long) list.size()),

            new NamedFunction<>("Минимальная длительность сессии (мин)", list -> list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .min()
                    .orElse(0L)
            ),

            new NamedFunction<>("Максимальная длительность сессии (мин)", list -> list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .max()
                    .orElse(0L)
            ),

            new NamedFunction<>("Средняя длительность сессии (мин)", list -> (long) list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .average()
                    .orElse(0)
            ),

            new NamedFunction<>("Количество сессий с плохим качеством сна", list -> list.stream()
                    .filter(session -> session.getState() == SleepSessionState.BAD)
                    .count()
            )
    );

    public static void main(String[] args) {
        try {
            sleepSessionsList = SleepSessionLoader.loadSleepLog(SLEEP_LOG_PATH);

            functions.stream()
                    .map(function -> function.getName() + ": " +
                            function.apply(sleepSessionsList))
                    .forEach(System.out::println);

        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }
    }
}