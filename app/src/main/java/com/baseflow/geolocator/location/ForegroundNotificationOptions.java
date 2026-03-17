package com.baseflow.geolocator.location;

import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ForegroundNotificationOptions {
    final String ColorUtils;
    public final boolean ColorUtilsCompanion;
    final String FlutterError;
    public final boolean IsEnabledMessage;
    final AndroidIconResource IsEnabledMessageCompanion;
    final boolean WakelockPlusApi;

    public static ForegroundNotificationOptions FlutterError(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        AndroidIconResource androidIconResourceColorUtilsCompanion = AndroidIconResource.ColorUtilsCompanion((Map) map.get("notificationIcon"));
        return new ForegroundNotificationOptions((String) map.get("notificationTitle"), (String) map.get("notificationText"), androidIconResourceColorUtilsCompanion, ((Boolean) map.get("enableWifiLock")).booleanValue(), ((Boolean) map.get("enableWakeLock")).booleanValue(), ((Boolean) map.get("setOngoing")).booleanValue());
    }

    private ForegroundNotificationOptions(String str, String str2, AndroidIconResource androidIconResource, boolean z, boolean z2, boolean z3) {
        this.FlutterError = str;
        this.ColorUtils = str2;
        this.IsEnabledMessageCompanion = androidIconResource;
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessage = z2;
        this.WakelockPlusApi = z3;
    }
}
