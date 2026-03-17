package io.reactivex.schedulers;

import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public final class Timed<T> {
    public final long ColorUtils;
    public final T FlutterError;
    final TimeUnit IsEnabledMessage;

    public Timed(T t, long j, TimeUnit timeUnit) {
        this.FlutterError = t;
        this.ColorUtils = j;
        this.IsEnabledMessage = (TimeUnit) ObjectHelper.ColorUtils(timeUnit, "unit is null");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Timed)) {
            return false;
        }
        Timed timed = (Timed) obj;
        return ObjectHelper.ColorUtils(this.FlutterError, timed.FlutterError) && this.ColorUtils == timed.ColorUtils && ObjectHelper.ColorUtils(this.IsEnabledMessage, timed.IsEnabledMessage);
    }

    public final int hashCode() {
        T t = this.FlutterError;
        int iHashCode = t != null ? t.hashCode() : 0;
        long j = this.ColorUtils;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 31)))) * 31) + this.IsEnabledMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Timed[time=");
        sb.append(this.ColorUtils);
        sb.append(", unit=");
        sb.append(this.IsEnabledMessage);
        sb.append(", value=");
        sb.append(this.FlutterError);
        sb.append("]");
        return sb.toString();
    }
}
