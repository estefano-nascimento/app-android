package androidx.media3.common.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes6.dex */
public interface HandlerWrapper {

    public interface Message {
        void ColorUtils();
    }

    void ColorUtils(int i);

    boolean ColorUtils(Runnable runnable);

    Message ColorUtilsCompanion(int i);

    boolean ColorUtilsCompanion();

    boolean FlutterError();

    boolean FlutterError(Message message);

    Message IsEnabledMessage(int i, int i2, int i3);

    Message IsEnabledMessage(int i, Object obj);

    void IsEnabledMessage();

    boolean IsEnabledMessage(long j);

    Looper IsEnabledMessageCompanion();

    boolean IsEnabledMessageCompanion(int i);
}
