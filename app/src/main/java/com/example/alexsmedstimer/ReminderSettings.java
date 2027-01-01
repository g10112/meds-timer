package com.example.alexsmedstimer;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Locale;

/**
 * All editable reminder timing defaults live here.
 *
 * Times are measured in whole minutes AFTER the user presses Start.
 * They are not hours of the day and are not intervals between reminders.
 *
 * This preferences file is separate from AlarmScheduler's session state, so
 * ending a session never wipes out the user's chosen reminder times.
 */
final class ReminderSettings {
    static final int MAX_COUNT = 3;
    static final long SNOOZE_MS = 5 * 60_000L;
    private static final String KEY_COUNT = "reminder_count";
    static final String BLACK = "black_theme";
    static final String COUNTDOWN = "countdown";
    static final long MAX_DELAY_MINUTES = 48L * 60L;
    static final long MINUTE_MS = 60_000L;
    private static final long[] DEFAULT_MINUTES = {210L, 420L, 630L};
    private static final String PREFS = "meds_timer_options";
    private static final String KEY_DELAY_PREFIX = "delay_minutes_";

    private ReminderSettings() {}

    static long[] getDefaultMinutes() {
        return DEFAULT_MINUTES.clone();
    }

    static boolean option(Context context, String key) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .getBoolean(key, COUNTDOWN.equals(key));
    }

    static void setOption(Context context, String key, boolean enabled) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putBoolean(key, enabled).apply();
    }

    static boolean fitsSnooze(long now, long nextAlarm) {
        return nextAlarm == 0 || now + SNOOZE_MS < nextAlarm;
    }

    static long[] getDelayMinutes(Context context) {
        SharedPreferences options = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        int count = options.getInt(KEY_COUNT, MAX_COUNT);
        if (count < 1 || count > MAX_COUNT) {
            return getDefaultMinutes();
        }
        long[] minutes = new long[count];
        for (int index = 0; index < minutes.length; index++) {
            minutes[index] = options.getLong(KEY_DELAY_PREFIX + (index + 1), DEFAULT_MINUTES[index]);
        }
        // Invalid/stale preferences must never lead to unsafe alarm schedules.
        return isValidDelayMinutes(minutes) ? minutes : getDefaultMinutes();
    }

    static synchronized boolean saveDelayMinutes(Context context, long[] minutes) {
        if (!isValidDelayMinutes(minutes)) {
            return false;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit();
        edit.putInt(KEY_COUNT, minutes.length);
        for (int index = 0; index < minutes.length; index++) {
            edit.putLong(KEY_DELAY_PREFIX + (index + 1), minutes[index]);
        }
        return edit.commit();
    }

    static boolean isValidDelayMinutes(long[] minutes) {
        if (minutes == null || minutes.length < 1 || minutes.length > MAX_COUNT) {
            return false;
        }
        long previous = 0L;
        for (long delay : minutes) {
            if (delay <= previous || delay > MAX_DELAY_MINUTES) {
                return false;
            }
            previous = delay;
        }
        return true;
    }

    /** Accepts a simple H:MM duration after Start, never a clock time. */
    static long parseClockDuration(String value) {
        if (value == null || !value.trim().matches("[0-9]{1,2}:[0-9]{2}")) {
            return -1L;
        }
        String[] parts = value.trim().split(":");
        long hours = Long.parseLong(parts[0]);
        long minutes = Long.parseLong(parts[1]);
        return minutes >= 60L ? -1L : hours * 60L + minutes;
    }

    static String formatClockDuration(long minutes) {
        return String.format(Locale.US, "%d:%02d", minutes / 60, minutes % 60);
    }

    static String formatDelayMinutes(long minutes) {
        long hours = minutes / 60L;
        long remainder = minutes % 60L;
        if (hours == 0L) {
            return minutes + (minutes == 1L ? " minute" : " minutes");
        }
        String hoursText = hours + (hours == 1L ? " hour" : " hours");
        return remainder == 0L ? hoursText : hoursText + " " + remainder + (remainder == 1L ? " minute" : " minutes");
    }
}
