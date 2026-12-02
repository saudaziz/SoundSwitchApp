package com.saudaziz.soundswitch;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView accessStatus;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(48, 64, 48, 32);
        root.setGravity(Gravity.CENTER_VERTICAL);
        root.setBackgroundColor(0xff121b2a);
        TextView title = text("Sound Switch", 30, 0xffffffff);
        root.addView(title);
        TextView info = text("Add the Sound Switch widget from your home screen's Widgets menu. Tap Ring to switch between Normal and Vibrate. Tap Media to mute or unmute playback. Tap Bluetooth to open its system controls.", 17, 0xffc6d4e6);
        info.setPadding(0, 32, 0, 32);
        root.addView(info);
        accessStatus = text("", 15, 0xff99e0c1);
        root.addView(accessStatus);
        Button access = new Button(this);
        access.setText("Open Do Not Disturb access");
        access.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)));
        root.addView(access);
        TextView note = text("If Android blocks a Ring change, grant Sound Switch Do Not Disturb access here. This permission is only used to change the ringer mode.", 14, 0xff9aabc3);
        note.setPadding(0, 24, 0, 0);
        root.addView(note);
        setContentView(root);
    }

    @Override protected void onResume() {
        super.onResume();
        NotificationManager notifications = getSystemService(NotificationManager.class);
        accessStatus.setText(notifications.isNotificationPolicyAccessGranted() ? "Do Not Disturb access: granted" : "Do Not Disturb access: not granted");
        SoundWidget.updateAll(this);
    }

    private TextView text(String value, int size, int color) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        return view;
    }
}
