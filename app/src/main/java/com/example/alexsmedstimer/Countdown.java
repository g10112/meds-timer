package com.example.alexsmedstimer;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

import java.util.List;

/** Android draws the running clock without a background service or periodic wakeups. */
final class Countdown {
    private static final String CHANNEL = "next_reminder";
    private static final int ID = 4703;

    private Countdown() {}

    static void update(Context context) {
        NotificationManager manager = context.getSystemService(NotificationManager.class);
        List<AlarmScheduler.AlarmEntry> alarms = AlarmScheduler.getRemainingAlarms(context);
        if (alarms.isEmpty() || !ReminderSettings.option(context, ReminderSettings.COUNTDOWN)
                || !AlarmScheduler.canScheduleExactAlarms(context)
                || context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            manager.cancel(ID);
            return;
        }

        long next = alarms.get(0).timeMillis;
        long remaining = next - System.currentTimeMillis();
        if (remaining <= 0) {
            manager.cancel(ID);
            return;
        }
        NotificationChannel channel = new NotificationChannel(
                CHANNEL, "Next reminder countdown", NotificationManager.IMPORTANCE_LOW);
        channel.setSound(null, null);
        channel.setShowBadge(false);
        manager.createNotificationChannel(channel);
        Intent open = new Intent(context, MainActivity.class).addFlags(
                Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        PendingIntent tap = PendingIntent.getActivity(context, ID, open, PendingIntent.FLAG_IMMUTABLE);
        Notification notice = new Notification.Builder(context, CHANNEL)
                .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                .setContentTitle("Next reminder at " + AlarmScheduler.formatAlarmTime(context, next))
                .setContentText(alarms.size() == 1 ? "Last reminder" : alarms.size() + " reminders left")
                .setWhen(next)
                .setUsesChronometer(true)
                .setChronometerCountDown(true)
                .setTimeoutAfter(remaining)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .setVisibility(Notification.VISIBILITY_PRIVATE)
                .setContentIntent(tap)
                .build();
        manager.notify(ID, notice);
    }
}
