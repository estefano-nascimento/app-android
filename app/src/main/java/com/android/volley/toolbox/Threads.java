package com.android.volley.toolbox;

import android.os.Looper;

/* JADX INFO: loaded from: classes9.dex */
final class Threads {
    private Threads() {
    }

    static void FlutterError() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Must be invoked from the main thread.");
        }
    }
}
