package br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0010\u0010\u001f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\u0019J\u0092\u0001\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b/\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b0\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b3\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b4\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b5\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b6\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b7\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b8\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b9\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b:\u0010\u0019"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummaryFinancial;", "", "", "d0PositionDate", "d1PositionDate", "d2PositionDate", "d3PositionDate", "", "d1Position", "d2Position", "d3Position", "pending", "settlementTermValue", "dayStock", "dayOption", "guarantee", "totalForecast", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDDDD)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()D", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDDDD)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummaryFinancial;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getD0PositionDate", "getD1PositionDate", "getD2PositionDate", "getD3PositionDate", "D", "getD1Position", "getD2Position", "getD3Position", "getPending", "getSettlementTermValue", "getDayStock", "getDayOption", "getGuarantee", "getTotalForecast"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WLMyPortfolioSummaryFinancial {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String d0PositionDate;
    private final double d1Position;
    private final String d1PositionDate;
    private final double d2Position;
    private final String d2PositionDate;
    private final double d3Position;
    private final String d3PositionDate;
    private final double dayOption;
    private final double dayStock;
    private final double guarantee;
    private final double pending;
    private final double settlementTermValue;
    private final double totalForecast;

    public WLMyPortfolioSummaryFinancial(String str, String str2, String str3, String str4, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.d0PositionDate = str;
        this.d1PositionDate = str2;
        this.d2PositionDate = str3;
        this.d3PositionDate = str4;
        this.d1Position = d;
        this.d2Position = d2;
        this.d3Position = d3;
        this.pending = d4;
        this.settlementTermValue = d5;
        this.dayStock = d6;
        this.dayOption = d7;
        this.guarantee = d8;
        this.totalForecast = d9;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.d0PositionDate;
        String str2 = this.d1PositionDate;
        String str3 = this.d2PositionDate;
        String str4 = this.d3PositionDate;
        double d = this.d1Position;
        double d2 = this.d2Position;
        double d3 = this.d3Position;
        double d4 = this.pending;
        double d5 = this.settlementTermValue;
        double d6 = this.dayStock;
        double d7 = this.dayOption;
        double d8 = this.guarantee;
        double d9 = this.totalForecast;
        StringBuilder sb = new StringBuilder("WLMyPortfolioSummaryFinancial(d0PositionDate=");
        sb.append(str);
        sb.append(", d1PositionDate=");
        sb.append(str2);
        sb.append(", d2PositionDate=");
        sb.append(str3);
        sb.append(", d3PositionDate=");
        sb.append(str4);
        sb.append(", d1Position=");
        sb.append(d);
        sb.append(", d2Position=");
        sb.append(d2);
        sb.append(", d3Position=");
        sb.append(d3);
        sb.append(", pending=");
        sb.append(d4);
        sb.append(", settlementTermValue=");
        sb.append(d5);
        sb.append(", dayStock=");
        sb.append(d6);
        sb.append(", dayOption=");
        sb.append(d7);
        sb.append(", guarantee=");
        sb.append(d8);
        sb.append(", totalForecast=");
        sb.append(d9);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((((((((this.d0PositionDate.hashCode() * 31) + this.d1PositionDate.hashCode()) * 31) + this.d2PositionDate.hashCode()) * 31) + this.d3PositionDate.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.d1Position)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.d2Position)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.d3Position)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.pending)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.settlementTermValue)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.dayStock)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.dayOption)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.guarantee)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.totalForecast);
        int i4 = ColorUtilsCompanion + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
        return iHashCode;
    }

    public final double getTotalForecast() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.totalForecast;
        int i5 = i3 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return d;
    }

    public final double getSettlementTermValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.settlementTermValue;
        int i5 = i2 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getPending() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.pending;
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getGuarantee() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.guarantee;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double getDayStock() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.dayStock;
        }
        throw null;
    }

    public final double getDayOption() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.dayOption;
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getD3PositionDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.d3PositionDate;
        }
        throw null;
    }

    public final double getD3Position() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.d3Position;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getD2PositionDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.d2PositionDate;
        int i5 = i3 + 9;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getD2Position() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.d2Position;
        int i5 = i2 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getD1PositionDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.d1PositionDate;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return str;
    }

    public final double getD1Position() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.d1Position;
        }
        int i3 = 59 / 0;
        return this.d1Position;
    }

    public final String getD0PositionDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.d0PositionDate;
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 51;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof WLMyPortfolioSummaryFinancial)) {
            int i3 = ColorUtilsCompanion + 45;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        WLMyPortfolioSummaryFinancial wLMyPortfolioSummaryFinancial = (WLMyPortfolioSummaryFinancial) other;
        if (!Intrinsics.areEqual(this.d0PositionDate, wLMyPortfolioSummaryFinancial.d0PositionDate)) {
            int i5 = ColorUtilsCompanion + 87;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.d1PositionDate, wLMyPortfolioSummaryFinancial.d1PositionDate)) || !Intrinsics.areEqual(this.d2PositionDate, wLMyPortfolioSummaryFinancial.d2PositionDate)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.d3PositionDate, wLMyPortfolioSummaryFinancial.d3PositionDate)) {
            int i7 = ColorUtilsCompanion + 71;
            int i8 = i7 % 128;
            FlutterError = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 37;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (Double.compare(this.d1Position, wLMyPortfolioSummaryFinancial.d1Position) != 0 || Double.compare(this.d2Position, wLMyPortfolioSummaryFinancial.d2Position) != 0 || Double.compare(this.d3Position, wLMyPortfolioSummaryFinancial.d3Position) != 0 || Double.compare(this.pending, wLMyPortfolioSummaryFinancial.pending) != 0 || Double.compare(this.settlementTermValue, wLMyPortfolioSummaryFinancial.settlementTermValue) != 0) {
            return false;
        }
        if (Double.compare(this.dayStock, wLMyPortfolioSummaryFinancial.dayStock) != 0) {
            int i11 = FlutterError + 113;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (Double.compare(this.dayOption, wLMyPortfolioSummaryFinancial.dayOption) != 0) {
            int i13 = FlutterError + 67;
            ColorUtilsCompanion = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = 72 / 0;
            }
            return false;
        }
        if (Double.compare(this.guarantee, wLMyPortfolioSummaryFinancial.guarantee) != 0) {
            return false;
        }
        if (Double.compare(this.totalForecast, wLMyPortfolioSummaryFinancial.totalForecast) == 0) {
            return true;
        }
        int i15 = FlutterError + 23;
        ColorUtilsCompanion = i15 % 128;
        return i15 % 2 == 0;
    }

    public final WLMyPortfolioSummaryFinancial copy(String d0PositionDate, String d1PositionDate, String d2PositionDate, String d3PositionDate, double d1Position, double d2Position, double d3Position, double pending, double settlementTermValue, double dayStock, double dayOption, double guarantee, double totalForecast) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(d0PositionDate, "");
        Intrinsics.checkNotNullParameter(d1PositionDate, "");
        Intrinsics.checkNotNullParameter(d2PositionDate, "");
        Intrinsics.checkNotNullParameter(d3PositionDate, "");
        WLMyPortfolioSummaryFinancial wLMyPortfolioSummaryFinancial = new WLMyPortfolioSummaryFinancial(d0PositionDate, d1PositionDate, d2PositionDate, d3PositionDate, d1Position, d2Position, d3Position, pending, settlementTermValue, dayStock, dayOption, guarantee, totalForecast);
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return wLMyPortfolioSummaryFinancial;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.settlementTermValue;
        int i5 = i2 + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.pending;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component7() {
        double d;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.d3Position;
            int i4 = 35 / 0;
        } else {
            d = this.d3Position;
        }
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.d2Position;
        int i4 = i3 + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.d1Position;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.d3PositionDate;
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.d2PositionDate;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 22 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.d1PositionDate;
        }
        throw null;
    }

    public final double component13() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.totalForecast;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 51 / 0;
        }
        return d;
    }

    public final double component12() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.guarantee;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 5 / 0;
        }
        return d;
    }

    public final double component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.dayOption;
        if (i4 == 0) {
            int i5 = 88 / 0;
        }
        int i6 = i3 + 37;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final double component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.dayStock;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.d0PositionDate;
            int i4 = 48 / 0;
        } else {
            str = this.d0PositionDate;
        }
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ WLMyPortfolioSummaryFinancial copy$default(WLMyPortfolioSummaryFinancial wLMyPortfolioSummaryFinancial, String str, String str2, String str3, String str4, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, int i, Object obj) {
        String str5;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        int i2 = 2 % 2;
        int i3 = FlutterError + 3;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str5 = wLMyPortfolioSummaryFinancial.d0PositionDate;
            int i6 = i4 + 111;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str5 = str;
        }
        String str6 = (i & 2) != 0 ? wLMyPortfolioSummaryFinancial.d1PositionDate : str2;
        String str7 = (i & 4) != 0 ? wLMyPortfolioSummaryFinancial.d2PositionDate : str3;
        String str8 = (i & 8) != 0 ? wLMyPortfolioSummaryFinancial.d3PositionDate : str4;
        Object obj2 = null;
        if ((i & 16) != 0) {
            int i8 = FlutterError + 29;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                double d15 = wLMyPortfolioSummaryFinancial.d1Position;
                obj2.hashCode();
                throw null;
            }
            d10 = wLMyPortfolioSummaryFinancial.d1Position;
        } else {
            d10 = d;
        }
        double d16 = (i & 32) != 0 ? wLMyPortfolioSummaryFinancial.d2Position : d2;
        double d17 = (i & 64) != 0 ? wLMyPortfolioSummaryFinancial.d3Position : d3;
        if ((i & 128) != 0) {
            int i9 = ColorUtilsCompanion + 43;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                double d18 = wLMyPortfolioSummaryFinancial.pending;
                obj2.hashCode();
                throw null;
            }
            d11 = wLMyPortfolioSummaryFinancial.pending;
        } else {
            d11 = d4;
        }
        String str9 = str5;
        double d19 = (i & 256) != 0 ? wLMyPortfolioSummaryFinancial.settlementTermValue : d5;
        if ((i & 512) != 0) {
            int i10 = FlutterError + 25;
            d12 = d19;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            d13 = wLMyPortfolioSummaryFinancial.dayStock;
        } else {
            d12 = d19;
            d13 = d6;
        }
        double d20 = d13;
        if ((i & 1024) != 0) {
            double d21 = wLMyPortfolioSummaryFinancial.dayOption;
            int i12 = ColorUtilsCompanion + 11;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            d14 = d21;
        } else {
            d14 = d7;
        }
        return wLMyPortfolioSummaryFinancial.copy(str9, str6, str7, str8, d10, d16, d17, d11, d12, d20, d14, (i & 2048) != 0 ? wLMyPortfolioSummaryFinancial.guarantee : d8, (i & 4096) != 0 ? wLMyPortfolioSummaryFinancial.totalForecast : d9);
    }
}
