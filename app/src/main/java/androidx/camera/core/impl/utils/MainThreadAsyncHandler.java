package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.core.os.HandlerCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class MainThreadAsyncHandler {
    private static volatile Handler ColorUtils;

    public static Handler ColorUtils() {
        if (ColorUtils != null) {
            return ColorUtils;
        }
        synchronized (MainThreadAsyncHandler.class) {
            if (ColorUtils == null) {
                ColorUtils = HandlerCompat.IsEnabledMessageCompanion(Looper.getMainLooper());
            }
        }
        return ColorUtils;
    }

    private MainThreadAsyncHandler() {
    }
}
