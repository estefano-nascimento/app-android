package androidx.webkit;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ServiceWorkerWebSettingsCompat {

    @Retention(RetentionPolicy.SOURCE)
    public @interface CacheMode {
    }

    public abstract void ColorUtils(boolean z);

    public abstract boolean ColorUtils();

    public abstract void ColorUtilsCompanion(boolean z);

    public abstract boolean ColorUtilsCompanion();

    public abstract int FlutterError();

    public abstract void FlutterError(int i);

    public abstract void IsEnabledMessage(boolean z);

    public abstract boolean IsEnabledMessageCompanion();
}
