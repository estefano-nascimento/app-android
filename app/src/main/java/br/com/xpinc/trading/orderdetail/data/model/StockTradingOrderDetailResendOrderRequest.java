package br.com.xpinc.trading.orderdetail.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J`\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00042\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\u000b\u001a\u00020\u00042\b\b\u0003\u0010\f\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0010J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b(\u0010\u0012R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b+\u0010\u0012R\u001a\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b,\u0010\u0012"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailResendOrderRequest;", "", "", FirebaseAnalytics.Param.QUANTITY, "", "module", "timeInForce", "side", "symbol", "", FirebaseAnalytics.Param.PRICE, "expireDate", "uniqueId", "<init>", "(ILjava/lang/String;IILjava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()D", "component7", "component8", "copy", "(ILjava/lang/String;IILjava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailResendOrderRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getQuantity", "Ljava/lang/String;", "getModule", "getTimeInForce", "getSide", "getSymbol", "D", "getPrice", "getExpireDate", "getUniqueId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDetailResendOrderRequest {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String expireDate;
    private final String module;
    private final double price;
    private final int quantity;
    private final int side;
    private final String symbol;
    private final int timeInForce;
    private final String uniqueId;

    public StockTradingOrderDetailResendOrderRequest(@Json(name = FirebaseAnalytics.Param.QUANTITY) int i, @Json(name = "module") String str, @Json(name = "timeInForce") int i2, @Json(name = "side") int i3, @Json(name = "symbol") String str2, @Json(name = FirebaseAnalytics.Param.PRICE) double d, @Json(name = "expireDate") String str3, @Json(name = "uniqueId") String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.quantity = i;
        this.module = str;
        this.timeInForce = i2;
        this.side = i3;
        this.symbol = str2;
        this.price = d;
        this.expireDate = str3;
        this.uniqueId = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.quantity;
        String str = this.module;
        int i3 = this.timeInForce;
        int i4 = this.side;
        String str2 = this.symbol;
        double d = this.price;
        String str3 = this.expireDate;
        String str4 = this.uniqueId;
        StringBuilder sb = new StringBuilder("StockTradingOrderDetailResendOrderRequest(quantity=");
        sb.append(i2);
        sb.append(", module=");
        sb.append(str);
        sb.append(", timeInForce=");
        sb.append(i3);
        sb.append(", side=");
        sb.append(i4);
        sb.append(", symbol=");
        sb.append(str2);
        sb.append(", price=");
        sb.append(d);
        sb.append(", expireDate=");
        sb.append(str3);
        sb.append(", uniqueId=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i5 = ColorUtils + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.quantity * 31) + this.module.hashCode()) * 31) + this.timeInForce) * 31) + this.side) * 31) + this.symbol.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.price)) * 31) + this.expireDate.hashCode()) * 31) + this.uniqueId.hashCode();
        int i4 = IsEnabledMessage + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getTimeInForce() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.timeInForce;
            int i5 = 59 / 0;
        } else {
            i = this.timeInForce;
        }
        int i6 = i3 + 95;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String getSymbol() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.symbol;
            int i4 = 10 / 0;
        } else {
            str = this.symbol;
        }
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getSide() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.side;
        int i6 = i3 + 29;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.quantity;
        if (i3 != 0) {
            int i5 = 99 / 0;
        }
        return i4;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.price;
        int i5 = i2 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getModule() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.module;
            int i4 = 69 / 0;
        } else {
            str = this.module;
        }
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
        return str;
    }

    public final String getExpireDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.expireDate;
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 87;
            ColorUtils = i3 % 128;
            boolean z = i3 % 2 == 0;
            int i4 = i2 + 115;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        if (!(other instanceof StockTradingOrderDetailResendOrderRequest)) {
            return false;
        }
        StockTradingOrderDetailResendOrderRequest stockTradingOrderDetailResendOrderRequest = (StockTradingOrderDetailResendOrderRequest) other;
        if (this.quantity != stockTradingOrderDetailResendOrderRequest.quantity) {
            return false;
        }
        if (!Intrinsics.areEqual(this.module, stockTradingOrderDetailResendOrderRequest.module)) {
            int i6 = ColorUtils + 67;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.timeInForce != stockTradingOrderDetailResendOrderRequest.timeInForce || this.side != stockTradingOrderDetailResendOrderRequest.side || !Intrinsics.areEqual(this.symbol, stockTradingOrderDetailResendOrderRequest.symbol) || Double.compare(this.price, stockTradingOrderDetailResendOrderRequest.price) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual(this.expireDate, stockTradingOrderDetailResendOrderRequest.expireDate)) {
            int i8 = IsEnabledMessage + 107;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.uniqueId, stockTradingOrderDetailResendOrderRequest.uniqueId)) {
            return true;
        }
        int i10 = ColorUtils + 21;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final StockTradingOrderDetailResendOrderRequest copy(@Json(name = FirebaseAnalytics.Param.QUANTITY) int quantity, @Json(name = "module") String module, @Json(name = "timeInForce") int timeInForce, @Json(name = "side") int side, @Json(name = "symbol") String symbol, @Json(name = FirebaseAnalytics.Param.PRICE) double price, @Json(name = "expireDate") String expireDate, @Json(name = "uniqueId") String uniqueId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(expireDate, "");
        Intrinsics.checkNotNullParameter(uniqueId, "");
        StockTradingOrderDetailResendOrderRequest stockTradingOrderDetailResendOrderRequest = new StockTradingOrderDetailResendOrderRequest(quantity, module, timeInForce, side, symbol, price, expireDate, uniqueId);
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderDetailResendOrderRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.uniqueId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.expireDate;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.price;
        }
        int i3 = 13 / 0;
        return this.price;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.symbol;
        int i4 = i2 + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.side;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.timeInForce;
        if (i3 != 0) {
            int i5 = 82 / 0;
        }
        return i4;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.module;
        int i4 = i2 + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.quantity;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 45 / 0;
        }
        return i4;
    }

    public static /* synthetic */ StockTradingOrderDetailResendOrderRequest copy$default(StockTradingOrderDetailResendOrderRequest stockTradingOrderDetailResendOrderRequest, int i, String str, int i2, int i3, String str2, double d, String str3, String str4, int i4, Object obj) {
        int i5;
        String str5;
        double d2;
        int i6 = 2 % 2;
        int i7 = ColorUtils + 117;
        int i8 = i7 % 128;
        IsEnabledMessage = i8;
        int i9 = i7 % 2;
        int i10 = (i4 & 1) != 0 ? stockTradingOrderDetailResendOrderRequest.quantity : i;
        String str6 = (i4 & 2) != 0 ? stockTradingOrderDetailResendOrderRequest.module : str;
        int i11 = (i4 & 4) != 0 ? stockTradingOrderDetailResendOrderRequest.timeInForce : i2;
        Object obj2 = null;
        if ((i4 & 8) != 0) {
            int i12 = i8 + 39;
            ColorUtils = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = stockTradingOrderDetailResendOrderRequest.side;
                obj2.hashCode();
                throw null;
            }
            i5 = stockTradingOrderDetailResendOrderRequest.side;
        } else {
            i5 = i3;
        }
        if ((i4 & 16) != 0) {
            int i14 = i8 + 95;
            ColorUtils = i14 % 128;
            if (i14 % 2 != 0) {
                str5 = stockTradingOrderDetailResendOrderRequest.symbol;
                int i15 = 8 / 0;
            } else {
                str5 = stockTradingOrderDetailResendOrderRequest.symbol;
            }
        } else {
            str5 = str2;
        }
        if ((i4 & 32) != 0) {
            int i16 = ColorUtils + 47;
            IsEnabledMessage = i16 % 128;
            if (i16 % 2 == 0) {
                double d3 = stockTradingOrderDetailResendOrderRequest.price;
                throw null;
            }
            d2 = stockTradingOrderDetailResendOrderRequest.price;
        } else {
            d2 = d;
        }
        return stockTradingOrderDetailResendOrderRequest.copy(i10, str6, i11, i5, str5, d2, (i4 & 64) != 0 ? stockTradingOrderDetailResendOrderRequest.expireDate : str3, (i4 & 128) != 0 ? stockTradingOrderDetailResendOrderRequest.uniqueId : str4);
    }
}
