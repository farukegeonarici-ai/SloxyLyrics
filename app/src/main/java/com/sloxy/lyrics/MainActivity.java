package com.sloxy.lyrics;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.net.Uri;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(30, 50, 30, 30);

        TextView title = new TextView(this);
        title.setText("SLOXY LYRICS");
        title.setTextSize(28);

        TextView info = new TextView(this);
        info.setText("Müzik ekranı için izinleri etkinleştir.");
        info.setTextSize(16);

        Button overlay = new Button(this);
        overlay.setText("Ekran üzerinde gösterme izni");
        overlay.setOnClickListener(v ->
            startActivity(new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            ))
        );

        Button notification = new Button(this);
        notification.setText("Bildirim erişimini aç");
        notification.setOnClickListener(v ->
            startActivity(new Intent(
                "android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"
            ))
        );

        layout.addView(title);
        layout.addView(info);
        layout.addView(overlay);
        layout.addView(notification);

        setContentView(layout);
    }
}
