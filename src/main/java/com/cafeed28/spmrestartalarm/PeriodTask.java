package com.cafeed28.spmrestartalarm;

import java.time.Duration;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class PeriodTask {
    public static long computeInitialDelay(ZoneId tz) {
        if (false) // todo make some build flag to toggle this
            return computeInitialDelayDebug(tz);

        ZonedDateTime now = ZonedDateTime.now(tz);
        int currentHour = now.getHour();
        int nextRunHour = ((currentHour / 4) + 1) * 4;

        ZonedDateTime nextRunTime;
        if (nextRunHour >= 24) {
            nextRunTime = now.plusDays(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
        } else {
            nextRunTime = now.withHour(nextRunHour).withMinute(0).withSecond(0).withNano(0);
        }

        Duration delay = Duration.between(now, nextRunTime);
        return delay.getSeconds();
    }

    public static long computeInitialDelayDebug(ZoneId tz) {
        ZonedDateTime now = ZonedDateTime.now(tz);
        int currentMinute = now.getMinute();
        int nextRunMinute = ((currentMinute / 4) + 1) * 4;

        ZonedDateTime nextRunTime;
        if (nextRunMinute >= 60) {
            nextRunTime = now.plusHours(1).withMinute(0).withSecond(0).withNano(0);
        } else {
            nextRunTime = now.withMinute(nextRunMinute).withSecond(0).withNano(0);
        }

        Duration delay = Duration.between(now, nextRunTime);
        return delay.getSeconds();
    }
}
