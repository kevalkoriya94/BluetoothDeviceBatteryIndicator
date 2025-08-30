package com.bluetooth.device.battery.indicator.widget.connections;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.widget.Toast;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Set;


public class ConnectDisconnect {
    private static BluetoothDevice bluetoothDevice;
    private BluetoothA2dp a2dp;
    private final Context context;
    private BluetoothHeadset headset;
    final int anInt = 0;
    private BluetoothAdapter bluetoothAdapter = null;
    private final BluetoothProfile.ServiceListener listenerHandle = new ListenerHandle();
    private boolean isConnect = false;

    static class SeviceConnection implements ServiceConnection {
        ConnectDisconnectInterface btConnectDisconnectInterface;
        Context context1;

        SeviceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.btConnectDisconnectInterface = ConnectDisconnectInterface.Class1.method2(iBinder);
            Intent intent = new Intent();
            intent.setAction("HEADSET_INTERFACE_CONNECTED");
            this.context1.sendBroadcast(intent);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            try {
                this.btConnectDisconnectInterface.method1(ConnectDisconnect.bluetoothDevice);
                this.btConnectDisconnectInterface = null;
            } catch (Exception unused) {
                this.btConnectDisconnectInterface = null;
            }
        }
    }

    class ListenerHandle implements BluetoothProfile.ServiceListener {
        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i) {
        }

        ListenerHandle() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            if (i == 2) {
                if (ConnectDisconnect.this.isConnect) {
                    if (ConnectDisconnect.bluetoothDevice == null) {
                        ConnectDisconnect.this.method2();
                    }
                    try {
                        Method declaredMethod = BluetoothA2dp.class.getDeclaredMethod("connect", BluetoothDevice.class);
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(bluetoothProfile, ConnectDisconnect.bluetoothDevice);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    ConnectDisconnect connectDisconnect = ConnectDisconnect.this;
                    connectDisconnect.invokeMethod(connectDisconnect.context, ConnectDisconnect.bluetoothDevice);
                    Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                    intent.setFlags(268435456);
                    ConnectDisconnect.this.context.startActivity(intent);
                    return;
                }
                try {
                    Method declaredMethod2 = BluetoothA2dp.class.getDeclaredMethod("disconnect", BluetoothDevice.class);
                    declaredMethod2.setAccessible(true);
                    declaredMethod2.invoke(bluetoothProfile, ConnectDisconnect.bluetoothDevice);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i == 1) {
                if (ConnectDisconnect.bluetoothDevice == null) {
                    ConnectDisconnect.this.method1();
                }
                if (ConnectDisconnect.this.isConnect) {
                    try {
                        Method declaredMethod3 = BluetoothHeadset.class.getDeclaredMethod("connect", BluetoothDevice.class);
                        declaredMethod3.setAccessible(true);
                        declaredMethod3.invoke(bluetoothProfile, ConnectDisconnect.bluetoothDevice);
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                try {
                    Method declaredMethod4 = BluetoothHeadset.class.getDeclaredMethod("disconnect", BluetoothDevice.class);
                    declaredMethod4.setAccessible(true);
                    declaredMethod4.invoke(bluetoothProfile, ConnectDisconnect.bluetoothDevice);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public static class C2184c implements BluetoothProfile.ServiceListener {
        final BluetoothDevice bluetoothDevice1;

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i) {
        }

        C2184c(ConnectDisconnect connectDisconnect, BluetoothDevice bluetoothDevice) {
            this.bluetoothDevice1 = bluetoothDevice;
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            BluetoothA2dp bluetoothA2dp = (BluetoothA2dp) bluetoothProfile;
            try {
                bluetoothA2dp.getClass().getMethod("connect", BluetoothDevice.class).invoke(bluetoothA2dp, this.bluetoothDevice1);
            } catch (Exception unused) {
            }
        }
    }

    static {
        new SeviceConnection();
    }

    public ConnectDisconnect(Context context) {
        this.context = context;
    }

    public void method1() {
        try {
            if (bluetoothDevice == null) {
                for (BluetoothDevice bluetoothDevice2 : this.headset.getConnectedDevices()) {
                    if (this.headset.isAudioConnected(bluetoothDevice2)) {
                        bluetoothDevice = bluetoothDevice2;
                        return;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void method2() {
        for (BluetoothDevice bluetoothDevice2 : this.a2dp.getConnectedDevices()) {
            if (this.a2dp.isA2dpPlaying(bluetoothDevice2)) {
                bluetoothDevice = bluetoothDevice2;
                return;
            }
        }
    }

    public int method3(int i, String str) {
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.cancelDiscovery();
        }
        if (str.equals("")) {
            Toast makeText = Toast.makeText(this.context, "toast", 0);
            makeText.setGravity(17, 0, 0);
            makeText.show();
            return 0;
        }
        this.isConnect = true;
        switchConnection(str, i);
        return 1;
    }

    public void invokeMethod(Context context, BluetoothDevice bluetoothDevice2) {
        try {
            Class<?> cls = Class.forName("android.os.ServiceManager");
            if (((IBinder) cls.getDeclaredMethod("getService", String.class).invoke(cls.newInstance(), "bluetooth_a2dp")) == null) {
                BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new C2184c(this, bluetoothDevice2), 2);
            } else {
                Class.forName("a.a.a").getDeclaredClasses()[0].getDeclaredMethod("asInterface", IBinder.class).setAccessible(true);
            }
        } catch (Exception e) {
            Toast makeText = Toast.makeText(this.context, e.getMessage(), 0);
            makeText.setGravity(17, 0, 0);
            makeText.show();
            Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
            intent.setFlags(268435456);
            this.context.startActivity(intent);
        }
    }

    public void switchConnection(String str, int i) {
        BluetoothAdapter bluetoothAdapter;
        bluetoothDevice = null;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.bluetoothAdapter = defaultAdapter;
        if (defaultAdapter != null && defaultAdapter.isEnabled() && (bluetoothAdapter = this.bluetoothAdapter) != null) {
            Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
            if (bondedDevices.size() > 0) {
                Iterator<BluetoothDevice> it = bondedDevices.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BluetoothDevice next = it.next();
                    if (i2 == 0) {
                        bluetoothDevice = next;
                    }
                    String address = next.getAddress();
                    if (address != null) {
                        if (address.equals(str)) {
                            bluetoothDevice = next;
                            break;
                        } else if (i2 > 48) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        BluetoothAdapter defaultAdapter2 = BluetoothAdapter.getDefaultAdapter();
        this.bluetoothAdapter = defaultAdapter2;
        if (defaultAdapter2 != null) {
            if (i == 1) {
                defaultAdapter2.getProfileProxy(this.context.getApplicationContext(), this.listenerHandle, 1);
            }
            if (i == 2) {
                this.bluetoothAdapter.getProfileProxy(this.context.getApplicationContext(), this.listenerHandle, 2);
            }
            if (i == 3) {
                this.bluetoothAdapter.getProfileProxy(this.context.getApplicationContext(), this.listenerHandle, 19);
            }
        }
    }

    public void manageConnection(int i, String str) {
        this.isConnect = false;
        switchConnection(str, i);
    }
}
