package org.apache.cordova;

public class CallbackContext {
    public void success() {}
    public void success(String message) {}
    public void success(int message) {}
    public void success(byte[] message) {}
    public void success(org.json.JSONArray message) {}
    public void success(org.json.JSONObject message) {}
    public void error(String message) {}
    public void error(int message) {}
    public void sendPluginResult(PluginResult pluginResult) {}
}
