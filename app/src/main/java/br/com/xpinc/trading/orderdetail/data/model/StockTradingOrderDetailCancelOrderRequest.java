package br.com.xpinc.trading.orderdetail.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJL\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b!\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\rR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b#\u0010\r"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailCancelOrderRequest;", "", "", "orderId", "origClOrderId", "", FirebaseAnalytics.Param.QUANTITY, "side", "symbol", "uniqueId", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailCancelOrderRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getOrderId", "getOrigClOrderId", "I", "getQuantity", "getSide", "getSymbol", "getUniqueId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDetailCancelOrderRequest {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String orderId;
    private final String origClOrderId;
    private final int quantity;
    private final int side;
    private final String symbol;
    private final String uniqueId;

    public StockTradingOrderDetailCancelOrderRequest(@Json(name = "orderId") String str, @Json(name = "origClOrderId") String str2, @Json(name = FirebaseAnalytics.Param.QUANTITY) int i, @Json(name = "side") int i2, @Json(name = "symbol") String str3, @Json(name = "uniqueId") String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.orderId = str;
        this.origClOrderId = str2;
        this.quantity = i;
        this.side = i2;
        this.symbol = str3;
        this.uniqueId = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.origClOrderId;
        int i2 = this.quantity;
        int i3 = this.side;
        String str3 = this.symbol;
        String str4 = this.uniqueId;
        StringBuilder sb = new StringBuilder("StockTradingOrderDetailCancelOrderRequest(orderId=");
        sb.append(str);
        sb.append(", origClOrderId=");
        sb.append(str2);
        sb.append(", quantity=");
        sb.append(i2);
        sb.append(", side=");
        sb.append(i3);
        sb.append(", symbol=");
        sb.append(str3);
        sb.append(", uniqueId=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.orderId.hashCode() * 31) + this.origClOrderId.hashCode()) * 31) + this.quantity) * 31) + this.side) * 31) + this.symbol.hashCode()) * 31) + this.uniqueId.hashCode();
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
        return str;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getSide() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.side;
        int i6 = i2 + 19;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.quantity;
        int i6 = i3 + 97;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getOrigClOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.origClOrderId;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
        return str;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderDetailCancelOrderRequest)) {
            int i2 = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StockTradingOrderDetailCancelOrderRequest stockTradingOrderDetailCancelOrderRequest = (StockTradingOrderDetailCancelOrderRequest) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingOrderDetailCancelOrderRequest.orderId)) {
            int i4 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.origClOrderId, stockTradingOrderDetailCancelOrderRequest.origClOrderId) || this.quantity != stockTradingOrderDetailCancelOrderRequest.quantity) {
            return false;
        }
        if (this.side != stockTradingOrderDetailCancelOrderRequest.side) {
            int i6 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.symbol, stockTradingOrderDetailCancelOrderRequest.symbol)) {
            int i7 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.uniqueId, stockTradingOrderDetailCancelOrderRequest.uniqueId)) {
            return true;
        }
        int i9 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final StockTradingOrderDetailCancelOrderRequest copy(@Json(name = "orderId") String orderId, @Json(name = "origClOrderId") String origClOrderId, @Json(name = FirebaseAnalytics.Param.QUANTITY) int quantity, @Json(name = "side") int side, @Json(name = "symbol") String symbol, @Json(name = "uniqueId") String uniqueId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(origClOrderId, "");
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(uniqueId, "");
        StockTradingOrderDetailCancelOrderRequest stockTradingOrderDetailCancelOrderRequest = new StockTradingOrderDetailCancelOrderRequest(orderId, origClOrderId, quantity, side, symbol, uniqueId);
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderDetailCancelOrderRequest;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i3 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.side;
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.quantity;
        int i6 = i2 + 91;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.origClOrderId;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ StockTradingOrderDetailCancelOrderRequest copy$default(StockTradingOrderDetailCancelOrderRequest stockTradingOrderDetailCancelOrderRequest, String str, String str2, int i, int i2, String str3, String str4, int i3, Object obj) {
        int i4 = 2 % 2;
        if ((i3 & 1) != 0) {
            int i5 = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = stockTradingOrderDetailCancelOrderRequest.orderId;
        }
        String str5 = str;
        if ((i3 & 2) != 0) {
            str2 = stockTradingOrderDetailCancelOrderRequest.origClOrderId;
        }
        String str6 = str2;
        if ((i3 & 4) != 0) {
            int i7 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = stockTradingOrderDetailCancelOrderRequest.quantity;
        }
        int i9 = i;
        if ((i3 & 8) != 0) {
            i2 = stockTradingOrderDetailCancelOrderRequest.side;
        }
        int i10 = i2;
        if ((i3 & 16) != 0) {
            str3 = stockTradingOrderDetailCancelOrderRequest.symbol;
        }
        String str7 = str3;
        if ((i3 & 32) != 0) {
            str4 = stockTradingOrderDetailCancelOrderRequest.uniqueId;
        }
        return stockTradingOrderDetailCancelOrderRequest.copy(str5, str6, i9, i10, str7, str4);
    }
}
