package com.dynatrace.android.agent.metrics;

/* JADX INFO: loaded from: classes9.dex */
public interface StaticBasicMetrics {
    String getAppVersion();

    String getAppVersionShort();

    String getBundle();

    boolean getDeviceIsRooted();

    String getDeviceManufacturer();

    String getDeviceModelIdentifier();

    String getOsName();

    String getOsVersion();
}
