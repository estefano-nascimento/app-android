package br.com.xpinc.financecomponenents.patterns.model;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/model/TimeoutConfig;", "", "", "duration", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "", "message", "<init>", "(JLjava/util/concurrent/TimeUnit;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/util/concurrent/TimeUnit;", "component3", "()Ljava/lang/String;", "copy", "(JLjava/util/concurrent/TimeUnit;Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/patterns/model/TimeoutConfig;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getDuration", "Ljava/util/concurrent/TimeUnit;", "getTimeUnit", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TimeoutConfig {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final long duration;
    private final String message;
    private final TimeUnit timeUnit;

    public TimeoutConfig(long j, TimeUnit timeUnit, String str) {
        Intrinsics.checkNotNullParameter(timeUnit, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.duration = j;
        this.timeUnit = timeUnit;
        this.message = str;
    }

    public /* synthetic */ TimeoutConfig(long j, TimeUnit timeUnit, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            timeUnit = TimeUnit.SECONDS;
            int i2 = FlutterError + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        if ((i & 4) != 0) {
            String lowerCase = timeUnit.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            StringBuilder sb = new StringBuilder("Request timed out! No signal received in ");
            sb.append(j);
            sb.append(" ");
            sb.append(lowerCase);
            sb.append(".");
            str = sb.toString();
            int i5 = FlutterError + 73;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        }
        this(j, timeUnit, str);
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.duration;
        TimeUnit timeUnit = this.timeUnit;
        String str = this.message;
        StringBuilder sb = new StringBuilder("TimeoutConfig(duration=");
        sb.append(j);
        sb.append(", timeUnit=");
        sb.append(timeUnit);
        sb.append(", message=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int iM = i2 % 2 != 0 ? (((UByte$$ExternalSyntheticBackport0.m(this.duration) % 39) - this.timeUnit.hashCode()) * 122) / this.message.hashCode() : (((UByte$$ExternalSyntheticBackport0.m(this.duration) * 31) + this.timeUnit.hashCode()) * 31) + this.message.hashCode();
        int i3 = ColorUtilsCompanion + 125;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 61 / 0;
        }
        return iM;
    }

    public final TimeUnit getTimeUnit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        TimeUnit timeUnit = this.timeUnit;
        int i4 = i3 + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return timeUnit;
        }
        obj.hashCode();
        throw null;
    }

    public final String getMessage() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.message;
            int i4 = 26 / 0;
        } else {
            str = this.message;
        }
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public final long getDuration() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.duration;
        }
        int i3 = 25 / 0;
        return this.duration;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 71;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!(other instanceof TimeoutConfig)) {
            return false;
        }
        TimeoutConfig timeoutConfig = (TimeoutConfig) other;
        if (this.duration != timeoutConfig.duration) {
            int i7 = i2 + 101;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        Object obj = null;
        if (this.timeUnit != timeoutConfig.timeUnit) {
            int i9 = i2 + 125;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (Intrinsics.areEqual(this.message, timeoutConfig.message)) {
            return true;
        }
        int i10 = ColorUtilsCompanion + 55;
        FlutterError = i10 % 128;
        if (i10 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final TimeoutConfig copy(long duration, TimeUnit timeUnit, String message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(timeUnit, "");
        Intrinsics.checkNotNullParameter(message, "");
        TimeoutConfig timeoutConfig = new TimeoutConfig(duration, timeUnit, message);
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return timeoutConfig;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        throw null;
    }

    public final TimeUnit component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        TimeUnit timeUnit = this.timeUnit;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return timeUnit;
        }
        throw null;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        long j = this.duration;
        int i4 = i3 + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public static /* synthetic */ TimeoutConfig copy$default(TimeoutConfig timeoutConfig, long j, TimeUnit timeUnit, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            j = timeoutConfig.duration;
        }
        if ((i & 2) != 0) {
            timeUnit = timeoutConfig.timeUnit;
            int i6 = i3 + 63;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 / 2;
            }
        }
        if ((i & 4) != 0) {
            str = timeoutConfig.message;
        }
        return timeoutConfig.copy(j, timeUnit, str);
    }
}
