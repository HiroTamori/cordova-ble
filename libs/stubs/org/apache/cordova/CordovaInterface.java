package org.apache.cordova;

public interface CordovaInterface {
    void startActivityForResult(CordovaPlugin plugin, android.content.Intent intent, int requestCode);
    android.app.Activity getActivity();
}
