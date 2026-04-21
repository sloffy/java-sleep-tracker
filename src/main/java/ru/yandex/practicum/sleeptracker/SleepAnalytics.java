package ru.yandex.practicum.sleeptracker;

import java.util.List;

import static ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions.AverageSleepingTimeCalculator.CALCULATE_AVERAGE_SLEEPING_TIME;
import static ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions.BadSleepingSessionsCounter.COUNT_BAD_SLEEP_SESSION;
import static ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions.MaxSleepingTimeCalculator.CALCULATE_MAX_SLEEPING_TIME;
import static ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions.MinSleepingTimeCalculator.CALCULATE_MIN_SLEEPING_TIME;
import static ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions.SleepSessionCounter.COUNT_SLEEP_SESSION;
import static ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions.SleeplessNightsCounter.COUNT_SLEEPLESS_NIGHTS;
import static ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions.UserChronotypeGetter.GET_USER_CHRONOTYPE;


public class SleepAnalytics {
    public static final List<NamedFunction<List<SleepSession>, ?>> FUNCTIONS = List.of(
            COUNT_SLEEP_SESSION,
            CALCULATE_MIN_SLEEPING_TIME,
            CALCULATE_MAX_SLEEPING_TIME,
            CALCULATE_AVERAGE_SLEEPING_TIME,
            COUNT_BAD_SLEEP_SESSION,
            COUNT_SLEEPLESS_NIGHTS,
            GET_USER_CHRONOTYPE
    );
}