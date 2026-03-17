package androidx.camera.core.impl.utils;

import android.os.Looper;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class Threads {
    private Threads() {
    }

    public static boolean ColorUtils() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void FlutterError() {
        Preconditions.IsEnabledMessage(Looper.getMainLooper().getThread() == Thread.currentThread(), "Not in application's main thread");
    }
}
