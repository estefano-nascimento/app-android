package br.com.xpinc.stock.trading.custody.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\nJ>\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b \u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/domain/model/StockTradingCustody;", "", "", "positionValue", "averagePriceValue", "gainLossValue", "totalValue", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;DLjava/lang/Double;)V", "component1", "()Ljava/lang/Double;", "component2", "component3", "()D", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;DLjava/lang/Double;)Lbr/com/xpinc/stock/trading/custody/domain/model/StockTradingCustody;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Double;", "getPositionValue", "getAveragePriceValue", "D", "getGainLossValue", "getTotalValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingCustody {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Double averagePriceValue;
    private final double gainLossValue;
    private final Double positionValue;
    private final Double totalValue;

    public StockTradingCustody(Double d, Double d2, double d3, Double d4) {
        this.positionValue = d;
        this.averagePriceValue = d2;
        this.gainLossValue = d3;
        this.totalValue = d4;
    }

    public final String toString() {
        int i = 2 % 2;
        Double d = this.positionValue;
        Double d2 = this.averagePriceValue;
        double d3 = this.gainLossValue;
        Double d4 = this.totalValue;
        StringBuilder sb = new StringBuilder("StockTradingCustody(positionValue=");
        sb.append(d);
        sb.append(", averagePriceValue=");
        sb.append(d2);
        sb.append(", gainLossValue=");
        sb.append(d3);
        sb.append(", totalValue=");
        sb.append(d4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 4 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        Double d = this.positionValue;
        int iHashCode3 = 0;
        if (d == null) {
            int i2 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        Double d2 = this.averagePriceValue;
        if (d2 == null) {
            int i4 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d2.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.gainLossValue);
        Double d3 = this.totalValue;
        if (d3 != null) {
            int i6 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = d3.hashCode();
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iM) * 31) + iHashCode3;
    }

    public final Double getTotalValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.totalValue;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return d;
    }

    public final Double getPositionValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.positionValue;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getGainLossValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.gainLossValue;
        int i4 = i3 + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return d;
    }

    public final Double getAveragePriceValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.averagePriceValue;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 4 / 0;
        }
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 103;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof StockTradingCustody)) {
            return false;
        }
        StockTradingCustody stockTradingCustody = (StockTradingCustody) other;
        if (!Intrinsics.areEqual((Object) this.positionValue, (Object) stockTradingCustody.positionValue)) {
            int i6 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (Intrinsics.areEqual((Object) this.averagePriceValue, (Object) stockTradingCustody.averagePriceValue)) {
            return Double.compare(this.gainLossValue, stockTradingCustody.gainLossValue) == 0 && Intrinsics.areEqual((Object) this.totalValue, (Object) stockTradingCustody.totalValue);
        }
        int i7 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final StockTradingCustody copy(Double positionValue, Double averagePriceValue, double gainLossValue, Double totalValue) {
        int i = 2 % 2;
        StockTradingCustody stockTradingCustody = new StockTradingCustody(positionValue, averagePriceValue, gainLossValue, totalValue);
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingCustody;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component4() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.totalValue;
            int i4 = 89 / 0;
        } else {
            d = this.totalValue;
        }
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.gainLossValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.averagePriceValue;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component1() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            d = this.positionValue;
            int i4 = 4 / 0;
        } else {
            d = this.positionValue;
        }
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ StockTradingCustody copy$default(StockTradingCustody stockTradingCustody, Double d, Double d2, double d3, Double d4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 9;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            d = stockTradingCustody.positionValue;
        }
        Double d5 = d;
        if ((i & 2) != 0) {
            d2 = stockTradingCustody.averagePriceValue;
        }
        Double d6 = d2;
        if ((i & 4) != 0) {
            int i8 = i3 + 75;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            double d7 = stockTradingCustody.gainLossValue;
            if (i9 != 0) {
                int i10 = 77 / 0;
            }
            d3 = d7;
        }
        double d8 = d3;
        if ((i & 8) != 0) {
            d4 = stockTradingCustody.totalValue;
        }
        return stockTradingCustody.copy(d5, d6, d8, d4);
    }
}
