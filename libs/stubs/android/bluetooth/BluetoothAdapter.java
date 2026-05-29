package android.bluetooth;

import android.content.Intent;

public class BluetoothAdapter {
    public static final String ACTION_STATE_CHANGED = "android.bluetooth.adapter.action.STATE_CHANGED";
    public static final String ACTION_REQUEST_ENABLE = "android.bluetooth.adapter.action.REQUEST_ENABLE";
    public static final int STATE_OFF = 10;
    public static final int STATE_TURNING_ON = 11;
    public static final int STATE_ON = 12;
    public static final int STATE_TURNING_OFF = 13;

    public static BluetoothAdapter getDefaultAdapter() { return null; }
    public boolean startLeScan(LeScanCallback callback) { return false; }
    public void stopLeScan(LeScanCallback callback) {}
    public int getState() { return STATE_ON; }
    public boolean enable() { return false; }
    public boolean disable() { return false; }
    public BluetoothDevice getRemoteDevice(String address) { return null; }

    public interface LeScanCallback {
        void onLeScan(BluetoothDevice device, int rssi, byte[] scanRecord);
    }
}
