package com.baseflow.geolocator;

import android.app.Activity;
import android.content.Context;
import com.baseflow.geolocator.location.GeolocationManager;
import com.baseflow.geolocator.location.LocationAccuracyManager;
import com.baseflow.geolocator.location.LocationClient;
import com.baseflow.geolocator.permission.PermissionManager;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class MethodCallHandlerImpl implements MethodChannel.MethodCallHandler {
    MethodChannel ColorUtils;
    Context ColorUtilsCompanion;
    final Map<String, LocationClient> FlutterError = new HashMap();
    final GeolocationManager IsEnabledMessage;
    Activity IsEnabledMessageCompanion;
    private final PermissionManager ToggleMessageCompanion;
    private final LocationAccuracyManager WakelockPlusApi;

    MethodCallHandlerImpl(PermissionManager permissionManager, GeolocationManager geolocationManager, LocationAccuracyManager locationAccuracyManager) {
        this.ToggleMessageCompanion = permissionManager;
        this.IsEnabledMessage = geolocationManager;
        this.WakelockPlusApi = locationAccuracyManager;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r13, final io.flutter.plugin.common.MethodChannel.Result r14) {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baseflow.geolocator.MethodCallHandlerImpl.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }
}
