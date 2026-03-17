package br.com.xpinc.trading.orderdetail.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\u0005\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0011Jl\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\t\u001a\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\f\u001a\u00020\u00052\b\b\u0003\u0010\r\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u0014J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b)\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b+\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b.\u0010\u0014R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b/\u0010\u0011"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailEditOrderRequest;", "", "", "orderId", "origClOrderId", "", FirebaseAnalytics.Param.QUANTITY, "timeInForce", "expireDate", "uniqueId", "", FirebaseAnalytics.Param.PRICE, "side", "symbol", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;DILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "component6", "component7", "()D", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;DILjava/lang/String;)Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailEditOrderRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getOrderId", "getOrigClOrderId", "I", "getQuantity", "getTimeInForce", "getExpireDate", "getUniqueId", "D", "getPrice", "getSide", "getSymbol"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDetailEditOrderRequest {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String expireDate;
    private final String orderId;
    private final String origClOrderId;
    private final double price;
    private final int quantity;
    private final int side;
    private final String symbol;
    private final int timeInForce;
    private final String uniqueId;

    public StockTradingOrderDetailEditOrderRequest(@Json(name = "orderId") String str, @Json(name = "origClOrderId") String str2, @Json(name = FirebaseAnalytics.Param.QUANTITY) int i, @Json(name = "timeInForce") int i2, @Json(name = "expireDate") String str3, @Json(name = "uniqueId") String str4, @Json(name = FirebaseAnalytics.Param.PRICE) double d, @Json(name = "side") int i3, @Json(name = "symbol") String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.orderId = str;
        this.origClOrderId = str2;
        this.quantity = i;
        this.timeInForce = i2;
        this.expireDate = str3;
        this.uniqueId = str4;
        this.price = d;
        this.side = i3;
        this.symbol = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.origClOrderId;
        int i2 = this.quantity;
        int i3 = this.timeInForce;
        String str3 = this.expireDate;
        String str4 = this.uniqueId;
        double d = this.price;
        int i4 = this.side;
        String str5 = this.symbol;
        StringBuilder sb = new StringBuilder("StockTradingOrderDetailEditOrderRequest(orderId=");
        sb.append(str);
        sb.append(", origClOrderId=");
        sb.append(str2);
        sb.append(", quantity=");
        sb.append(i2);
        sb.append(", timeInForce=");
        sb.append(i3);
        sb.append(", expireDate=");
        sb.append(str3);
        sb.append(", uniqueId=");
        sb.append(str4);
        sb.append(", price=");
        sb.append(d);
        sb.append(", side=");
        sb.append(i4);
        sb.append(", symbol=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i5 = ColorUtils + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.orderId.hashCode();
        int iHashCode3 = this.origClOrderId.hashCode();
        int i2 = this.quantity;
        int i3 = this.timeInForce;
        String str = this.expireDate;
        if (str == null) {
            int i4 = ColorUtilsCompanion + 61;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode4 = (((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + i2) * 31) + i3) * 31) + iHashCode) * 31) + this.uniqueId.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.price)) * 31) + this.side) * 31) + this.symbol.hashCode();
        int i6 = ColorUtils + 63;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return iHashCode4;
        }
        throw null;
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return str;
    }

    public final int getTimeInForce() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.timeInForce;
        int i6 = i3 + 99;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getSide() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.side;
        int i6 = i3 + 79;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.quantity;
        int i6 = i3 + 59;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.price;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getOrigClOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.origClOrderId;
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        return str;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getExpireDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.expireDate;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 39;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(other instanceof StockTradingOrderDetailEditOrderRequest)) {
            int i6 = i3 + 15;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        StockTradingOrderDetailEditOrderRequest stockTradingOrderDetailEditOrderRequest = (StockTradingOrderDetailEditOrderRequest) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingOrderDetailEditOrderRequest.orderId) || !Intrinsics.areEqual(this.origClOrderId, stockTradingOrderDetailEditOrderRequest.origClOrderId) || this.quantity != stockTradingOrderDetailEditOrderRequest.quantity || this.timeInForce != stockTradingOrderDetailEditOrderRequest.timeInForce || !Intrinsics.areEqual(this.expireDate, stockTradingOrderDetailEditOrderRequest.expireDate) || !Intrinsics.areEqual(this.uniqueId, stockTradingOrderDetailEditOrderRequest.uniqueId) || Double.compare(this.price, stockTradingOrderDetailEditOrderRequest.price) != 0) {
            return false;
        }
        if (this.side != stockTradingOrderDetailEditOrderRequest.side) {
            int i7 = ColorUtilsCompanion + 99;
            ColorUtils = i7 % 128;
            return i7 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.symbol, stockTradingOrderDetailEditOrderRequest.symbol)) {
            return true;
        }
        int i8 = ColorUtilsCompanion + 5;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final StockTradingOrderDetailEditOrderRequest copy(@Json(name = "orderId") String orderId, @Json(name = "origClOrderId") String origClOrderId, @Json(name = FirebaseAnalytics.Param.QUANTITY) int quantity, @Json(name = "timeInForce") int timeInForce, @Json(name = "expireDate") String expireDate, @Json(name = "uniqueId") String uniqueId, @Json(name = FirebaseAnalytics.Param.PRICE) double price, @Json(name = "side") int side, @Json(name = "symbol") String symbol) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(origClOrderId, "");
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(symbol, "");
        StockTradingOrderDetailEditOrderRequest stockTradingOrderDetailEditOrderRequest = new StockTradingOrderDetailEditOrderRequest(orderId, origClOrderId, quantity, timeInForce, expireDate, uniqueId, price, side, symbol);
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingOrderDetailEditOrderRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.side;
        int i6 = i3 + 61;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.price;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.expireDate;
        int i4 = i2 + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int component4() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 53;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0) {
            i = this.timeInForce;
            int i5 = 88 / 0;
        } else {
            i = this.timeInForce;
        }
        int i6 = i4 + 27;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.quantity;
        int i6 = i3 + 47;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.origClOrderId;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.orderId;
        int i5 = i3 + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTradingOrderDetailEditOrderRequest copy$default(StockTradingOrderDetailEditOrderRequest stockTradingOrderDetailEditOrderRequest, String str, String str2, int i, int i2, String str3, String str4, double d, int i3, String str5, int i4, Object obj) {
        String str6;
        int i5;
        String str7;
        int i6;
        int i7 = 2 % 2;
        Object obj2 = null;
        if ((i4 & 1) != 0) {
            int i8 = ColorUtils + 51;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                String str8 = stockTradingOrderDetailEditOrderRequest.orderId;
                obj2.hashCode();
                throw null;
            }
            str6 = stockTradingOrderDetailEditOrderRequest.orderId;
        } else {
            str6 = str;
        }
        String str9 = (i4 & 2) != 0 ? stockTradingOrderDetailEditOrderRequest.origClOrderId : str2;
        int i9 = (i4 & 4) != 0 ? stockTradingOrderDetailEditOrderRequest.quantity : i;
        if ((i4 & 8) != 0) {
            int i10 = ColorUtilsCompanion + 11;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            i5 = stockTradingOrderDetailEditOrderRequest.timeInForce;
        } else {
            i5 = i2;
        }
        String str10 = (i4 & 16) != 0 ? stockTradingOrderDetailEditOrderRequest.expireDate : str3;
        if ((i4 & 32) != 0) {
            int i12 = ColorUtilsCompanion + 85;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            str7 = stockTradingOrderDetailEditOrderRequest.uniqueId;
        } else {
            str7 = str4;
        }
        double d2 = (i4 & 64) != 0 ? stockTradingOrderDetailEditOrderRequest.price : d;
        if ((i4 & 128) != 0) {
            int i14 = ColorUtils + 123;
            ColorUtilsCompanion = i14 % 128;
            if (i14 % 2 == 0) {
                int i15 = stockTradingOrderDetailEditOrderRequest.side;
                throw null;
            }
            i6 = stockTradingOrderDetailEditOrderRequest.side;
        } else {
            i6 = i3;
        }
        return stockTradingOrderDetailEditOrderRequest.copy(str6, str9, i9, i5, str10, str7, d2, i6, (i4 & 256) != 0 ? stockTradingOrderDetailEditOrderRequest.symbol : str5);
    }
}
