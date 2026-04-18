package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SleepAnalyticsTest {

    // Количество сессий

    @Test
    void shouldCountSessionsWithData() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(0).apply(SleepAnalyticsTestData.SESSIONS);
        assertEquals(4, result);
    }

    @Test
    void shouldReturnZeroForEmptyList() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(0).apply(SleepAnalyticsTestData.EMPTY);
        assertEquals(0, result);
    }

    @Test
    void shouldCountSingleSession() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(0).apply(SleepAnalyticsTestData.ONLY_GOOD);
        assertEquals(1, result);
    }

    // Минимальная длительность

    @Test
    void shouldReturnMinDuration() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(1).apply(SleepAnalyticsTestData.SESSIONS);
        assertEquals(50, result);
    }

    @Test
    void shouldReturnMinDurationWithSingleSession() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(1).apply(SleepAnalyticsTestData.ONLY_GOOD);
        // 23:00 до 07:00 = 8 часов = 480 минут
        assertEquals(480, result);
    }

    @Test
    void shouldReturnZeroForEmptyListMinDuration() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(1).apply(SleepAnalyticsTestData.EMPTY);
        assertEquals(0, result);
    }

    // Максимальная длительность
    @Test
    void shouldReturnMaxDuration() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(2).apply(SleepAnalyticsTestData.SESSIONS);
        assertEquals(500, result);
    }

    @Test
    void shouldReturnMaxDurationWithSingleSession() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(2).apply(SleepAnalyticsTestData.ONLY_GOOD);
        assertEquals(480, result);
    }

    @Test
    void shouldReturnZeroForEmptyListMaxDuration() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(2).apply(SleepAnalyticsTestData.EMPTY);
        assertEquals(0, result);
    }

    // Средняя длительность

    @Test
    void shouldReturnAverageDuration() {
        double actual = (double) SleepAnalytics.FUNCTIONS.get(3)
                .apply(SleepAnalyticsTestData.SESSIONS);
        assertEquals(381.25, actual);
    }

    @Test
    void shouldReturnAverageWithSingleSession() {
        double result = (double) SleepAnalytics.FUNCTIONS.get(3).apply(SleepAnalyticsTestData.ONLY_GOOD);
        assertEquals(480.0, result, 0.0001);
    }

    @Test
    void shouldReturnZeroForEmptyListAverage() {
        double result = (double) SleepAnalytics.FUNCTIONS.get(3).apply(SleepAnalyticsTestData.EMPTY);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    void shouldReturnAverageWithTwoSessions() {
        List<SleepSession> twoSessions = List.of(
                new SleepSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepSessionState.GOOD
                ),
                new SleepSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 7, 30),
                        SleepSessionState.NORMAL
                )
        );

        double result = (double) SleepAnalytics.FUNCTIONS.get(3).apply(twoSessions);
        assertEquals(495.0, result, 0.0001);
    }

    // Количество сессий

    @Test
    void shouldCountBadSessions() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(4).apply(SleepAnalyticsTestData.SESSIONS);
        assertEquals(1, result);
    }

    @Test
    void shouldCountBadSessionsWithSingleGood() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(4).apply(SleepAnalyticsTestData.ONLY_GOOD);
        assertEquals(0, result);
    }

    @Test
    void shouldReturnZeroForEmptyListBad() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(4).apply(SleepAnalyticsTestData.EMPTY);
        assertEquals(0, result);
    }

    @Test
    void shouldCountMultipleBadSessions() {
        List<SleepSession> multipleBad = List.of(
                new SleepSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepSessionState.BAD
                ),
                new SleepSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 7, 0),
                        SleepSessionState.BAD
                ),
                new SleepSession(
                        LocalDateTime.of(2025, 10, 3, 22, 30),
                        LocalDateTime.of(2025, 10, 4, 7, 30),
                        SleepSessionState.GOOD
                )
        );
        long result = (long) SleepAnalytics.FUNCTIONS.get(4).apply(multipleBad);
        assertEquals(2, result);
    }

    // Бессонные ночи

    @Test
    void shouldReturnZeroSleeplessNightsForNormalData() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(5)
                .apply(SleepAnalyticsTestData.SESSIONS);

        assertEquals(0, result);
    }

    @Test
    void shouldReturnZeroForOnlyGoodSleep() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(5)
                .apply(SleepAnalyticsTestData.ONLY_GOOD);

        assertEquals(0, result);
    }

    @Test
    void shouldReturnZeroForEmptyListSleepless() {
        long result = (long) SleepAnalytics.FUNCTIONS.get(5)
                .apply(SleepAnalyticsTestData.EMPTY);

        assertEquals(0, result);
    }

    @Test
    void shouldHandleMonthTransition() {
        List<SleepSession> data = List.of(
                new SleepSession(
                        LocalDateTime.of(2025, 10, 30, 23, 50),
                        LocalDateTime.of(2025, 10, 31, 6, 30),
                        SleepSessionState.GOOD
                )
        );

        long result = (long) SleepAnalytics.FUNCTIONS.get(5).apply(data);

        assertEquals(0, result);
    }

    @Test
    void shouldHandleSessionCrossingMultipleNights() {
        List<SleepSession> data = List.of(
                new SleepSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 3, 8, 0),
                        SleepSessionState.NORMAL
                )
        );

        long result = (long) SleepAnalytics.FUNCTIONS.get(5).apply(data);

        assertEquals(0, result);
    }

    // Хронотип

    @Test
    void shouldReturnPigeonForSESSIONS() {
        Chronotype result = (Chronotype) SleepAnalytics.FUNCTIONS.get(6)
                .apply(SleepAnalyticsTestData.SESSIONS);

        assertEquals(Chronotype.PIGEON, result);
    }

    @Test
    void shouldReturnPigeonForONLY_GOOD() {
        Chronotype result = (Chronotype) SleepAnalytics.FUNCTIONS.get(6)
                .apply(SleepAnalyticsTestData.ONLY_GOOD);

        assertEquals(Chronotype.PIGEON, result);
    }

    @Test
    void shouldReturnOwlWhenMajorityAreOwls() {
        List<SleepSession> data = List.of(
                new SleepSession(
                        LocalDateTime.of(2025, 10, 1, 23, 30),
                        LocalDateTime.of(2025, 10, 2, 9, 30),
                        SleepSessionState.GOOD
                ),
                new SleepSession(
                        LocalDateTime.of(2025, 10, 2, 23, 45),
                        LocalDateTime.of(2025, 10, 3, 10, 0),
                        SleepSessionState.NORMAL
                ),
                new SleepSession(
                        LocalDateTime.of(2025, 10, 3, 21, 0),
                        LocalDateTime.of(2025, 10, 4, 6, 0),
                        SleepSessionState.GOOD
                )
        );

        Chronotype result = (Chronotype) SleepAnalytics.FUNCTIONS.get(6).apply(data);
        assertEquals(Chronotype.OWL, result);
    }
}