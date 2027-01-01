package com.sloxy.lyrics;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.app.Notification;
import android.content.Intent;

public class MusicListener extends NotificationListenerService {

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        String pkg = sbn.getPackageName();

        if (pkg.equals("com.spotify.music") ||
            pkg.equals("com.google.android.apps.youtube.music")) {

            Notification n = sbn.getNotification();

            CharSequence title = n.extras.getCharSequence(Notification.EXTRA_TITLE);
            CharSequence text = n.extras.getCharSequence(Notification.EXTRA_TEXT);

            Intent intent = new Intent("com.sloxy.lyrics.UPDATE");
            intent.putExtra("title", title == null ? "" : title.toString());
            intent.putExtra("artist", text == null ? "" : text.toString());

            sendBroadcast(intent);
        }
    }
}
