package ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions;

import ru.yandex.practicum.sleeptracker.Chronotype;
import ru.yandex.practicum.sleeptracker.NamedFunction;
import ru.yandex.practicum.sleeptracker.SleepSession;

import java.time.LocalTime;
import java.util.List;

public class UserChronotypeGetter {
    public static final NamedFunction<List<SleepSession>, Chronotype> GET_USER_CHRONOTYPE =
            new NamedFunction<>("Хронотип пользователя", list -> {

                long owl = list.stream()
                        .filter(s -> {
                            LocalTime start = s.getSleepSessionStart().toLocalTime();
                            LocalTime end = s.getSleepSessionEnd().toLocalTime();
                            return start.isAfter(LocalTime.of(23, 0)) &&
                                    end.isAfter(LocalTime.of(9, 0));
                        })
                        .count();

                long lark = list.stream()
                        .filter(s -> {
                            LocalTime start = s.getSleepSessionStart().toLocalTime();
                            LocalTime end = s.getSleepSessionEnd().toLocalTime();
                            return start.isBefore(LocalTime.of(22, 0)) &&
                                    end.isBefore(LocalTime.of(7, 0));
                        })
                        .count();

                long pigeon = list.size() - owl - lark;

                if (owl > lark && owl > pigeon) return Chronotype.OWL;
                if (lark > owl && lark > pigeon) return Chronotype.LARK;
                return Chronotype.PIGEON;
            });
}
