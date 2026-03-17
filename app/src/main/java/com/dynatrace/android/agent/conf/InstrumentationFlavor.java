package com.dynatrace.android.agent.conf;

/* JADX INFO: loaded from: classes.dex */
public enum InstrumentationFlavor {
    PLAIN("pl"),
    XAMARIN("xm"),
    CORDOVA("cd"),
    FLUTTER("fl"),
    REACT_NATIVE("rn"),
    JETPACK_COMPOSE("jc"),
    MAUI("ma");

    private final String protocolValue;

    public final String getProtocolValue() {
        return this.protocolValue;
    }

    InstrumentationFlavor(String str) {
        this.protocolValue = str;
    }
}
