package com.example.alexsmedstimer;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class SessionSettingsTest {
    // Exercise the real preference format without touching anyone's alarm settings
    // or registering any test alarms with Android.
    private final Context context = new ContextWrapper(
            InstrumentationRegistry.getInstrumentation().getTargetContext()) {
        @Override public SharedPreferences getSharedPreferences(String name, int mode) {
            return super.getSharedPreferences("test_" + name, mode);
        }
    };

    @Before @After public void clearSettings() {
        context.getSharedPreferences("meds_timer_options", 0).edit().clear().apply();
        context.getSharedPreferences("alex_meds_timer_state", 0).edit().clear().apply();
    }

    @Test public void existingThreeReminderSessionKeepsItsTimes() {
        context.getSharedPreferences("meds_timer_options", 0).edit()
                .putLong("delay_minutes_1", 10).putLong("delay_minutes_2", 20)
                .putLong("delay_minutes_3", 30).apply();
        context.getSharedPreferences("alex_meds_timer_state", 0).edit()
                .putBoolean("active", true).putBoolean("alarm_fired_1", true)
                .putLong("alarm_time_2", 20000).putLong("alarm_time_3", 30000).apply();

        assertArrayEquals(new long[]{10, 20, 30}, ReminderSettings.getDelayMinutes(context));
        assertTrue(ReminderSettings.saveDelayMinutes(context, new long[]{5}));
        assertArrayEquals(new long[]{5}, ReminderSettings.getDelayMinutes(context));
        assertEquals(3, AlarmScheduler.sessionCount(context));
        assertEquals(2, AlarmScheduler.getRemainingAlarms(context).size());
        assertEquals(30000, AlarmScheduler.getRemainingAlarms(context).get(1).timeMillis);
    }

    @Test public void rejectedEditLeavesSettingsAlone() {
        assertTrue(ReminderSettings.saveDelayMinutes(context, new long[]{15, 30}));
        assertFalse(ReminderSettings.saveDelayMinutes(context, new long[]{30, 20, 10}));
        ReminderSettings.setOption(context, ReminderSettings.BLACK, true);
        ReminderSettings.setOption(context, ReminderSettings.COUNTDOWN, false);
        assertTrue(ReminderSettings.option(context, ReminderSettings.BLACK));
        assertFalse(ReminderSettings.option(context, ReminderSettings.COUNTDOWN));
        assertArrayEquals(new long[]{15, 30}, ReminderSettings.getDelayMinutes(context));
    }
}
