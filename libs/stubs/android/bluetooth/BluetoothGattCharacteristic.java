package android.bluetooth;

import java.util.List;
import java.util.UUID;

public class BluetoothGattCharacteristic {
    public static final int WRITE_TYPE_DEFAULT = 2;
    public static final int WRITE_TYPE_NO_RESPONSE = 1;
    public UUID getUuid() { return null; }
    public int getPermissions() { return 0; }
    public int getProperties() { return 0; }
    public int getWriteType() { return 0; }
    public void setWriteType(int writeType) {}
    public byte[] getValue() { return null; }
    public boolean setValue(byte[] value) { return false; }
    public List<BluetoothGattDescriptor> getDescriptors() { return null; }
}
