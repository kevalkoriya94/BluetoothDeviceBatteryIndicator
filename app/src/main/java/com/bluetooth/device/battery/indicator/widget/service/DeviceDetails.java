package com.bluetooth.device.battery.indicator.widget.service;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;


public class DeviceDetails {
    private boolean aBoolean = false;
    private boolean aBoolean3 = false;
    private final BluetoothDevice bluetoothDevice;
    ParcelUuid[] uuids;

    public void setAint1(int i) {
    }

    public void setaBoolean2(boolean z) {
    }

    public DeviceDetails(BluetoothDevice bluetoothDevice) {
        this.bluetoothDevice = bluetoothDevice;
    }

    public BluetoothDevice getDevice() {
        return this.bluetoothDevice;
    }

    public void setaBoolean(boolean z) {
        this.aBoolean = z;
    }

    public String getName() {
        try {
            return this.bluetoothDevice.getName();
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public void doSomething(int i) {
        this.aBoolean = false;
    }

    public void setaBoolean3(boolean z) {
        this.aBoolean3 = z;
    }

    public boolean isUuid() {
        try {
            this.uuids = this.bluetoothDevice.getUuids();
        } catch (Exception unused) {
        }
        ParcelUuid[] parcelUuidArr = this.uuids;
        if (parcelUuidArr == null) {
            return false;
        }
        for (ParcelUuid parcelUuid : parcelUuidArr) {
            if (parcelUuid.getUuid().equals(BatteryLevelService.f159u2)) {
                return true;
            }
        }
        return false;
    }

    public boolean isUuid1() {
        try {
            this.uuids = this.bluetoothDevice.getUuids();
        } catch (Exception unused) {
        }
        ParcelUuid[] parcelUuidArr = this.uuids;
        if (parcelUuidArr == null) {
            return false;
        }
        for (ParcelUuid parcelUuid : parcelUuidArr) {
            if (parcelUuid.getUuid().equals(BatteryLevelService.f158u1)) {
                return true;
            }
        }
        return false;
    }

    public boolean isUuid2() {
        try {
            this.uuids = this.bluetoothDevice.getUuids();
        } catch (Exception unused) {
        }
        ParcelUuid[] parcelUuidArr = this.uuids;
        if (parcelUuidArr == null) {
            return false;
        }
        for (ParcelUuid parcelUuid : parcelUuidArr) {
            if (parcelUuid.getUuid().equals(BatteryLevelService.f162u5)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof DeviceDetails) && ((DeviceDetails) obj).getDevice().equals(getDevice());
    }

    public boolean getaBoolean() {
        return this.aBoolean;
    }

    public boolean getaBoolean3() {
        return this.aBoolean3;
    }

    public int hashCode() {
        return this.bluetoothDevice.hashCode();
    }
}
