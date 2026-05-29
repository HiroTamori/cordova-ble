package org.apache.cordova;

public class PluginResult {
    public enum Status {
        OK, NO_RESULT, ERROR
    }

    public PluginResult(Status status) {}
    public PluginResult(Status status, String message) {}
    public PluginResult(Status status, org.json.JSONObject message) {}
    public PluginResult(Status status, byte[] message) {}
    public void setKeepCallback(boolean keepCallback) {}
}
