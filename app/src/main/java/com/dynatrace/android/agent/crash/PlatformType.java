package com.dynatrace.android.agent.crash;

import com.appsamurai.storyly.util.ui.blur.c;

/* JADX INFO: loaded from: classes.dex */
public enum PlatformType {
    JAVA("a"),
    JAVA_SCRIPT("j"),
    XAMARIN("x"),
    DART("d"),
    CUSTOM(c.c);

    private final String protocolValue;

    public final String getProtocolValue() {
        return this.protocolValue;
    }

    PlatformType(String str) {
        this.protocolValue = str;
    }
}
