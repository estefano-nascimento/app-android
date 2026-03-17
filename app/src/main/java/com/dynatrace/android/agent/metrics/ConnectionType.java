package com.dynatrace.android.agent.metrics;

/* JADX INFO: loaded from: classes.dex */
public enum ConnectionType {
    OFFLINE("o"),
    MOBILE("m"),
    WIFI("w"),
    LAN("l"),
    OTHER("");

    private String protocolValue;

    public final String getProtocolValue() {
        return this.protocolValue;
    }

    ConnectionType(String str) {
        this.protocolValue = str;
    }
}
