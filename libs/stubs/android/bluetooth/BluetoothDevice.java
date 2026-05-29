package android.bluetooth;

import android.content.Context;

public class BluetoothDevice {
    public String getAddress() { return ""; }
    public String getName() { return ""; }
    public BluetoothGatt connectGatt(Context context, boolean autoConnect, BluetoothGattCallback callback) { return null; }
}
