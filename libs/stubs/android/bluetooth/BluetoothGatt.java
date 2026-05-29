package android.bluetooth;

public class BluetoothGatt {
    public static final int GATT_SUCCESS = 0;
    public void close() {}
    public boolean readRemoteRssi() { return false; }
    public boolean discoverServices() { return false; }
    public java.util.List<BluetoothGattService> getServices() { return null; }
    public boolean readCharacteristic(BluetoothGattCharacteristic characteristic) { return false; }
    public boolean writeCharacteristic(BluetoothGattCharacteristic characteristic) { return false; }
    public boolean readDescriptor(BluetoothGattDescriptor descriptor) { return false; }
    public boolean writeDescriptor(BluetoothGattDescriptor descriptor) { return false; }
    public boolean setCharacteristicNotification(BluetoothGattCharacteristic characteristic, boolean enable) { return false; }
}
