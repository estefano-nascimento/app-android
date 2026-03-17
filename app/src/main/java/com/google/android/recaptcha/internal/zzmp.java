package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class zzmp extends zzgz implements zziq {
    public static int ColorUtils;
    public static int FlutterError;

    private zzmp() {
        super(zzmq.zzb);
    }

    /* synthetic */ zzmp(zzmm zzmmVar) {
        super(zzmq.zzb);
    }

    public static int IsEnabledMessage() {
        int i = ColorUtils;
        int i2 = i % 8173088;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        FlutterError = iFreeMemory;
        return iFreeMemory;
    }
}
