package com.appsflyer.internal;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public enum AFh1kSDK {
    SUCCESS,
    FAILURE,
    NA,
    INTERNAL_ERROR;

    @Override // java.lang.Enum
    public final String toString() {
        return super.toString().toLowerCase(Locale.getDefault());
    }
}
