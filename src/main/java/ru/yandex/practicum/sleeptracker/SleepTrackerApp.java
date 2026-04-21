package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.util.List;

public class SleepTrackerApp {

    private static final String SLEEP_LOG_PATH = "src/main/resources/sleep_log.txt";

    private static List<SleepSession> sleepSessionsList;

    public static void main(String[] args) {
        try {
            sleepSessionsList = SleepSessionLoader.loadSleepLog(SLEEP_LOG_PATH);

            SleepAnalytics.FUNCTIONS.stream()
                    .map(function -> function.getName() + ": " +
                            function.apply(sleepSessionsList))
                    .forEach(System.out::println);

        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        } catch (RuntimeException exception) {
            System.out.println("Ошибка обработки данных: " + exception.getMessage());
        }
    }
}