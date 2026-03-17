package com.adobe.marketing.mobile.lifecycle;

import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes9.dex */
enum XDMLifecycleCloseTypeEnum {
    CLOSE("close"),
    UNKNOWN(Global.UNKNOWN);

    private final String value;

    XDMLifecycleCloseTypeEnum(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
