package com.dynatrace.android.agent.metrics;

import android.location.Location;

/* JADX INFO: loaded from: classes9.dex */
public interface DynamicBasicMetrics {
    int getDeviceBatteryLevel();

    int getDeviceOrientation();

    int getDeviceScreenHeight();

    int getDeviceScreenWidth();

    Location getGeoLocation();

    @Deprecated
    String getNetworkCarrierName();

    @Deprecated
    String getNetworkConnectionSubtype();

    @Deprecated
    String getNetworkConnectionType();
}
