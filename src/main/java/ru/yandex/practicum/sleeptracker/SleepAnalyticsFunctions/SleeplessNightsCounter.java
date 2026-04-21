package ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions;

import ru.yandex.practicum.sleeptracker.NamedFunction;
import ru.yandex.practicum.sleeptracker.SleepSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SleeplessNightsCounter {
    public static final NamedFunction<List<SleepSession>, Long> COUNT_SLEEPLESS_NIGHTS =
            new NamedFunction<>("Количество бессонных ночей", sleepSessions -> {

                if (sleepSessions.isEmpty()) return 0L;

                // Сортируем сессии по времени начала
                List<SleepSession> sortedSessions = sleepSessions.stream()
                        .sorted(Comparator.comparing(SleepSession::getSleepSessionStart))
                        .toList();

                // Период логирования: от начала первой сессии до окончания последней
                LocalDateTime periodStart = sortedSessions.getFirst().getSleepSessionStart();
                LocalDateTime periodEnd = sortedSessions.getLast().getSleepSessionEnd();

                // Определяем первую ночь для анализа
                LocalDate firstNight = getFirstNight(periodStart, periodEnd);

                // Определяем последнюю ночь для анализа
                LocalDate lastNight = getLastNight(periodEnd, firstNight);

                if (firstNight.isAfter(lastNight)) {
                    lastNight = firstNight;
                }

                // Генерируем все ночи в диапазоне
                List<LocalDate> allNights = Stream.iterate(firstNight, date -> date.plusDays(1))
                        .limit(ChronoUnit.DAYS.between(firstNight, lastNight) + 1)
                        .toList();

                // Находим ночи, в которых был сон
                Set<LocalDate> nightsWithSleep = sortedSessions.stream()
                        .flatMap(session -> {
                            LocalDateTime start = session.getSleepSessionStart();
                            LocalDateTime end = session.getSleepSessionEnd();

                            // Правильное определение startNight
                            LocalDate startNight;
                            if (start.toLocalTime().isAfter(LocalTime.of(12, 0))) {
                                startNight = start.toLocalDate();  // без plusDays!
                            } else {
                                startNight = start.toLocalDate().minusDays(1);
                            }

                            // Правильное определение endNight
                            LocalDate endNight;
                            if (end.toLocalTime().isBefore(LocalTime.of(6, 0))) {
                                endNight = end.toLocalDate().minusDays(1);
                            } else {
                                endNight = end.toLocalDate();
                            }

                            if (startNight.isAfter(endNight)) {
                                return Stream.empty();
                            }

                            return Stream.iterate(startNight, date -> date.plusDays(1))
                                    .limit(ChronoUnit.DAYS.between(startNight, endNight) + 1);
                        })
                        .collect(Collectors.toSet());

                return (long) allNights.size() - nightsWithSleep.size();
            });

    private static LocalDate getFirstNight(LocalDateTime periodStart, LocalDateTime periodEnd) {
        if (periodStart.toLocalTime().isAfter(LocalTime.of(12, 0))) {
            // Началось после полудня -> следующая ночь (текущая дата)
            return periodStart.toLocalDate();
        } else {
            // Началось до полудня -> предыдущая ночь
            return periodStart.toLocalDate().minusDays(1);
        }
    }

    private static LocalDate getLastNight(LocalDateTime periodEnd, LocalDate firstNight) {
        if (periodEnd.toLocalTime().isBefore(LocalTime.of(6, 0))) {
            // Закончилось до 6 утра -> предыдущая ночь
            return periodEnd.toLocalDate().minusDays(1);
        } else {
            // Закончилось после 6 утра -> текущая ночь
            return periodEnd.toLocalDate();
        }
    }

}