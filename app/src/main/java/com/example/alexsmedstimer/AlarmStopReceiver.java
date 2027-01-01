package com.example.alexsmedstimer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class AlarmStopReceiver extends BroadcastReceiver {
    static final String ACTION_STOP_ALARM = "com.example.alexsmedstimer.NOTIFICATION_STOP_ALARM";

    static final String ACTION_SNOOZE = "com.example.alexsmedstimer.SNOOZE";

    @Override
    public void onReceive(Context context, Intent intent) {
        long ring = intent == null ? 0 : intent.getLongExtra(AlarmService.EXTRA_RING, 0);
        if (!AlarmService.isCurrent(ring)) {
            return;
        }
        if (ACTION_SNOOZE.equals(intent.getAction())) {
            AlarmService.snooze(context, ring);
        } else if (ACTION_STOP_ALARM.equals(intent.getAction())) {
            AlarmService.stop(context);
        }
    }
}
