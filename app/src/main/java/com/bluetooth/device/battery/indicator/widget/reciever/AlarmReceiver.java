package com.bluetooth.device.battery.indicator.widget.reciever;

import android.app.ActivityManager;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.RemoteViews;

import com.bluetooth.device.battery.indicator.widget.R;
import com.bluetooth.device.battery.indicator.widget.activity.MainActivity;
import com.bluetooth.device.battery.indicator.widget.service.BatteryLevelService;
import com.bluetooth.device.battery.indicator.widget.util.SharedPrefsUtils;
import com.bluetooth.device.battery.indicator.widget.widget.UpdatingWidget;
import com.google.firebase.analytics.FirebaseAnalytics;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;


public class AlarmReceiver extends BroadcastReceiver {
    List<BluetoothDevice> connected;
    RemoteViews view;

    @Override
    public void onReceive(Context context, Intent intent) {
        int r3;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter.isEnabled()) {
            this.view = new RemoteViews(context.getPackageName(), R.layout.widget_broadcast1);
            this.connected = ((BluetoothManager) context.getSystemService("bluetooth")).getConnectedDevices(7);
            for (BluetoothDevice bluetoothDevice : defaultAdapter.getBondedDevices()) {
                if (isConnected(bluetoothDevice)) {
                    this.connected.add(bluetoothDevice);
                }
            }
            if (intent.getAction().equals("update")) {
                if (this.connected.size() <= 0) {
                    this.view.setTextViewText(R.id.tvWidget, "?");
                    this.view.setTextViewText(R.id.txtName, "0 Connected");
                    this.view.setProgressBar(R.id.progressBar, 100, 0, false);
                    AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                    if (MainActivity.btMyNotification != null) {
                        MainActivity.btMyNotification.updateStatus(context.getResources().getString(R.string.app_name3), "No device Connected");
                        return;
                    }
                    return;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    BluetoothDevice remoteDevice = defaultAdapter.getRemoteDevice(this.connected.get(0).getAddress());
                    int battery_level = getBattery_level(remoteDevice);
                    if (battery_level != -1) {
                        this.view.setTextViewText(R.id.tvWidget, battery_level + "");
                        this.view.setTextViewText(R.id.txtName, remoteDevice.getName());
                        this.view.setProgressBar(R.id.progressBar, 100, battery_level, false);
                        AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                        if (MainActivity.btMyNotification != null) {
                            String name = remoteDevice.getName();
                            MainActivity.btMyNotification.updateStatus(name, battery_level + "%");
                            return;
                        }
                        return;
                    }
                    this.view.setTextViewText(R.id.tvWidget, "?");
                    this.view.setTextViewText(R.id.txtName, "0 Connected");
                    this.view.setProgressBar(R.id.progressBar, 100, 0, false);
                    AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                    if (MainActivity.btMyNotification != null) {
                        MainActivity.btMyNotification.updateStatus(remoteDevice.getName(), "?");
                        return;
                    }
                    return;
                }
                if (isMyServiceRunning(BatteryLevelService.class, context)) {
                    return;
                }
                context.startService(new Intent(context, (Class<?>) BatteryLevelService.class).putExtra("device.extra", this.connected.get(0)).putExtra("device.new", true));
                return;
            }
            if (intent.getAction().equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (Build.VERSION.SDK_INT >= 26) {
                    BluetoothDevice remoteDevice2 = defaultAdapter.getRemoteDevice(bluetoothDevice2.getAddress());
                    int battery_level2 = getBattery_level(remoteDevice2);
                    if (battery_level2 != -1) {
                        this.view.setTextViewText(R.id.tvWidget, battery_level2 + "");
                        this.view.setTextViewText(R.id.txtName, remoteDevice2.getName());
                        this.view.setProgressBar(R.id.progressBar, 100, battery_level2, false);
                        AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                        if (MainActivity.btMyNotification != null) {
                            MainActivity.btMyNotification.updateStatus(remoteDevice2.getName(), battery_level2 + "%");
                            return;
                        }
                        return;
                    }
                    this.view.setTextViewText(R.id.tvWidget, "?");
                    this.view.setTextViewText(R.id.txtName, "0 Connected");
                    this.view.setProgressBar(R.id.progressBar, 100, 0, false);
                    AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                    if (MainActivity.btMyNotification != null) {
                        MainActivity.btMyNotification.updateStatus(remoteDevice2.getName(), "?");
                        return;
                    }
                    return;
                }
                if (this.connected.size() <= 0 || isMyServiceRunning(BatteryLevelService.class, context)) {
                    return;
                }
                context.startService(new Intent(context, (Class<?>) BatteryLevelService.class).putExtra("device.extra", this.connected.get(0)).putExtra("device.new", true));
                return;
            }
            if (intent.getAction().equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                if (this.connected.size() == 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        r3 = 0;
                        SharedPrefsUtils.setBooleanPreference(context, "hsp", false);
                    } else {
                        r3 = 0;
                    }
                    this.view.setTextViewText(R.id.tvWidget, "?");
                    this.view.setTextViewText(R.id.txtName, "0 Connected");
                    this.view.setProgressBar(R.id.progressBar, 100, r3, false);
                    AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                    if (MainActivity.btMyNotification != null) {
                        MainActivity.btMyNotification.updateStatus(context.getResources().getString(R.string.app_name3), "?");
                        return;
                    }
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                int intExtra = intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, 0);
                int intExtra2 = intent.getIntExtra("progress", 0);
                if (intExtra > 0) {
                    SharedPrefsUtils.setIntegerPreference(context, FirebaseAnalytics.Param.LEVEL, intExtra);
                    this.view.setTextViewText(R.id.tvWidget, intExtra + "");
                    if (this.connected.size() > 0) {
                        this.view.setTextViewText(R.id.txtName, this.connected.get(0).getName());
                    } else {
                        this.view.setTextViewText(R.id.txtName, "Device connected");
                    }
                    this.view.setProgressBar(R.id.progressBar, 100, intExtra, false);
                    AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                    context.stopService(new Intent(context, (Class<?>) BatteryLevelService.class));
                    try {
                        context.unregisterReceiver(this);
                    } catch (Exception unused) {
                    }
                    if (MainActivity.btMyNotification == null || this.connected.size() <= 0) {
                        return;
                    }
                    MainActivity.btMyNotification.updateStatus(this.connected.get(0).getName(), intExtra + "%");
                    return;
                }
                if (intExtra2 == -1) {
                    if (this.connected.size() > 0) {
                        int integerPreference = SharedPrefsUtils.getIntegerPreference(context, FirebaseAnalytics.Param.LEVEL, -1);
                        if (integerPreference != -1) {
                            this.view.setTextViewText(R.id.tvWidget, integerPreference + "");
                            this.view.setTextViewText(R.id.txtName, this.connected.get(0).getName());
                            this.view.setProgressBar(R.id.progressBar, 100, integerPreference, false);
                            AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                            context.stopService(new Intent(context, (Class<?>) BatteryLevelService.class));
                            try {
                                context.unregisterReceiver(this);
                            } catch (Exception unused2) {
                            }
                            if (MainActivity.btMyNotification != null) {
                                MainActivity.btMyNotification.updateStatus(this.connected.get(0).getName(), integerPreference + "%");
                                return;
                            }
                            return;
                        }
                        this.view.setTextViewText(R.id.tvWidget, "?");
                        this.view.setTextViewText(R.id.txtName, "0 Connected");
                        this.view.setProgressBar(R.id.progressBar, 100, 0, false);
                        AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                        context.stopService(new Intent(context, (Class<?>) BatteryLevelService.class));
                        context.unregisterReceiver(this);
                        context.unregisterReceiver(this);
                        if (MainActivity.btMyNotification == null) {
                            MainActivity.btMyNotification.updateStatus(this.connected.get(0).getName(), "?");
                            return;
                        }
                        return;
                    }
                    this.view.setTextViewText(R.id.tvWidget, "?");
                    this.view.setTextViewText(R.id.txtName, "0 Connected");
                    this.view.setProgressBar(R.id.progressBar, 100, 0, false);
                    AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) UpdatingWidget.class), this.view);
                    context.stopService(new Intent(context, (Class<?>) BatteryLevelService.class));
                    try {
                        context.unregisterReceiver(this);
                    } catch (Exception unused3) {
                    }
                    if (MainActivity.btMyNotification != null) {
                        MainActivity.btMyNotification.updateStatus(context.getResources().getString(R.string.app_name3), "No device Connected");
                    }
                }
            }
        }
    }

    public static boolean isConnected(BluetoothDevice bluetoothDevice) {
        BluetoothAdapter defaultAdapter;
        try {
            if (((Boolean) bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null)).booleanValue() && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null) {
                return 2 == defaultAdapter.getProfileConnectionState(1);
            }
            return false;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public static boolean isMyServiceRunning(Class<?> cls, Context context) {
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) context.getSystemService("activity")).getRunningServices(Integer.MAX_VALUE).iterator();
        while (it.hasNext()) {
            if (cls.getName().equals(it.next().service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    public static int getBattery_level(BluetoothDevice bluetoothDevice) {
        bluetoothDevice.getName();
        try {
            Method method = bluetoothDevice.getClass().getMethod("getBatteryLevel", new Class[0]);
            if (method != null) {
                return ((Integer) method.invoke(bluetoothDevice, new Object[0])).intValue();
            }
            return -1;
        } catch (Exception unused) {
            return -1;
        }
    }
}
