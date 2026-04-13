package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.util.List;

public class SleepTrackerApp {

    private static final String SLEEP_LOG_PATH = "src/main/resources/sleep_log.txt";

    private static List<SleepSession> sleepSessionLog;

    public static void main(String[] args) {
        try {
            sleepSessionLog = SleepSessionLoader.loadSleepLog(SLEEP_LOG_PATH);

            System.out.println(sleepSessionLog.getFirst());
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }
    }
}