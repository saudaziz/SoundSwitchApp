package com.saudaziz.soundswitch;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.provider.Settings;
import android.widget.RemoteViews;
import android.widget.Toast;

public class SoundWidget extends AppWidgetProvider {
    private static final String RING = "com.saudaziz.soundswitch.RING";
    private static final String MEDIA = "com.saudaziz.soundswitch.MEDIA";

    @Override public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();
        if (RING.equals(action) || MEDIA.equals(action)) {
            AudioManager audio = context.getSystemService(AudioManager.class);
            try {
                if (RING.equals(action)) {
                    int next = audio.getRingerMode() == AudioManager.RINGER_MODE_VIBRATE
                            ? AudioManager.RINGER_MODE_NORMAL : AudioManager.RINGER_MODE_VIBRATE;
                    audio.setRingerMode(next);
                } else {
                    audio.adjustStreamVolume(AudioManager.STREAM_MUSIC,
                            audio.isStreamMute(AudioManager.STREAM_MUSIC)
                                    ? AudioManager.ADJUST_UNMUTE : AudioManager.ADJUST_MUTE, 0);
                }
            } catch (SecurityException exception) {
                Toast.makeText(context, "Open Sound Switch and grant Do Not Disturb access", Toast.LENGTH_LONG).show();
            }
        }
        updateAll(context);
    }

    @Override public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        for (int id : ids) update(context, manager, id);
    }

    static void updateAll(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        int[] ids = manager.getAppWidgetIds(new ComponentName(context, SoundWidget.class));
        for (int id : ids) update(context, manager, id);
    }

    private static void update(Context context, AppWidgetManager manager, int id) {
        AudioManager audio = context.getSystemService(AudioManager.class);
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.sound_widget);
        boolean vibrate = audio.getRingerMode() == AudioManager.RINGER_MODE_VIBRATE;
        boolean muted = audio.isStreamMute(AudioManager.STREAM_MUSIC);
        views.setTextViewText(R.id.ring_status, vibrate ? "VIBRATE" : "NORMAL");
        views.setTextViewText(R.id.media_status, muted ? "OFF" : "ON");
        views.setTextColor(R.id.media_status, muted ? 0xffe8a2a2 : 0xff80d8b3);
        views.setOnClickPendingIntent(R.id.ring_control, broadcast(context, id, RING));
        views.setOnClickPendingIntent(R.id.media_control, broadcast(context, id, MEDIA));
        Intent bluetooth = new Intent(Settings.ACTION_BLUETOOTH_SETTINGS);
        bluetooth.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        PendingIntent settings = PendingIntent.getActivity(context, id, bluetooth,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.bluetooth_control, settings);
        manager.updateAppWidget(id, views);
    }

    private static PendingIntent broadcast(Context context, int id, String action) {
        Intent intent = new Intent(context, SoundWidget.class).setAction(action);
        int code = id * 2 + (RING.equals(action) ? 0 : 1);
        return PendingIntent.getBroadcast(context, code, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }
}
