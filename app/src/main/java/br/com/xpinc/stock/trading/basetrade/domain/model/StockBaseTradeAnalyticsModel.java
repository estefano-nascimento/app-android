package br.com.xpinc.stock.trading.basetrade.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012J~\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010(\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010-R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b.\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b/\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b0\u0010\u0012R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b3\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b4\u0010\u0012R\u001a\u0010\r\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b5\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b6\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeAnalyticsModel;", "", "", "orderId", "orderType", "side", "totalValue", "ticker", "stockName", "", FirebaseAnalytics.Param.PRICE, FirebaseAnalytics.Param.QUANTITY, "variationPercentage", "lastPrice", "expiration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;DLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()D", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;DLjava/lang/String;)Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeAnalyticsModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOrderId", "getOrderType", "getSide", "setSide", "(Ljava/lang/String;)V", "getTotalValue", "getTicker", "getStockName", "D", "getPrice", "getQuantity", "getVariationPercentage", "getLastPrice", "getExpiration"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockBaseTradeAnalyticsModel {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String expiration;
    private final double lastPrice;
    private final String orderId;
    private final String orderType;
    private final double price;
    private final double quantity;
    private String side;
    private final String stockName;
    private final String ticker;
    private final String totalValue;
    private final String variationPercentage;

    public StockBaseTradeAnalyticsModel(String str, String str2, String str3, String str4, String str5, String str6, double d, double d2, String str7, double d3, String str8) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        this.orderId = str;
        this.orderType = str2;
        this.side = str3;
        this.totalValue = str4;
        this.ticker = str5;
        this.stockName = str6;
        this.price = d;
        this.quantity = d2;
        this.variationPercentage = str7;
        this.lastPrice = d3;
        this.expiration = str8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockBaseTradeAnalyticsModel(String str, String str2, String str3, String str4, String str5, String str6, double d, double d2, String str7, double d3, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        String str10;
        String str11;
        String str12;
        double d4;
        String str13 = "";
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 43;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str9 = "";
        } else {
            str9 = str;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str10 = "";
        } else {
            str10 = str2;
        }
        String str14 = (i & 4) != 0 ? "" : str3;
        if ((i & 8) != 0) {
            int i7 = 2 % 2;
            str11 = "";
        } else {
            str11 = str4;
        }
        String str15 = (i & 16) != 0 ? "" : str5;
        String str16 = (i & 32) != 0 ? "" : str6;
        double d5 = (i & 64) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d;
        double d6 = (i & 128) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2;
        if ((i & 256) != 0) {
            int i8 = 2 % 2;
            str12 = "";
        } else {
            str12 = str7;
        }
        if ((i & 512) != 0) {
            int i9 = 2 % 2;
            d4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            d4 = d3;
        }
        if ((i & 1024) != 0) {
            int i10 = IsEnabledMessage + 47;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
        } else {
            str13 = str8;
        }
        this(str9, str10, str14, str11, str15, str16, d5, d6, str12, d4, str13);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.orderType;
        String str3 = this.side;
        String str4 = this.totalValue;
        String str5 = this.ticker;
        String str6 = this.stockName;
        double d = this.price;
        double d2 = this.quantity;
        String str7 = this.variationPercentage;
        double d3 = this.lastPrice;
        String str8 = this.expiration;
        StringBuilder sb = new StringBuilder("StockBaseTradeAnalyticsModel(orderId=");
        sb.append(str);
        sb.append(", orderType=");
        sb.append(str2);
        sb.append(", side=");
        sb.append(str3);
        sb.append(", totalValue=");
        sb.append(str4);
        sb.append(", ticker=");
        sb.append(str5);
        sb.append(", stockName=");
        sb.append(str6);
        sb.append(", price=");
        sb.append(d);
        sb.append(", quantity=");
        sb.append(d2);
        sb.append(", variationPercentage=");
        sb.append(str7);
        sb.append(", lastPrice=");
        sb.append(d3);
        sb.append(", expiration=");
        sb.append(str8);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setSide(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.side = str;
        int i4 = ColorUtils + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((((this.orderId.hashCode() * 31) + this.orderType.hashCode()) * 31) + this.side.hashCode()) * 31) + this.totalValue.hashCode()) * 31) + this.ticker.hashCode()) * 31) + this.stockName.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.price)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.quantity)) * 31) + this.variationPercentage.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.lastPrice)) * 31) + this.expiration.hashCode();
        int i4 = IsEnabledMessage + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return iHashCode;
    }

    public final String getVariationPercentage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.variationPercentage;
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
        return str;
    }

    public final String getTotalValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.totalValue;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final String getTicker() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ticker;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 85 / 0;
        }
        return str;
    }

    public final String getStockName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.stockName;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.side;
        int i4 = i2 + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.quantity;
        }
        throw null;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.price;
        }
        throw null;
    }

    public final String getOrderType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.orderType;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.orderId;
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return str;
    }

    public final double getLastPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lastPrice;
        }
        int i3 = 43 / 0;
        return this.lastPrice;
    }

    public final String getExpiration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.expiration;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockBaseTradeAnalyticsModel)) {
            return false;
        }
        StockBaseTradeAnalyticsModel stockBaseTradeAnalyticsModel = (StockBaseTradeAnalyticsModel) other;
        if (!Intrinsics.areEqual(this.orderId, stockBaseTradeAnalyticsModel.orderId) || !Intrinsics.areEqual(this.orderType, stockBaseTradeAnalyticsModel.orderType)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.side, stockBaseTradeAnalyticsModel.side)) {
            int i4 = IsEnabledMessage + 59;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.totalValue, stockBaseTradeAnalyticsModel.totalValue)) {
            int i5 = ColorUtils + 109;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.ticker, stockBaseTradeAnalyticsModel.ticker)) {
            return Intrinsics.areEqual(this.stockName, stockBaseTradeAnalyticsModel.stockName) && Double.compare(this.price, stockBaseTradeAnalyticsModel.price) == 0 && Double.compare(this.quantity, stockBaseTradeAnalyticsModel.quantity) == 0 && Intrinsics.areEqual(this.variationPercentage, stockBaseTradeAnalyticsModel.variationPercentage) && Double.compare(this.lastPrice, stockBaseTradeAnalyticsModel.lastPrice) == 0 && Intrinsics.areEqual(this.expiration, stockBaseTradeAnalyticsModel.expiration);
        }
        int i6 = ColorUtils + 49;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final StockBaseTradeAnalyticsModel copy(String orderId, String orderType, String side, String totalValue, String ticker, String stockName, double price, double quantity, String variationPercentage, double lastPrice, String expiration) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(orderType, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(totalValue, "");
        Intrinsics.checkNotNullParameter(ticker, "");
        Intrinsics.checkNotNullParameter(stockName, "");
        Intrinsics.checkNotNullParameter(variationPercentage, "");
        Intrinsics.checkNotNullParameter(expiration, "");
        StockBaseTradeAnalyticsModel stockBaseTradeAnalyticsModel = new StockBaseTradeAnalyticsModel(orderId, orderType, side, totalValue, ticker, stockName, price, quantity, variationPercentage, lastPrice, expiration);
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return stockBaseTradeAnalyticsModel;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.variationPercentage;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.quantity;
        int i4 = i3 + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.price;
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.stockName;
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ticker;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.totalValue;
        int i4 = i2 + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.side;
        int i4 = i3 + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.orderType;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.expiration;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return str;
    }

    public final double component10() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.lastPrice;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.orderId;
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockBaseTradeAnalyticsModel copy$default(StockBaseTradeAnalyticsModel stockBaseTradeAnalyticsModel, String str, String str2, String str3, String str4, String str5, String str6, double d, double d2, String str7, double d3, String str8, int i, Object obj) {
        String str9;
        double d4;
        double d5;
        String str10;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 3;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str9 = stockBaseTradeAnalyticsModel.orderId;
        } else {
            str9 = str;
        }
        String str11 = (i & 2) != 0 ? stockBaseTradeAnalyticsModel.orderType : str2;
        String str12 = (i & 4) != 0 ? stockBaseTradeAnalyticsModel.side : str3;
        String str13 = (i & 8) != 0 ? stockBaseTradeAnalyticsModel.totalValue : str4;
        String str14 = (i & 16) != 0 ? stockBaseTradeAnalyticsModel.ticker : str5;
        String str15 = (i & 32) != 0 ? stockBaseTradeAnalyticsModel.stockName : str6;
        double d6 = (i & 64) != 0 ? stockBaseTradeAnalyticsModel.price : d;
        if ((i & 128) != 0) {
            d4 = stockBaseTradeAnalyticsModel.quantity;
            int i5 = IsEnabledMessage + 109;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            d4 = d2;
        }
        String str16 = (i & 256) != 0 ? stockBaseTradeAnalyticsModel.variationPercentage : str7;
        double d7 = (i & 512) != 0 ? stockBaseTradeAnalyticsModel.lastPrice : d3;
        if ((i & 1024) != 0) {
            int i7 = ColorUtils + 115;
            d5 = d7;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str10 = stockBaseTradeAnalyticsModel.expiration;
        } else {
            d5 = d7;
            str10 = str8;
        }
        return stockBaseTradeAnalyticsModel.copy(str9, str11, str12, str13, str14, str15, d6, d4, str16, d5, str10);
    }

    public StockBaseTradeAnalyticsModel() {
        this(null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 2047, null);
    }
}
