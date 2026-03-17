package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes6.dex */
public class SystemClock implements Clock {
    protected SystemClock() {
    }

    @Override // androidx.media3.common.util.Clock
    public final long ColorUtils() {
        return System.currentTimeMillis();
    }

    @Override // androidx.media3.common.util.Clock
    public final long FlutterError() {
        return android.os.SystemClock.elapsedRealtime();
    }

    @Override // androidx.media3.common.util.Clock
    public final long IsEnabledMessage() {
        return android.os.SystemClock.uptimeMillis();
    }

    @Override // androidx.media3.common.util.Clock
    public final long ColorUtilsCompanion() {
        return System.nanoTime();
    }

    @Override // androidx.media3.common.util.Clock
    public final HandlerWrapper FlutterError(Looper looper, Handler.Callback callback) {
        return new SystemHandlerWrapper(new Handler(looper, callback));
    }
}
