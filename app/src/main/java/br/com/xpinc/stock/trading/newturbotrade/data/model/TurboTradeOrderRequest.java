package br.com.xpinc.stock.trading.newturbotrade.data.model;

import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.settings.domain.model.ValidityEnum;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011Bg\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0006\u001a\u00020\u0013\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0010\u0010\"\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ~\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b)\u0010\u0018J\u0010\u0010*\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b*\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b/\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b2\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b3\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b4\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b5\u0010\u0016R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b6\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b7\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00100\u001a\u0004\b8\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeOrderRequest;", "", "", FirebaseAnalytics.Param.QUANTITY, "", "timeInForce", "side", "", "symbol", "lastTradePrice", "percentageStocks", "percentageOptions", "percentageForwards", "variationPointsIndice", "variationPointsDolar", "platformId", "<init>", "(DIILjava/lang/String;DDDDDDLjava/lang/String;)V", "Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "(DLbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;Lbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "component1", "()D", "component2", "()I", "component3", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(DIILjava/lang/String;DDDDDDLjava/lang/String;)Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeOrderRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "D", "getQuantity", "I", "getTimeInForce", "getSide", "Ljava/lang/String;", "getSymbol", "getLastTradePrice", "getPercentageStocks", "getPercentageOptions", "getPercentageForwards", "getVariationPointsIndice", "getVariationPointsDolar", "getPlatformId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TurboTradeOrderRequest {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final double lastTradePrice;
    private final double percentageForwards;
    private final double percentageOptions;
    private final double percentageStocks;
    private final String platformId;
    private final double quantity;
    private final int side;
    private final String symbol;
    private final int timeInForce;
    private final double variationPointsDolar;
    private final double variationPointsIndice;

    public TurboTradeOrderRequest(double d, int i, int i2, String str, double d2, double d3, double d4, double d5, double d6, double d7, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.quantity = d;
        this.timeInForce = i;
        this.side = i2;
        this.symbol = str;
        this.lastTradePrice = d2;
        this.percentageStocks = d3;
        this.percentageOptions = d4;
        this.percentageForwards = d5;
        this.variationPointsIndice = d6;
        this.variationPointsDolar = d7;
        this.platformId = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TurboTradeOrderRequest(double d, int i, int i2, String str, double d2, double d3, double d4, double d5, double d6, double d7, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        if ((i3 & 1024) != 0) {
            int i4 = IsEnabledMessageCompanion + 43;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = 2 % 2;
            str3 = "ANDROID";
        } else {
            str3 = str2;
        }
        this(d, i, i2, str, d2, d3, d4, d5, d6, d7, str3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TurboTradeOrderRequest(double d, ValidityEnum validityEnum, Side side, String str, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7) {
        int i;
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        double dDoubleValue4;
        double dDoubleValue5;
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(str, "");
        int i2 = validityEnum == ValidityEnum.immediateOrCancel ? 4 : 5;
        if (side == Side.BUY) {
            int i3 = 2 % 2;
            i = 1;
        } else {
            i = 2;
        }
        Object obj = null;
        if (d2 != null) {
            int i4 = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                d2.doubleValue();
                throw null;
            }
            dDoubleValue = d2.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        if (d3 != null) {
            dDoubleValue2 = d3.doubleValue();
            int i5 = 2 % 2;
        } else {
            dDoubleValue2 = 0.0d;
        }
        if (d4 != null) {
            dDoubleValue3 = d4.doubleValue();
            int i6 = 2 % 2;
        } else {
            dDoubleValue3 = 0.0d;
        }
        if (d5 != null) {
            int i7 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                d5.doubleValue();
                obj.hashCode();
                throw null;
            }
            dDoubleValue4 = d5.doubleValue();
        } else {
            int i8 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            dDoubleValue4 = 0.0d;
        }
        if (d6 != null) {
            int i11 = 2 % 2;
            dDoubleValue5 = d6.doubleValue();
        } else {
            dDoubleValue5 = 0.0d;
        }
        this(d, i2, i, str, dDoubleValue, dDoubleValue2, dDoubleValue3, dDoubleValue4, dDoubleValue5, d7 != null ? d7.doubleValue() : 0.0d, null, 1024, null);
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.quantity;
        int i2 = this.timeInForce;
        int i3 = this.side;
        String str = this.symbol;
        double d2 = this.lastTradePrice;
        double d3 = this.percentageStocks;
        double d4 = this.percentageOptions;
        double d5 = this.percentageForwards;
        double d6 = this.variationPointsIndice;
        double d7 = this.variationPointsDolar;
        String str2 = this.platformId;
        StringBuilder sb = new StringBuilder("TurboTradeOrderRequest(quantity=");
        sb.append(d);
        sb.append(", timeInForce=");
        sb.append(i2);
        sb.append(", side=");
        sb.append(i3);
        sb.append(", symbol=");
        sb.append(str);
        sb.append(", lastTradePrice=");
        sb.append(d2);
        sb.append(", percentageStocks=");
        sb.append(d3);
        sb.append(", percentageOptions=");
        sb.append(d4);
        sb.append(", percentageForwards=");
        sb.append(d5);
        sb.append(", variationPointsIndice=");
        sb.append(d6);
        sb.append(", variationPointsDolar=");
        sb.append(d7);
        sb.append(", platformId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((((((((((((UByte$$ExternalSyntheticBackport0.m(this.quantity) * 31) + this.timeInForce) * 31) + this.side) * 31) + this.symbol.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.lastTradePrice)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.percentageStocks)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.percentageOptions)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.percentageForwards)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.variationPointsIndice)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.variationPointsDolar)) * 31) + this.platformId.hashCode();
        int i4 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final double getVariationPointsIndice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.variationPointsIndice;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getVariationPointsDolar() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.variationPointsDolar;
        if (i4 != 0) {
            int i5 = 57 / 0;
        }
        int i6 = i3 + 93;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getTimeInForce() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 91;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0) {
            i = this.timeInForce;
            int i5 = 90 / 0;
        } else {
            i = this.timeInForce;
        }
        int i6 = i4 + 1;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getSide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.side;
        int i6 = i2 + 35;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.quantity;
        int i4 = i2 + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final String getPlatformId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.platformId;
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        return str;
    }

    public final double getPercentageStocks() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.percentageStocks;
        int i4 = i2 + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
        return d;
    }

    public final double getPercentageOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.percentageOptions;
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getPercentageForwards() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.percentageForwards;
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getLastTradePrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lastTradePrice;
        }
        int i3 = 94 / 0;
        return this.lastTradePrice;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TurboTradeOrderRequest)) {
            return false;
        }
        TurboTradeOrderRequest turboTradeOrderRequest = (TurboTradeOrderRequest) other;
        if (Double.compare(this.quantity, turboTradeOrderRequest.quantity) != 0) {
            int i4 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.timeInForce != turboTradeOrderRequest.timeInForce || this.side != turboTradeOrderRequest.side || !Intrinsics.areEqual(this.symbol, turboTradeOrderRequest.symbol)) {
            return false;
        }
        if (Double.compare(this.lastTradePrice, turboTradeOrderRequest.lastTradePrice) != 0) {
            int i6 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Double.compare(this.percentageStocks, turboTradeOrderRequest.percentageStocks) != 0) {
            int i8 = IsEnabledMessageCompanion + 91;
            IsEnabledMessage = i8 % 128;
            return i8 % 2 != 0;
        }
        if (Double.compare(this.percentageOptions, turboTradeOrderRequest.percentageOptions) != 0 || Double.compare(this.percentageForwards, turboTradeOrderRequest.percentageForwards) != 0 || Double.compare(this.variationPointsIndice, turboTradeOrderRequest.variationPointsIndice) != 0) {
            return false;
        }
        if (Double.compare(this.variationPointsDolar, turboTradeOrderRequest.variationPointsDolar) == 0) {
            if (Intrinsics.areEqual(this.platformId, turboTradeOrderRequest.platformId)) {
                return true;
            }
            int i9 = IsEnabledMessage + 111;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        int i11 = IsEnabledMessageCompanion + 111;
        int i12 = i11 % 128;
        IsEnabledMessage = i12;
        boolean z = i11 % 2 != 0;
        int i13 = i12 + 43;
        IsEnabledMessageCompanion = i13 % 128;
        int i14 = i13 % 2;
        return z;
    }

    public final TurboTradeOrderRequest copy(double quantity, int timeInForce, int side, String symbol, double lastTradePrice, double percentageStocks, double percentageOptions, double percentageForwards, double variationPointsIndice, double variationPointsDolar, String platformId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(platformId, "");
        TurboTradeOrderRequest turboTradeOrderRequest = new TurboTradeOrderRequest(quantity, timeInForce, side, symbol, lastTradePrice, percentageStocks, percentageOptions, percentageForwards, variationPointsIndice, variationPointsDolar, platformId);
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return turboTradeOrderRequest;
        }
        throw null;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.variationPointsIndice;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.percentageForwards;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.percentageOptions;
        int i4 = i3 + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.percentageStocks;
        if (i4 == 0) {
            int i5 = 89 / 0;
        }
        int i6 = i3 + 3;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.lastTradePrice;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.symbol;
        int i4 = i3 + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.side;
        if (i3 == 0) {
            int i5 = 66 / 0;
        }
        return i4;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.timeInForce;
        int i6 = i3 + 81;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.platformId;
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return str;
    }

    public final double component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.variationPointsDolar;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.quantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TurboTradeOrderRequest copy$default(TurboTradeOrderRequest turboTradeOrderRequest, double d, int i, int i2, String str, double d2, double d3, double d4, double d5, double d6, double d7, String str2, int i3, Object obj) {
        double d8;
        int i4;
        String str3;
        double d9;
        double d10;
        double d11;
        String str4;
        int i5 = 2 % 2;
        Object obj2 = null;
        if ((i3 & 1) != 0) {
            int i6 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                double d12 = turboTradeOrderRequest.quantity;
                obj2.hashCode();
                throw null;
            }
            d8 = turboTradeOrderRequest.quantity;
        } else {
            d8 = d;
        }
        int i7 = (i3 & 2) != 0 ? turboTradeOrderRequest.timeInForce : i;
        if ((i3 & 4) != 0) {
            int i8 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = turboTradeOrderRequest.side;
                throw null;
            }
            i4 = turboTradeOrderRequest.side;
        } else {
            i4 = i2;
        }
        if ((i3 & 8) != 0) {
            int i10 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 != 0) {
                String str5 = turboTradeOrderRequest.symbol;
                throw null;
            }
            str3 = turboTradeOrderRequest.symbol;
        } else {
            str3 = str;
        }
        double d13 = (i3 & 16) != 0 ? turboTradeOrderRequest.lastTradePrice : d2;
        double d14 = (i3 & 32) != 0 ? turboTradeOrderRequest.percentageStocks : d3;
        double d15 = (i3 & 64) != 0 ? turboTradeOrderRequest.percentageOptions : d4;
        if ((i3 & 128) != 0) {
            double d16 = turboTradeOrderRequest.percentageForwards;
            int i11 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            d9 = d16;
        } else {
            d9 = d5;
        }
        double d17 = d9;
        double d18 = (i3 & 256) != 0 ? turboTradeOrderRequest.variationPointsIndice : d6;
        if ((i3 & 512) != 0) {
            int i13 = IsEnabledMessage + 11;
            d10 = d18;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            d11 = turboTradeOrderRequest.variationPointsDolar;
            if (i14 == 0) {
                int i15 = 98 / 0;
            }
        } else {
            d10 = d18;
            d11 = d7;
        }
        if ((i3 & 1024) != 0) {
            int i16 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i16 % 128;
            int i17 = i16 % 2;
            str4 = turboTradeOrderRequest.platformId;
        } else {
            str4 = str2;
        }
        return turboTradeOrderRequest.copy(d8, i7, i4, str3, d13, d14, d15, d17, d10, d11, str4);
    }
}
