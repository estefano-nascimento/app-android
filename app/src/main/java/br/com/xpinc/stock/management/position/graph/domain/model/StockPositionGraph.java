package br.com.xpinc.stock.management.position.graph.domain.model;

import br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015Jx\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b%\u0010\u001cJ\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b\n\u0010\u001aR\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b3\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;", "", "", "name", "", "percentage", "percentageString", "value", "valueString", "", "isPositive", "", "viewType", "Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;", "averagePriceStatusEnum", "totalQuantity", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZILbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "component4", "component5", "component6", "()Z", "component7", "()I", "component8", "()Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZILbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;Ljava/lang/Double;)Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getName", "Ljava/lang/Double;", "getPercentage", "getPercentageString", "getValue", "getValueString", "Z", "I", "getViewType", "Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;", "getAveragePriceStatusEnum", "getTotalQuantity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockPositionGraph {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AveragePriceStatusEnum averagePriceStatusEnum;
    private final boolean isPositive;
    private final String name;
    private final Double percentage;
    private final String percentageString;
    private final Double totalQuantity;
    private final Double value;
    private final String valueString;
    private final int viewType;

    public StockPositionGraph(String str, Double d, String str2, Double d2, String str3, boolean z, int i, AveragePriceStatusEnum averagePriceStatusEnum, Double d3) {
        this.name = str;
        this.percentage = d;
        this.percentageString = str2;
        this.value = d2;
        this.valueString = str3;
        this.isPositive = z;
        this.viewType = i;
        this.averagePriceStatusEnum = averagePriceStatusEnum;
        this.totalQuantity = d3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockPositionGraph(String str, Double d, String str2, Double d2, String str3, boolean z, int i, AveragePriceStatusEnum averagePriceStatusEnum, Double d3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        Double d4;
        Double d5;
        boolean z2;
        AveragePriceStatusEnum averagePriceStatusEnum2;
        Double d6 = null;
        if ((i2 & 1) != 0) {
            int i3 = ColorUtilsCompanion + 93;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            str4 = null;
        } else {
            str4 = str;
        }
        if ((i2 & 2) != 0) {
            int i6 = IsEnabledMessageCompanion + 7;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            d4 = null;
        } else {
            d4 = d;
        }
        String str5 = (i2 & 4) != 0 ? null : str2;
        if ((i2 & 8) != 0) {
            int i8 = IsEnabledMessageCompanion;
            int i9 = i8 + 17;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = i8 + 97;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 2 % 2;
            }
            d5 = null;
        } else {
            d5 = d2;
        }
        String str6 = (i2 & 16) != 0 ? null : str3;
        if ((i2 & 32) != 0) {
            int i13 = ColorUtilsCompanion + 51;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            int i15 = 2 % 2;
            z2 = false;
        } else {
            z2 = z;
        }
        int i16 = (i2 & 64) != 0 ? 1 : i;
        if ((i2 & 128) != 0) {
            int i17 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i17 % 128;
            int i18 = i17 % 2;
            averagePriceStatusEnum2 = null;
        } else {
            averagePriceStatusEnum2 = averagePriceStatusEnum;
        }
        if ((i2 & 256) != 0) {
            int i19 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
            int i21 = 2 % 2;
        } else {
            d6 = d3;
        }
        this(str4, d4, str5, d5, str6, z2, i16, averagePriceStatusEnum2, d6);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        Double d = this.percentage;
        String str2 = this.percentageString;
        Double d2 = this.value;
        String str3 = this.valueString;
        boolean z = this.isPositive;
        int i2 = this.viewType;
        AveragePriceStatusEnum averagePriceStatusEnum = this.averagePriceStatusEnum;
        Double d3 = this.totalQuantity;
        StringBuilder sb = new StringBuilder("StockPositionGraph(name=");
        sb.append(str);
        sb.append(", percentage=");
        sb.append(d);
        sb.append(", percentageString=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(d2);
        sb.append(", valueString=");
        sb.append(str3);
        sb.append(", isPositive=");
        sb.append(z);
        sb.append(", viewType=");
        sb.append(i2);
        sb.append(", averagePriceStatusEnum=");
        sb.append(averagePriceStatusEnum);
        sb.append(", totalQuantity=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean isPositive() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.isPositive;
        int i4 = i2 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        String str = this.name;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        Double d = this.percentage;
        if (d == null) {
            int i4 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d.hashCode();
            int i6 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        String str2 = this.percentageString;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        Double d2 = this.value;
        if (d2 == null) {
            int i8 = IsEnabledMessageCompanion + 91;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = d2.hashCode();
        }
        String str3 = this.valueString;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isPositive);
        int i10 = this.viewType;
        AveragePriceStatusEnum averagePriceStatusEnum = this.averagePriceStatusEnum;
        if (averagePriceStatusEnum == null) {
            int i11 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = averagePriceStatusEnum.hashCode();
        }
        Double d3 = this.totalQuantity;
        return (((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode3) * 31) + iHashCode6) * 31) + iM) * 31) + i10) * 31) + iHashCode4) * 31) + (d3 != null ? d3.hashCode() : 0);
    }

    public final int getViewType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.viewType;
        int i6 = i3 + 9;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getValueString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.valueString;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.value;
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return d;
    }

    public final Double getTotalQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.totalQuantity;
        int i5 = i2 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getPercentageString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.percentageString;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getPercentage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.percentage;
        int i4 = i3 + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final AveragePriceStatusEnum getAveragePriceStatusEnum() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AveragePriceStatusEnum averagePriceStatusEnum = this.averagePriceStatusEnum;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 18 / 0;
        }
        return averagePriceStatusEnum;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 11;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof StockPositionGraph)) {
            int i5 = i3 + 111;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        StockPositionGraph stockPositionGraph = (StockPositionGraph) other;
        if (!Intrinsics.areEqual(this.name, stockPositionGraph.name)) {
            int i6 = ColorUtilsCompanion + 67;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.percentage, (Object) stockPositionGraph.percentage)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.percentageString, stockPositionGraph.percentageString)) {
            int i8 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.value, (Object) stockPositionGraph.value) || !Intrinsics.areEqual(this.valueString, stockPositionGraph.valueString)) {
            return false;
        }
        if (this.isPositive != stockPositionGraph.isPositive) {
            int i10 = ColorUtilsCompanion + 7;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (this.viewType != stockPositionGraph.viewType || this.averagePriceStatusEnum != stockPositionGraph.averagePriceStatusEnum) {
            return false;
        }
        if (Intrinsics.areEqual((Object) this.totalQuantity, (Object) stockPositionGraph.totalQuantity)) {
            return true;
        }
        int i12 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i12 % 128;
        return i12 % 2 != 0;
    }

    public final StockPositionGraph copy(String name, Double percentage, String percentageString, Double value, String valueString, boolean isPositive, int viewType, AveragePriceStatusEnum averagePriceStatusEnum, Double totalQuantity) {
        int i = 2 % 2;
        StockPositionGraph stockPositionGraph = new StockPositionGraph(name, percentage, percentageString, value, valueString, isPositive, viewType, averagePriceStatusEnum, totalQuantity);
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionGraph;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.totalQuantity;
        }
        throw null;
    }

    public final AveragePriceStatusEnum component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.averagePriceStatusEnum;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.viewType;
        int i6 = i2 + 41;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isPositive;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.valueString;
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return str;
    }

    public final Double component4() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.value;
            int i4 = 57 / 0;
        } else {
            d = this.value;
        }
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.percentageString;
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.percentage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockPositionGraph copy$default(StockPositionGraph stockPositionGraph, String str, Double d, String str2, Double d2, String str3, boolean z, int i, AveragePriceStatusEnum averagePriceStatusEnum, Double d3, int i2, Object obj) {
        String str4;
        Double d4;
        String str5;
        Double d5;
        String str6;
        boolean z2;
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion + 105;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            str4 = stockPositionGraph.name;
            int i7 = i5 + 21;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            str4 = str;
        }
        if ((i2 & 2) != 0) {
            int i9 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            d4 = stockPositionGraph.percentage;
        } else {
            d4 = d;
        }
        if ((i2 & 4) != 0) {
            int i11 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            str5 = stockPositionGraph.percentageString;
        } else {
            str5 = str2;
        }
        if ((i2 & 8) != 0) {
            int i13 = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 == 0) {
                Double d6 = stockPositionGraph.value;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d5 = stockPositionGraph.value;
        } else {
            d5 = d2;
        }
        if ((i2 & 16) != 0) {
            int i14 = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
            str6 = stockPositionGraph.valueString;
        } else {
            str6 = str3;
        }
        if ((i2 & 32) != 0) {
            int i16 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            z2 = stockPositionGraph.isPositive;
        } else {
            z2 = z;
        }
        return stockPositionGraph.copy(str4, d4, str5, d5, str6, z2, (i2 & 64) != 0 ? stockPositionGraph.viewType : i, (i2 & 128) != 0 ? stockPositionGraph.averagePriceStatusEnum : averagePriceStatusEnum, (i2 & 256) != 0 ? stockPositionGraph.totalQuantity : d3);
    }

    public StockPositionGraph() {
        this(null, null, null, null, null, false, 0, null, null, 511, null);
    }
}
