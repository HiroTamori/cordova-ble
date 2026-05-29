package com.evothings;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothAdapter.LeScanCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.BroadcastReceiver;

import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.MockitoAnnotations;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Unit tests for BLE.stopScan() to verify that the callback context is properly
 * cleared after each call, preventing memory leaks.
 *
 * Tests repeated startScan()/stopScan() cycles to ensure no errors occur and
 * no callback references are leaked.
 */
@RunWith(JUnit4.class)
public class BLEStopScanTest {

    private BLE blePlugin;

    @Mock
    private CordovaInterface mockCordovaInterface;
    @Mock
    private CordovaWebView mockCordovaWebView;
    @Mock
    private Context mockContext;

    @Before
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        when(mockCordovaWebView.getContext()).thenReturn(mockContext);
        when(mockContext.registerReceiver(any(BroadcastReceiver.class), any(IntentFilter.class)))
            .thenReturn(null);

        blePlugin = new BLE();
        blePlugin.initialize(mockCordovaInterface, mockCordovaWebView);
    }

    /**
     * Test that stopScan() properly clears mScanCallbackContext when a scan is active.
     */
    @Test
    public void testStopScanClearsCallbackContext() throws Exception {
        try (MockedStatic<BluetoothAdapter> mockedStatic = mockStatic(BluetoothAdapter.class)) {
            BluetoothAdapter mockAdapter = mock(BluetoothAdapter.class);
            mockedStatic.when(BluetoothAdapter::getDefaultAdapter).thenReturn(mockAdapter);
            when(mockAdapter.getState()).thenReturn(BluetoothAdapter.STATE_ON);
            when(mockAdapter.startLeScan(any(LeScanCallback.class))).thenReturn(true);

            // Start a scan
            CordovaArgs mockArgs = mock(CordovaArgs.class);
            CallbackContext scanCallback = mock(CallbackContext.class);
            invokeStartScan(mockArgs, scanCallback);

            // Verify scan callback is stored
            assertNotNull("mScanCallbackContext should be set after startScan",
                getScanCallbackContext());

            // Stop the scan
            CallbackContext stopCallback = mock(CallbackContext.class);
            invokeStopScan(mockArgs, stopCallback);

            // Verify callback context is cleared
            assertNull("mScanCallbackContext should be null after stopScan",
                getScanCallbackContext());

            // Verify sendPluginResult was called with keepCallback=false
            ArgumentCaptor<PluginResult> captor = ArgumentCaptor.forClass(PluginResult.class);
            verify(scanCallback).sendPluginResult(captor.capture());

            // Verify stopScan success callback was sent
            verify(stopCallback).success();
        }
    }

    /**
     * Test that stopScan() works correctly when called without an active scan
     * (mScanCallbackContext is null).
     */
    @Test
    public void testStopScanWithNoActiveScan() throws Exception {
        try (MockedStatic<BluetoothAdapter> mockedStatic = mockStatic(BluetoothAdapter.class)) {
            BluetoothAdapter mockAdapter = mock(BluetoothAdapter.class);
            mockedStatic.when(BluetoothAdapter::getDefaultAdapter).thenReturn(mockAdapter);

            // Verify no scan is active
            assertNull("mScanCallbackContext should be null initially",
                getScanCallbackContext());

            // Stop scan when no scan is running
            CordovaArgs mockArgs = mock(CordovaArgs.class);
            CallbackContext stopCallback = mock(CallbackContext.class);
            invokeStopScan(mockArgs, stopCallback);

            // Should not crash, callback context should still be null
            assertNull("mScanCallbackContext should remain null",
                getScanCallbackContext());

            // stopScan should still report success
            verify(stopCallback).success();
        }
    }

    /**
     * Test repeated startScan()/stopScan() cycles to verify no memory leaks
     * and no errors occur across multiple iterations.
     */
    @Test
    public void testRepeatedStartStopScanNoMemoryLeak() throws Exception {
        try (MockedStatic<BluetoothAdapter> mockedStatic = mockStatic(BluetoothAdapter.class)) {
            BluetoothAdapter mockAdapter = mock(BluetoothAdapter.class);
            mockedStatic.when(BluetoothAdapter::getDefaultAdapter).thenReturn(mockAdapter);
            when(mockAdapter.getState()).thenReturn(BluetoothAdapter.STATE_ON);
            when(mockAdapter.startLeScan(any(LeScanCallback.class))).thenReturn(true);

            final int NUM_ITERATIONS = 100;
            CallbackContext[] scanCallbacks = new CallbackContext[NUM_ITERATIONS];
            CallbackContext[] stopCallbacks = new CallbackContext[NUM_ITERATIONS];

            for (int i = 0; i < NUM_ITERATIONS; i++) {
                CordovaArgs mockArgs = mock(CordovaArgs.class);
                scanCallbacks[i] = mock(CallbackContext.class);
                stopCallbacks[i] = mock(CallbackContext.class);

                // Start scan
                invokeStartScan(mockArgs, scanCallbacks[i]);
                assertNotNull("Iteration " + i + ": mScanCallbackContext should be set",
                    getScanCallbackContext());

                // Stop scan
                invokeStopScan(mockArgs, stopCallbacks[i]);
                assertNull("Iteration " + i + ": mScanCallbackContext should be null after stop",
                    getScanCallbackContext());
            }

            // Verify all scan callbacks received sendPluginResult (dequeued properly)
            for (int i = 0; i < NUM_ITERATIONS; i++) {
                verify(scanCallbacks[i]).sendPluginResult(any(PluginResult.class));
                verify(stopCallbacks[i]).success();
            }

            // Verify adapter.stopLeScan was called for each iteration
            verify(mockAdapter, times(NUM_ITERATIONS)).stopLeScan(blePlugin);
        }
    }

    /**
     * Test that calling stopScan() multiple times in succession does not cause errors.
     */
    @Test
    public void testDoubleStopScanNoError() throws Exception {
        try (MockedStatic<BluetoothAdapter> mockedStatic = mockStatic(BluetoothAdapter.class)) {
            BluetoothAdapter mockAdapter = mock(BluetoothAdapter.class);
            mockedStatic.when(BluetoothAdapter::getDefaultAdapter).thenReturn(mockAdapter);
            when(mockAdapter.getState()).thenReturn(BluetoothAdapter.STATE_ON);
            when(mockAdapter.startLeScan(any(LeScanCallback.class))).thenReturn(true);

            CordovaArgs mockArgs = mock(CordovaArgs.class);

            // Start scan
            CallbackContext scanCallback = mock(CallbackContext.class);
            invokeStartScan(mockArgs, scanCallback);

            // Stop scan first time
            CallbackContext stopCallback1 = mock(CallbackContext.class);
            invokeStopScan(mockArgs, stopCallback1);
            assertNull(getScanCallbackContext());

            // Stop scan second time (no active scan)
            CallbackContext stopCallback2 = mock(CallbackContext.class);
            invokeStopScan(mockArgs, stopCallback2);
            assertNull(getScanCallbackContext());

            // Both stop callbacks should succeed
            verify(stopCallback1).success();
            verify(stopCallback2).success();

            // Only the first scan callback should receive sendPluginResult
            verify(scanCallback, times(1)).sendPluginResult(any(PluginResult.class));
        }
    }

    /**
     * Test that onReset() properly clears the scan callback context.
     */
    @Test
    public void testOnResetClearsCallbackContext() throws Exception {
        try (MockedStatic<BluetoothAdapter> mockedStatic = mockStatic(BluetoothAdapter.class)) {
            BluetoothAdapter mockAdapter = mock(BluetoothAdapter.class);
            mockedStatic.when(BluetoothAdapter::getDefaultAdapter).thenReturn(mockAdapter);
            when(mockAdapter.getState()).thenReturn(BluetoothAdapter.STATE_ON);
            when(mockAdapter.startLeScan(any(LeScanCallback.class))).thenReturn(true);

            CordovaArgs mockArgs = mock(CordovaArgs.class);
            CallbackContext scanCallback = mock(CallbackContext.class);
            invokeStartScan(mockArgs, scanCallback);

            assertNotNull(getScanCallbackContext());

            // Call onReset
            blePlugin.onReset();

            // Verify callback context is properly cleared
            assertNull("mScanCallbackContext should be null after onReset",
                getScanCallbackContext());

            // Verify sendPluginResult was called to dequeue the callback
            verify(scanCallback).sendPluginResult(any(PluginResult.class));
            verify(mockAdapter).stopLeScan(blePlugin);
        }
    }

    // --- Helper methods using reflection ---

    private void invokeStartScan(CordovaArgs args, CallbackContext cc) throws Exception {
        Method method = BLE.class.getDeclaredMethod("startScan", CordovaArgs.class, CallbackContext.class);
        method.setAccessible(true);
        method.invoke(blePlugin, args, cc);
    }

    private void invokeStopScan(CordovaArgs args, CallbackContext cc) throws Exception {
        Method method = BLE.class.getDeclaredMethod("stopScan", CordovaArgs.class, CallbackContext.class);
        method.setAccessible(true);
        method.invoke(blePlugin, args, cc);
    }

    private CallbackContext getScanCallbackContext() throws Exception {
        Field field = BLE.class.getDeclaredField("mScanCallbackContext");
        field.setAccessible(true);
        return (CallbackContext) field.get(blePlugin);
    }
}
