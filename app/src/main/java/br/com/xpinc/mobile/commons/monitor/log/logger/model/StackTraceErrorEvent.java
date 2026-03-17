package br.com.xpinc.mobile.commons.monitor.log.logger.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/StackTraceErrorEvent;", "", "", "message", "", "throwable", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/String;Ljava/lang/Throwable;)Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/StackTraceErrorEvent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMessage", "Ljava/lang/Throwable;", "getThrowable"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StackTraceErrorEvent {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String message;
    private final Throwable throwable;

    public StackTraceErrorEvent(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        this.message = str;
        this.throwable = th;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.message;
        Throwable th = this.throwable;
        StringBuilder sb = new StringBuilder("StackTraceErrorEvent(message=");
        sb.append(str);
        sb.append(", throwable=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.message.hashCode();
        return i3 == 0 ? (iHashCode * 27) % this.throwable.hashCode() : (iHashCode * 31) + this.throwable.hashCode();
    }

    public final Throwable getThrowable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Throwable th = this.throwable;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return th;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StackTraceErrorEvent)) {
            int i4 = IsEnabledMessage + 83;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        StackTraceErrorEvent stackTraceErrorEvent = (StackTraceErrorEvent) other;
        if (!Intrinsics.areEqual(this.message, stackTraceErrorEvent.message)) {
            return false;
        }
        if (Intrinsics.areEqual(this.throwable, stackTraceErrorEvent.throwable)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i6 % 128;
        return !(i6 % 2 == 0);
    }

    public final StackTraceErrorEvent copy(String message, Throwable throwable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(throwable, "");
        StackTraceErrorEvent stackTraceErrorEvent = new StackTraceErrorEvent(message, throwable);
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stackTraceErrorEvent;
        }
        throw null;
    }

    public final Throwable component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Throwable th = this.throwable;
        int i5 = i2 + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return th;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.message;
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return str;
    }

    public static /* synthetic */ StackTraceErrorEvent copy$default(StackTraceErrorEvent stackTraceErrorEvent, String str, Throwable th, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 113;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = stackTraceErrorEvent.message;
        }
        if ((i & 2) != 0) {
            th = stackTraceErrorEvent.throwable;
        }
        StackTraceErrorEvent stackTraceErrorEventCopy = stackTraceErrorEvent.copy(str, th);
        int i8 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 97 / 0;
        }
        return stackTraceErrorEventCopy;
    }
}
