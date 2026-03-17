package com.bumptech.glide.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class Executors {
    private static final Executor ColorUtilsCompanion = new Executor() { // from class: com.bumptech.glide.util.Executors.1
        private final Handler FlutterError = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.FlutterError.post(runnable);
        }
    };
    private static final Executor ColorUtils = new Executor() { // from class: com.bumptech.glide.util.Executors.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    };

    private Executors() {
    }

    public static Executor FlutterError() {
        return ColorUtilsCompanion;
    }

    public static Executor IsEnabledMessageCompanion() {
        return ColorUtils;
    }
}
