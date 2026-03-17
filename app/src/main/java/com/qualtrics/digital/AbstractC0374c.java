package com.qualtrics.digital;

/* JADX INFO: renamed from: com.qualtrics.digital.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC0374c {
    public static int FlutterError;
    public static int IsEnabledMessageCompanion;

    static void a(Throwable th) {
        D.a().a(th);
    }

    public static int IsEnabledMessage() {
        int i = FlutterError;
        int i2 = i % 6702807;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        IsEnabledMessageCompanion = iMaxMemory;
        return iMaxMemory;
    }
}
