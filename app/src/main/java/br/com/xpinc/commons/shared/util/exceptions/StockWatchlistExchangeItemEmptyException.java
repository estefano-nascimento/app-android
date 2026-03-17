package br.com.xpinc.commons.shared.util.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/commons/shared/util/exceptions/StockWatchlistExchangeItemEmptyException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "getMessage", "ColorUtilsCompanion", "ColorUtils", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockWatchlistExchangeItemEmptyException extends Exception {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Throwable ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockWatchlistExchangeItemEmptyException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 73;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 11;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            th = null;
        }
        this(str, th);
    }

    public StockWatchlistExchangeItemEmptyException(String str, Throwable th) {
        super(str, th);
        this.ColorUtilsCompanion = str;
        this.ColorUtils = th;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        Throwable th = this.ColorUtils;
        StringBuilder sb = new StringBuilder("StockWatchlistExchangeItemEmptyException(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int iHashCode2 = 0;
        if (i2 % 2 != 0 ? (str = this.ColorUtilsCompanion) != null : (str = this.ColorUtilsCompanion) != null) {
            iHashCode = str.hashCode();
        } else {
            int i4 = i3 + 93;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        }
        Throwable th = this.ColorUtils;
        if (th != null) {
            int i6 = FlutterError + 17;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = th.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Throwable th = this.ColorUtils;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return th;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this != p0) {
            if (!(p0 instanceof StockWatchlistExchangeItemEmptyException)) {
                return false;
            }
            StockWatchlistExchangeItemEmptyException stockWatchlistExchangeItemEmptyException = (StockWatchlistExchangeItemEmptyException) p0;
            return Intrinsics.areEqual(this.ColorUtilsCompanion, stockWatchlistExchangeItemEmptyException.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, stockWatchlistExchangeItemEmptyException.ColorUtils);
        }
        int i4 = i2 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public StockWatchlistExchangeItemEmptyException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
