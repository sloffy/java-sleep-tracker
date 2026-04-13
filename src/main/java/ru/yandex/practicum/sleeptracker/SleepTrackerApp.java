package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.util.List;
import java.util.function.Function;

public class SleepTrackerApp {

    private static final String SLEEP_LOG_PATH = "src/main/resources/sleep_log.txt";

    private static List<SleepSession> sleepSessionsList;

    private static List<NamedFunction<List<SleepSession>, Integer>> functions = List.of(
      new NamedFunction<List<SleepSession>, Integer>("Количество сесссий", list -> list.size())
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