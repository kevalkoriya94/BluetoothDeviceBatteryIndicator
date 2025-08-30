package com.bluetooth.device.battery.indicator.widget.connections;

import android.bluetooth.BluetoothDevice;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;


public interface ConnectDisconnectInterface extends IInterface {
    void method1(BluetoothDevice bluetoothDevice);

    public static abstract class Class1 extends Binder implements ConnectDisconnectInterface {

        public static class bind implements ConnectDisconnectInterface {
            private final IBinder iBinder;

            bind(IBinder iBinder) {
                this.iBinder = iBinder;
            }

            @Override // com.bluetooth.device.battery.indicator.widget.connections.ConnectDisconnectInterface
            public void method1(BluetoothDevice bluetoothDevice) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.bluetooth.IBluetoothHeadset");
                    if (bluetoothDevice != null) {
                        obtain.writeInt(1);
                        bluetoothDevice.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    try {
                        this.iBinder.transact(2, obtain, obtain2, 0);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.iBinder;
            }
        }

        public static ConnectDisconnectInterface method2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.bluetooth.IBluetoothHeadset");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ConnectDisconnectInterface)) ? new bind(iBinder) : (ConnectDisconnectInterface) queryLocalInterface;
        }
    }
}
