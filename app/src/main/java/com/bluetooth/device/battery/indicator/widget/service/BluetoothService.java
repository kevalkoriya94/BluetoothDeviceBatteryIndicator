package com.bluetooth.device.battery.indicator.widget.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import com.bluetooth.device.battery.indicator.widget.activity.MainActivity;


public class BluetoothService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (MainActivity.btMyNotification != null) {
            startForeground(1, MainActivity.btMyNotification.builder.build());
        }
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        stopSelf();
    }
}
