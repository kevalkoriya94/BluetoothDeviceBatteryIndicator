package com.bluetooth.device.battery.indicator.widget.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;

import com.bluetooth.device.battery.indicator.widget.R;
import com.bluetooth.device.battery.indicator.widget.activity.MainActivity;
import com.bluetooth.device.battery.indicator.widget.util.SharedPrefsUtils;
import com.onesignal.core.internal.database.impl.OneSignalDbContract;


public class NotificationHelper extends Notification {
    final String CHANNEL_ID = "channel_name_battery";
    public final NotificationCompat.Builder builder;
    final Context context;
    final NotificationManager notificationManager;

    public NotificationHelper(Context context) {
        this.context = context;
        Intent putExtra = new Intent(context, (Class<?>) MainActivity.class).putExtra("optimize", "yes");
        putExtra.setFlags(268468224);
        this.builder = new NotificationCompat.Builder(context, "channel_name_battery").setSmallIcon(R.drawable.ic_notifications_icon).setContentTitle(context.getResources().getString(R.string.app_name3)).setContentText("No device connected").setStyle(new NotificationCompat.BigTextStyle()).setAutoCancel(true).setPriority(1).setContentIntent(PendingIntent.getActivity(context, 0, putExtra, Build.VERSION.SDK_INT >= 31 ? 33554432 : 1073741824)).setOnlyAlertOnce(true);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
        this.notificationManager = notificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(new NotificationChannel("channel_name_battery", "Channel Name", 4));
        }
    }

    public void updateStatus(String str, String str2) {
        if (SharedPrefsUtils.getBooleanPreference(this.context, NotificationCompat.CATEGORY_SERVICE, false)) {
            this.builder.setContentText("Headset Battery : " + str2);
            this.builder.setContentTitle(str);
            Notification build = this.builder.build();
            build.flags |= 32;
            this.notificationManager.notify(1, build);
        }
    }
}
