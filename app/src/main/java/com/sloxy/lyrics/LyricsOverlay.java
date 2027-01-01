package com.sloxy.lyrics;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.TextView;

public class LyricsOverlay extends Service {
    private WindowManager wm;
    private TextView lyrics;

    @Override
    public void onCreate() {
        super.onCreate();
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        lyrics = new TextView(this);
        lyrics.setText("SLOXY LYRICS\nŞarkı bekleniyor...");
        lyrics.setTextColor(Color.WHITE);
        lyrics.setTextSize(17);
        lyrics.setGravity(Gravity.CENTER);
        lyrics.setBackgroundColor(0x99000000);
        lyrics.setPadding(20, 15, 20, 15);

        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.TOP | Gravity.CENTER_HORIZONTAL;
        params.y = 100;
        wm.addView(lyrics, params);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
