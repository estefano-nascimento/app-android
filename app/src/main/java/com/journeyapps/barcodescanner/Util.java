package com.journeyapps.barcodescanner;

import android.os.Looper;

/* JADX INFO: loaded from: classes10.dex */
public class Util {
    public static void IsEnabledMessage() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }
}
