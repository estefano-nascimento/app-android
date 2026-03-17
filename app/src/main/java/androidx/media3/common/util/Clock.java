package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes6.dex */
public interface Clock {
    public static final Clock ColorUtilsCompanion = new SystemClock();

    long ColorUtils();

    long ColorUtilsCompanion();

    long FlutterError();

    HandlerWrapper FlutterError(Looper looper, Handler.Callback callback);

    long IsEnabledMessage();
}
