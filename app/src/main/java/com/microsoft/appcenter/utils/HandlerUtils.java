package com.microsoft.appcenter.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes10.dex */
public class HandlerUtils {
    static final Handler ColorUtils = new Handler(Looper.getMainLooper());

    public static void ColorUtils(Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = ColorUtils;
        if (threadCurrentThread == handler.getLooper().getThread()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}
