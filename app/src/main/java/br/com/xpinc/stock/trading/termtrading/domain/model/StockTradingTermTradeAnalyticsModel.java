package br.com.xpinc.stock.trading.termtrading.domain.model;

import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0011Jt\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b-\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b.\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b/\u0010\u0011R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b0\u0010\u0011R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b1\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTradeAnalyticsModel;", "", "", "orderId", "totalValue", "ticker", "dueDate", "", FirebaseAnalytics.Param.PRICE, FirebaseAnalytics.Param.QUANTITY, "lastPrice", "volume", FirebaseAnalytics.Param.TAX, "netChange", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()D", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTradeAnalyticsModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOrderId", "getTotalValue", "getTicker", "getDueDate", "D", "getPrice", "getQuantity", "getLastPrice", "getVolume", "getTax", "getNetChange"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingTermTradeAnalyticsModel {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String dueDate;
    private final double lastPrice;
    private final String netChange;
    private final String orderId;
    private final double price;
    private final double quantity;
    private final String tax;
    private final String ticker;
    private final String totalValue;
    private final String volume;

    public StockTradingTermTradeAnalyticsModel(String str, String str2, String str3, String str4, double d, double d2, double d3, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        this.orderId = str;
        this.totalValue = str2;
        this.ticker = str3;
        this.dueDate = str4;
        this.price = d;
        this.quantity = d2;
        this.lastPrice = d3;
        this.volume = str5;
        this.tax = str6;
        this.netChange = str7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingTermTradeAnalyticsModel(String str, String str2, String str3, String str4, double d, double d2, double d3, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        String str10;
        double d4;
        String str11;
        String str12 = "";
        if ((i & 1) != 0) {
            int i2 = FlutterError + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str8 = "";
        } else {
            str8 = str;
        }
        Object obj = null;
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 121;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str9 = "";
        } else {
            str9 = str2;
        }
        if ((i & 4) != 0) {
            int i6 = FlutterError + 109;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str10 = "";
        } else {
            str10 = str3;
        }
        String str13 = (i & 8) != 0 ? "" : str4;
        int i8 = i & 16;
        double d5 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d6 = i8 != 0 ? 0.0d : d;
        if ((i & 32) != 0) {
            int i9 = 2 % 2;
            d4 = 0.0d;
        } else {
            d4 = d2;
        }
        d5 = (i & 64) == 0 ? d3 : d5;
        if ((i & 128) != 0) {
            int i10 = 2 % 2;
            str11 = "";
        } else {
            str11 = str5;
        }
        String str14 = (i & 256) != 0 ? "" : str6;
        if ((i & 512) != 0) {
            int i11 = IsEnabledMessage + 57;
            FlutterError = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            int i12 = 2 % 2;
        } else {
            str12 = str7;
        }
        this(str8, str9, str10, str13, d6, d4, d5, str11, str14, str12);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.totalValue;
        String str3 = this.ticker;
        String str4 = this.dueDate;
        double d = this.price;
        double d2 = this.quantity;
        double d3 = this.lastPrice;
        String str5 = this.volume;
        String str6 = this.tax;
        String str7 = this.netChange;
        StringBuilder sb = new StringBuilder("StockTradingTermTradeAnalyticsModel(orderId=");
        sb.append(str);
        sb.append(", totalValue=");
        sb.append(str2);
        sb.append(", ticker=");
        sb.append(str3);
        sb.append(", dueDate=");
        sb.append(str4);
        sb.append(", price=");
        sb.append(d);
        sb.append(", quantity=");
        sb.append(d2);
        sb.append(", lastPrice=");
        sb.append(d3);
        sb.append(", volume=");
        sb.append(str5);
        sb.append(", tax=");
        sb.append(str6);
        sb.append(", netChange=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((this.orderId.hashCode() * 31) + this.totalValue.hashCode()) * 31) + this.ticker.hashCode()) * 31) + this.dueDate.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.price)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.quantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.lastPrice)) * 31) + this.volume.hashCode()) * 31) + this.tax.hashCode()) * 31) + this.netChange.hashCode();
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getVolume() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.volume;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getTotalValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.totalValue;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTicker() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ticker;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return str;
    }

    public final String getTax() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.tax;
        int i4 = i2 + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.quantity;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.price;
        }
        int i3 = 60 / 0;
        return this.price;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.orderId;
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return str;
    }

    public final String getNetChange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.netChange;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getLastPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.lastPrice;
        int i4 = i3 + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String getDueDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.dueDate;
        int i5 = i3 + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingTermTradeAnalyticsModel)) {
            return false;
        }
        StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel = (StockTradingTermTradeAnalyticsModel) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingTermTradeAnalyticsModel.orderId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.totalValue, stockTradingTermTradeAnalyticsModel.totalValue)) {
            int i4 = IsEnabledMessage + 15;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.ticker, stockTradingTermTradeAnalyticsModel.ticker) || !Intrinsics.areEqual(this.dueDate, stockTradingTermTradeAnalyticsModel.dueDate)) {
            return false;
        }
        if (Double.compare(this.price, stockTradingTermTradeAnalyticsModel.price) == 0) {
            if (Double.compare(this.quantity, stockTradingTermTradeAnalyticsModel.quantity) != 0) {
                return false;
            }
            if (Double.compare(this.lastPrice, stockTradingTermTradeAnalyticsModel.lastPrice) == 0) {
                return Intrinsics.areEqual(this.volume, stockTradingTermTradeAnalyticsModel.volume) && !(Intrinsics.areEqual(this.tax, stockTradingTermTradeAnalyticsModel.tax) ^ true) && Intrinsics.areEqual(this.netChange, stockTradingTermTradeAnalyticsModel.netChange);
            }
            int i5 = FlutterError + 15;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = IsEnabledMessage;
        int i8 = i7 + 63;
        FlutterError = i8 % 128;
        boolean z = i8 % 2 == 0;
        int i9 = i7 + 37;
        FlutterError = i9 % 128;
        if (i9 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingTermTradeAnalyticsModel copy(String orderId, String totalValue, String ticker, String dueDate, double price, double quantity, double lastPrice, String volume, String tax, String netChange) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(totalValue, "");
        Intrinsics.checkNotNullParameter(ticker, "");
        Intrinsics.checkNotNullParameter(dueDate, "");
        Intrinsics.checkNotNullParameter(volume, "");
        Intrinsics.checkNotNullParameter(tax, "");
        Intrinsics.checkNotNullParameter(netChange, "");
        StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel = new StockTradingTermTradeAnalyticsModel(orderId, totalValue, ticker, dueDate, price, quantity, lastPrice, volume, tax, netChange);
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeAnalyticsModel;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.tax;
        int i5 = i3 + 59;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.volume;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.lastPrice;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.quantity;
        }
        throw null;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.price;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.dueDate;
        int i5 = i3 + 27;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ticker;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.totalValue;
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.netChange;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.orderId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingTermTradeAnalyticsModel copy$default(StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel, String str, String str2, String str3, String str4, double d, double d2, double d3, String str5, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        double d4;
        String str10;
        String str11;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 115;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str8 = stockTradingTermTradeAnalyticsModel.orderId;
                int i4 = 79 / 0;
            } else {
                str8 = stockTradingTermTradeAnalyticsModel.orderId;
            }
        } else {
            str8 = str;
        }
        String str12 = (i & 2) != 0 ? stockTradingTermTradeAnalyticsModel.totalValue : str2;
        if ((i & 4) != 0) {
            int i5 = FlutterError + 21;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str9 = stockTradingTermTradeAnalyticsModel.ticker;
        } else {
            str9 = str3;
        }
        String str13 = (i & 8) != 0 ? stockTradingTermTradeAnalyticsModel.dueDate : str4;
        double d5 = (i & 16) != 0 ? stockTradingTermTradeAnalyticsModel.price : d;
        double d6 = (i & 32) != 0 ? stockTradingTermTradeAnalyticsModel.quantity : d2;
        if ((i & 64) != 0) {
            int i7 = FlutterError + 105;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            d4 = stockTradingTermTradeAnalyticsModel.lastPrice;
        } else {
            d4 = d3;
        }
        if ((i & 128) != 0) {
            int i9 = IsEnabledMessage + 109;
            int i10 = i9 % 128;
            FlutterError = i10;
            int i11 = i9 % 2;
            str10 = stockTradingTermTradeAnalyticsModel.volume;
            int i12 = i10 + 103;
            IsEnabledMessage = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 5 % 4;
            }
        } else {
            str10 = str5;
        }
        String str14 = (i & 256) != 0 ? stockTradingTermTradeAnalyticsModel.tax : str6;
        if ((i & 512) != 0) {
            str11 = stockTradingTermTradeAnalyticsModel.netChange;
            int i14 = FlutterError + 115;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
        } else {
            str11 = str7;
        }
        return stockTradingTermTradeAnalyticsModel.copy(str8, str12, str9, str13, d5, d6, d4, str10, str14, str11);
    }

    public StockTradingTermTradeAnalyticsModel() {
        this(null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }
}
