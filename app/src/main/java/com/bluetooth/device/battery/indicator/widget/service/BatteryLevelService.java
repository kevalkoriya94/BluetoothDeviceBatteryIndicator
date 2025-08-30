package com.bluetooth.device.battery.indicator.widget.service;

import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.IBinder;
import android.os.ParcelUuid;
import android.os.Process;
import android.preference.PreferenceManager;
import android.util.Log;

import com.bluetooth.device.battery.indicator.widget.reciever.AlarmReceiver;
import com.bluetooth.device.battery.indicator.widget.util.SharedPrefsUtils;
import com.google.firebase.analytics.FirebaseAnalytics;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;


public class BatteryLevelService extends Service {

    /* renamed from: u1 */
    public static final UUID f158u1 = UUID.fromString("00001108-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid u10 = ParcelUuid.fromString("0000111E-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid u11 = ParcelUuid.fromString("0000111F-0000-1000-8000-00805F9B34FB");

    /* renamed from: u2 */
    public static final UUID f159u2 = UUID.fromString("0000111E-0000-1000-8000-00805F9B34FB");

    /* renamed from: u3 */
    public static final UUID f160u3 = UUID.fromString("0000110C-0000-1000-8000-00805F9B34FB");

    /* renamed from: u4 */
    public static final UUID f161u4 = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");

    /* renamed from: u5 */
    public static final UUID f162u5 = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");

    /* renamed from: u6 */
    public static final ParcelUuid f163u6 = ParcelUuid.fromString("0000110B-0000-1000-8000-00805F9B34FB");

    /* renamed from: u7 */
    public static final ParcelUuid f164u7 = ParcelUuid.fromString("0000110A-0000-1000-8000-00805F9B34FB");

    /* renamed from: u8 */
    public static final ParcelUuid f165u8 = ParcelUuid.fromString("00001108-0000-1000-8000-00805F9B34FB");

    /* renamed from: u9 */
    public static final ParcelUuid f166u9 = ParcelUuid.fromString("00001112-0000-1000-8000-00805F9B34FB");
    public BluetoothProfile bluetoothProfile;
    BatteryLevelService btBatteryLevelService;
    private volatile List<DeviceDetails> btDeviceDetails;
    public Context context;
    private PreferenceManagerr manager;
    private final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public class CallbacksManager implements ConnectCallback {
        @Override // com.bluetooth.device.battery.indicator.widget.service.ConnectCallback
        public void someMethod(DeviceDetails deviceDetails) {
        }

        CallbacksManager(BatteryLevelService batteryLevelService) {
            Process.setThreadPriority(-19);
            BatteryLevelService.this.btBatteryLevelService = batteryLevelService;
        }

        @Override // com.bluetooth.device.battery.indicator.widget.service.ConnectCallback
        public void connect1(DeviceDetails deviceDetails, int i) {
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(BatteryLevelService.this.context).edit();
            edit.putInt("levelBT", i);
            edit.apply();
            SharedPrefsUtils.setIntegerPreference(BatteryLevelService.this.context, "levelBT", i);
            Intent intent = new Intent("com.batt.Message");
            try {
                intent.putExtra("btMessage", 7576);
                intent.putExtra(FirebaseAnalytics.Param.LEVEL, i);
                BatteryLevelService.this.sendBroadcast(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
            Intent intent2 = new Intent("com.battery.Level");
            try {
                intent2.putExtra("btMessage", 7576);
                intent2.putExtra(FirebaseAnalytics.Param.LEVEL, i);
                BatteryLevelService.this.sendBroadcast(intent2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            Intent intent3 = new Intent(BatteryLevelService.this, (Class<?>) AlarmReceiver.class);
            intent3.setAction("com.battery.Level");
            try {
                intent3.putExtra("btMessage", 7576);
                intent3.putExtra(FirebaseAnalytics.Param.LEVEL, i);
                BatteryLevelService.this.sendBroadcast(intent3);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }

        @Override // com.bluetooth.device.battery.indicator.widget.service.ConnectCallback
        public void mayBeFailureMgmt(DeviceDetails deviceDetails, int i) {
            BatteryLevelService.this.btBatteryLevelService.readWriteLock.writeLock().lock();
            try {
                deviceDetails.doSomething(-1);
                deviceDetails.setAint1(0);
                deviceDetails.setaBoolean(false);
                if (i == 3 || i == 5 || i == 4) {
                    deviceDetails.setaBoolean2(false);
                    BatteryLevelService.this.btBatteryLevelService.manageFailure(deviceDetails.getDevice());
                }
                BatteryLevelService.this.btBatteryLevelService.readWriteLock.writeLock().unlock();
            } catch (Throwable unused) {
                BatteryLevelService.this.btBatteryLevelService.readWriteLock.writeLock().unlock();
            }
        }

        @Override // com.bluetooth.device.battery.indicator.widget.service.ConnectCallback
        public void sendProgress(DeviceDetails deviceDetails, int i) {
            deviceDetails.setAint1(i);
            Intent intent = new Intent("com.batt.Message");
            try {
                intent.putExtra("btMessage", 7577);
                intent.putExtra("progress", i);
                BatteryLevelService.this.sendBroadcast(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
            Intent intent2 = new Intent("com.battery.Level");
            try {
                intent2.putExtra("btMessage", 7577);
                intent2.putExtra("progress", i);
                BatteryLevelService.this.sendBroadcast(intent2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            Intent intent3 = new Intent(BatteryLevelService.this, (Class<?>) AlarmReceiver.class);
            intent3.setAction("com.battery.Level");
            try {
                intent3.putExtra("btMessage", 7576);
                intent3.putExtra(FirebaseAnalytics.Param.LEVEL, i);
                BatteryLevelService.this.sendBroadcast(intent3);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    private ToggleConnection toggle(DeviceDetails deviceDetails) {
        return new ConnectionManagerBt(getApplicationContext(), new CallbacksManager(this), false);
    }

    public void manageFailure(BluetoothDevice bluetoothDevice) {
        ToggleConnection toggleConnection;
        DeviceDetails m10667b = m10667b(bluetoothDevice);
        if (m10667b.getaBoolean() || m10667b.getaBoolean3()) {
            return;
        }
        this.readWriteLock.writeLock().lock();
        try {
            if (!m10667b.getaBoolean()) {
                m10667b.setAint1(5);
                m10667b.doSomething(-1);
                m10667b.setaBoolean(true);
                if (m10667b.isUuid()) {
                    toggleConnection = toggle(m10667b);
                } else if (m10667b.isUuid1()) {
                    toggleConnection = toggle(m10667b);
                } else if (m10667b.isUuid2()) {
                    toggleConnection = toggle(m10667b);
                } else {
                    toggleConnection = toggle(m10667b);
                }
                if (toggleConnection != null) {
                    toggleConnection.connectDisconnect(m10667b);
                } else {
                    m10667b.setAint1(0);
                    m10667b.setaBoolean(false);
                    Intent intent = new Intent("com.battery.Level");
                    intent.putExtra("btMessage", 7576);
                    intent.putExtra(FirebaseAnalytics.Param.LEVEL, 110);
                    sendBroadcast(intent);
                    Intent intent2 = new Intent(this, (Class<?>) AlarmReceiver.class);
                    intent2.setAction("com.battery.Level");
                    intent2.putExtra("btMessage", 7576);
                    intent2.putExtra(FirebaseAnalytics.Param.LEVEL, 110);
                    sendBroadcast(intent2);
                }
            }
        } catch (Exception e) {
            Log.d("fetchPer", e.getMessage());
            e.printStackTrace();
        } catch (Throwable unused) {
        }
        this.readWriteLock.writeLock().unlock();
    }

    private DeviceDetails m10667b(BluetoothDevice bluetoothDevice) {
        this.readWriteLock.readLock().lock();
        this.readWriteLock.readLock().unlock();
        this.readWriteLock.writeLock().lock();
        DeviceDetails deviceDetails = new DeviceDetails(bluetoothDevice);
        try {
            if (!this.btDeviceDetails.contains(deviceDetails)) {
                this.btDeviceDetails.add(deviceDetails);
                if (this.manager.getIgnoredDevice().contains(bluetoothDevice.getAddress())) {
                    deviceDetails.setaBoolean3(true);
                }
            }
            this.readWriteLock.writeLock().unlock();
        } catch (Throwable unused) {
            this.readWriteLock.writeLock().unlock();
        }
        return deviceDetails;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (this.bluetoothProfile != null) {
            BluetoothAdapter.getDefaultAdapter().closeProfileProxy(1, this.bluetoothProfile);
        }
        stopSelf();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.context = this;
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("device.extra");
        if (bluetoothDevice == null) {
            return 2;
        }
        manageFailure(bluetoothDevice);
        return 2;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }
}
