package com.baseflow.geolocator.location;

import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class LocationOptions {
    final long ColorUtils;
    final long ColorUtilsCompanion;
    final LocationAccuracy FlutterError;
    final boolean IsEnabledMessageCompanion;

    private LocationOptions(LocationAccuracy locationAccuracy, long j, long j2, boolean z) {
        this.FlutterError = locationAccuracy;
        this.ColorUtils = j;
        this.ColorUtilsCompanion = j2;
        this.IsEnabledMessageCompanion = z;
    }

    public static LocationOptions ColorUtilsCompanion(Map<String, Object> map) {
        if (map == null) {
            return new LocationOptions(LocationAccuracy.best, 0L, 5000L, false);
        }
        Integer num = (Integer) map.get("accuracy");
        Integer num2 = (Integer) map.get("distanceFilter");
        Integer num3 = (Integer) map.get("timeInterval");
        Boolean bool = (Boolean) map.get("useMSLAltitude");
        LocationAccuracy locationAccuracy = LocationAccuracy.best;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                locationAccuracy = LocationAccuracy.lowest;
            } else if (iIntValue == 1) {
                locationAccuracy = LocationAccuracy.low;
            } else if (iIntValue == 2) {
                locationAccuracy = LocationAccuracy.medium;
            } else if (iIntValue == 3) {
                locationAccuracy = LocationAccuracy.high;
            } else if (iIntValue == 5) {
                locationAccuracy = LocationAccuracy.bestForNavigation;
            }
        }
        return new LocationOptions(locationAccuracy, num2 != null ? num2.intValue() : 0L, num3 != null ? num3.intValue() : 5000L, bool != null && bool.booleanValue());
    }
}
