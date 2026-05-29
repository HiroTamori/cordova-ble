## Cordova BLE Plugin

This plugin implements BLE support for Android and iOS. Enable your Cordova and PhoneGap mobile applications to communicate with all sorts of BLE devices.

Available functionality:

* Scan for BLE devices
* Establish connections
* List services, characteristics and descriptors
* Read and write the values of characteristics and descriptors
* Request notification of changes to the values of characteristics
* Poll RSSI (signal strength) of a device

### Use Evothings Studio for fast and easy BLE mobile app development

This plugin is used in Evothings Studio, and is compatible with Apache Cordova and PhoneGap.

[Evothings Studio](http://evothings.com) is a development and prototyping tool for making Cordova/PhoneGap apps. With Evothings Studio the edit/run turn-around cycle is just a second or two, which is much faster compared to the traditional method of rebuilding the Cordova project for each update.

[![Evothings Studio Workflow](http://evomedia.evothings.com/2013/11/illustration_ble_plugin.jpg)](http://evothings.com)

See [Evothings Examples](http://evothings.com/doc/examples/examples.html) for comprehensive examples of mobile apps that communicate over Bluetooth Low Energy, and which you can use for your own projects to get quickly up and running.

### Scan Result Data

When scanning for BLE devices using `startScan()`, the callback receives a `DeviceInfo` object with the following properties:

| Property | Type | Description |
|---|---|---|
| `address` | string | Uniquely identifies the device. Pass this to `connect()`. The format depends on the host platform. |
| `rssi` | number | A negative integer, the signal strength in decibels. |
| `name` | string | The device's name, or nil. |
| `scanRecord` | string | Base64-encoded binary data. Its meaning is device-specific. Not available on iOS. |
| `advertisementData` | object | Object containing some of the data from the scan record. **Available only on iOS.** |

#### advertisementData (iOS only)

On iOS, the `advertisementData` object is included in scan results and contains data extracted from the device's advertisement packets. Some or all of the fields may be undefined, depending on the BLE device and the iOS version.

| Field | Type | Description |
|---|---|---|
| `kCBAdvDataLocalName` | string | The device's name. Equal to `DeviceInfo.name`. |
| `kCBAdvDataChannel` | number | A positive integer, the BLE channel on which the device listens for connections. This is generally not useful for application logic. |
| `kCBAdvDataIsConnectable` | boolean | `true` if the device accepts connections, `false` otherwise. |
| `kCBAdvDataServiceUUIDs` | array | Array of strings, the UUIDs of services advertised by the device. Formatted according to RFC 4122, all lowercase. |
| `kCBAdvDataManufacturerData` | string | Base64-encoded binary data. Used by BLE devices to advertise custom data that doesn't fit into any of the other fields. |

Additional fields beyond those listed above may also be present, depending on the OS version and BLE device.

**Example scan result on iOS:**

```javascript
{
  "address": "A1B2C3D4-E5F6-7890-ABCD-EF1234567890",
  "rssi": -55,
  "name": "MyBLEDevice",
  "scanRecord": "",
  "advertisementData": {
    "kCBAdvDataLocalName": "MyBLEDevice",
    "kCBAdvDataChannel": 37,
    "kCBAdvDataIsConnectable": true,
    "kCBAdvDataServiceUUIDs": ["180d", "180f"],
    "kCBAdvDataManufacturerData": "AQID"
  }
}
```

### Documentation

Reference documentation is available in the [ble.js](https://github.com/evothings/cordova-ble/blob/master/ble.js) source file.

To build the documentation using [jsdoc](https://github.com/jsdoc3/jsdoc), run this command:

    jsdoc -l -c conf.json ble.js

The file [introduction.md](introduction.md) contains a general introduction to BLE programming.

### Getting started tutorial

Read the [BLE app development tutorial](http://evothings.com/ble-app-development-explained/) to get started with your BLE mobile application.

[![BLE Mobile App Development Video](http://evomedia.evothings.com/2013/11/youtube_ble_example_start.png)](http://www.youtube.com/watch?v=A7uxNS_0QOI)

### Download Evothings Studio

[Download Evothings Studio now](http://evothings.com/download/) - it is fun and easy to get started. And it is all open source!
