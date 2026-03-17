package br.com.xpinc.stock.exchange.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;", "", "", "symbol", "", FirebaseAnalytics.Param.PRICE, "", "status", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;)Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getSymbol", "Ljava/lang/Double;", "getPrice", "Ljava/lang/Integer;", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockPositionAveragePrice {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Double price;
    private final Integer status;
    private final String symbol;

    public StockPositionAveragePrice(String str, Double d, Integer num) {
        this.symbol = str;
        this.price = d;
        this.status = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockPositionAveragePrice(String str, Double d, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 65;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 32 / 0;
            }
            d = null;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 89;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            num = null;
        }
        this(str, d, num);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.symbol;
        Double d = this.price;
        Integer num = this.status;
        StringBuilder sb = new StringBuilder("StockPositionAveragePrice(symbol=");
        sb.append(str);
        sb.append(", price=");
        sb.append(d);
        sb.append(", status=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.symbol;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        Double d = this.price;
        if (d == null) {
            int i2 = ColorUtils + 47;
            IsEnabledMessage = i2 % 128;
            iHashCode = (i2 % 2 != 0 ? 0 : 1) ^ 1;
        } else {
            iHashCode = d.hashCode();
        }
        Integer num = this.status;
        if (num != null) {
            int i3 = IsEnabledMessage + 9;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                num.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode2 = num.hashCode();
        }
        return (((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final String getSymbol() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.symbol;
            int i4 = 32 / 0;
        } else {
            str = this.symbol;
        }
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Integer getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        throw null;
    }

    public final Double getPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.price;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockPositionAveragePrice)) {
            return false;
        }
        StockPositionAveragePrice stockPositionAveragePrice = (StockPositionAveragePrice) other;
        if (!Intrinsics.areEqual(this.symbol, stockPositionAveragePrice.symbol)) {
            int i4 = ColorUtils + 75;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual((Object) this.price, (Object) stockPositionAveragePrice.price)) {
            int i5 = IsEnabledMessage + 99;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.status, stockPositionAveragePrice.status)) {
            return true;
        }
        int i7 = IsEnabledMessage + 105;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final StockPositionAveragePrice copy(String symbol, Double price, Integer status) {
        int i = 2 % 2;
        StockPositionAveragePrice stockPositionAveragePrice = new StockPositionAveragePrice(symbol, price, status);
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPositionAveragePrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.status;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.price;
        int i5 = i3 + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockPositionAveragePrice copy$default(StockPositionAveragePrice stockPositionAveragePrice, String str, Double d, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 45;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = stockPositionAveragePrice.symbol;
            int i6 = i4 + 65;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            d = stockPositionAveragePrice.price;
        }
        if ((i & 4) != 0) {
            int i8 = i4 + 101;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            num = stockPositionAveragePrice.status;
            int i10 = i4 + 121;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        }
        return stockPositionAveragePrice.copy(str, d, num);
    }

    public StockPositionAveragePrice() {
        this(null, null, null, 7, null);
    }
}
