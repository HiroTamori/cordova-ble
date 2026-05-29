package org.apache.cordova;

public class CordovaPlugin {
    protected CordovaInterface cordova;
    public void initialize(CordovaInterface cordova, CordovaWebView webView) {}
    public boolean execute(String action, CordovaArgs args, CallbackContext callbackContext) throws org.json.JSONException { return false; }
    public void onReset() {}
    public void onActivityResult(int requestCode, int resultCode, android.content.Intent intent) {}
}
