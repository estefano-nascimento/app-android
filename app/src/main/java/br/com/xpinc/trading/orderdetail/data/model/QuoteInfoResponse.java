package br.com.xpinc.trading.orderdetail.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/model/QuoteInfoResponse;", "", "", "lastPrice", "netChange", "", "tradeTime", "<init>", "(DLjava/lang/Double;Ljava/lang/String;)V", "component1", "()D", "component2", "()Ljava/lang/Double;", "component3", "()Ljava/lang/String;", "copy", "(DLjava/lang/Double;Ljava/lang/String;)Lbr/com/xpinc/trading/orderdetail/data/model/QuoteInfoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getLastPrice", "Ljava/lang/Double;", "getNetChange", "Ljava/lang/String;", "getTradeTime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuoteInfoResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final double lastPrice;
    private final Double netChange;
    private final String tradeTime;

    public QuoteInfoResponse(@Json(name = "lastPrice") double d, @Json(name = "netChange") Double d2, @Json(name = "tradeTime") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.lastPrice = d;
        this.netChange = d2;
        this.tradeTime = str;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.lastPrice;
        Double d2 = this.netChange;
        String str = this.tradeTime;
        StringBuilder sb = new StringBuilder("QuoteInfoResponse(lastPrice=");
        sb.append(d);
        sb.append(", netChange=");
        sb.append(d2);
        sb.append(", tradeTime=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.lastPrice);
        Double d = this.netChange;
        if (d == null) {
            int i4 = ColorUtils + 21;
            int i5 = i4 % 128;
            FlutterError = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 35;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        return (((iM * 31) + iHashCode) * 31) + this.tradeTime.hashCode();
    }

    public final String getTradeTime() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradeTime;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getNetChange() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.netChange;
        }
        throw null;
    }

    public final double getLastPrice() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        double d = this.lastPrice;
        int i4 = i2 + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 89;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof QuoteInfoResponse)) {
            int i8 = i2 + 73;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        QuoteInfoResponse quoteInfoResponse = (QuoteInfoResponse) other;
        if (Double.compare(this.lastPrice, quoteInfoResponse.lastPrice) != 0) {
            int i10 = FlutterError + 67;
            ColorUtils = i10 % 128;
            if (i10 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual((Object) this.netChange, (Object) quoteInfoResponse.netChange)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.tradeTime, quoteInfoResponse.tradeTime))) {
            return true;
        }
        int i11 = ColorUtils + 53;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final QuoteInfoResponse copy(@Json(name = "lastPrice") double lastPrice, @Json(name = "netChange") Double netChange, @Json(name = "tradeTime") String tradeTime) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(tradeTime, "");
        QuoteInfoResponse quoteInfoResponse = new QuoteInfoResponse(lastPrice, netChange, tradeTime);
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return quoteInfoResponse;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.tradeTime;
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
        return str;
    }

    public final Double component2() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.netChange;
            int i4 = 25 / 0;
        } else {
            d = this.netChange;
        }
        int i5 = i2 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.lastPrice;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public static /* synthetic */ QuoteInfoResponse copy$default(QuoteInfoResponse quoteInfoResponse, double d, Double d2, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 21;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                d = quoteInfoResponse.lastPrice;
                int i4 = 48 / 0;
            } else {
                d = quoteInfoResponse.lastPrice;
            }
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            d2 = quoteInfoResponse.netChange;
        }
        if ((i & 4) != 0) {
            int i7 = ColorUtils + 27;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                String str2 = quoteInfoResponse.tradeTime;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = quoteInfoResponse.tradeTime;
        }
        return quoteInfoResponse.copy(d, d2, str);
    }
}
