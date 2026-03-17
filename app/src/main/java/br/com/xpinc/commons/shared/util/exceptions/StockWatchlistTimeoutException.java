package br.com.xpinc.commons.shared.util.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/commons/shared/util/exceptions/StockWatchlistTimeoutException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "getMessage", "IsEnabledMessage", "ColorUtilsCompanion", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockWatchlistTimeoutException extends Exception {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Throwable ColorUtils;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockWatchlistTimeoutException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 99;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 31;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            th = null;
        }
        this(str, th);
    }

    public StockWatchlistTimeoutException(String str, Throwable th) {
        super(str, th);
        this.IsEnabledMessage = str;
        this.ColorUtils = th;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        Throwable th = this.ColorUtils;
        StringBuilder sb = new StringBuilder("StockWatchlistTimeoutException(IsEnabledMessage=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessage;
        int iHashCode2 = 0;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = FlutterError + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Throwable th = this.ColorUtils;
        if (th != null) {
            iHashCode2 = th.hashCode();
            int i6 = IsEnabledMessageCompanion + 55;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.IsEnabledMessage;
            int i4 = 65 / 0;
        } else {
            str = this.IsEnabledMessage;
        }
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == p0) {
            return true;
        }
        if (p0 instanceof StockWatchlistTimeoutException) {
            StockWatchlistTimeoutException stockWatchlistTimeoutException = (StockWatchlistTimeoutException) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessage, stockWatchlistTimeoutException.IsEnabledMessage)) {
                return Intrinsics.areEqual(this.ColorUtils, stockWatchlistTimeoutException.ColorUtils);
            }
            int i4 = FlutterError + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = i2 + 95;
        int i7 = i6 % 128;
        FlutterError = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 17;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public StockWatchlistTimeoutException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
