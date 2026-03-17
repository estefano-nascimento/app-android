package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019Jh\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b+\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b,\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b-\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b0\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistory;", "", "", "dateAndTime", "", Constants.TIMESTAMP, "", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "high", "low", "close", "tradeVolume", "financialVolume", "<init>", "(Ljava/lang/String;Ljava/lang/Long;DDDDLjava/lang/Double;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "()D", "component4", "component5", "component6", "component7", "()Ljava/lang/Double;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Long;DDDDLjava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistory;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDateAndTime", "Ljava/lang/Long;", "getTimestamp", "D", "getOpen", "getHigh", "getLow", "getClose", "Ljava/lang/Double;", "getTradeVolume", "getFinancialVolume"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CandleHistory {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final double close;
    private final String dateAndTime;
    private final Double financialVolume;
    private final double high;
    private final double low;
    private final double open;
    private final Long timestamp;
    private final Double tradeVolume;

    public CandleHistory(String str, Long l, double d, double d2, double d3, double d4, Double d5, Double d6) {
        this.dateAndTime = str;
        this.timestamp = l;
        this.open = d;
        this.high = d2;
        this.low = d3;
        this.close = d4;
        this.tradeVolume = d5;
        this.financialVolume = d6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CandleHistory(String str, Long l, double d, double d2, double d3, double d4, Double d5, Double d6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d7;
        Double d8;
        if ((i & 64) != 0) {
            int i2 = FlutterError + 69;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            d7 = null;
        } else {
            d7 = d5;
        }
        if ((i & 128) != 0) {
            int i4 = IsEnabledMessageCompanion + 87;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 62 / 0;
            }
            int i6 = 2 % 2;
            d8 = null;
        } else {
            d8 = d6;
        }
        this(str, l, d, d2, d3, d4, d7, d8);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.dateAndTime;
        Long l = this.timestamp;
        double d = this.open;
        double d2 = this.high;
        double d3 = this.low;
        double d4 = this.close;
        Double d5 = this.tradeVolume;
        Double d6 = this.financialVolume;
        StringBuilder sb = new StringBuilder("CandleHistory(dateAndTime=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(l);
        sb.append(", open=");
        sb.append(d);
        sb.append(", high=");
        sb.append(d2);
        sb.append(", low=");
        sb.append(d3);
        sb.append(", close=");
        sb.append(d4);
        sb.append(", tradeVolume=");
        sb.append(d5);
        sb.append(", financialVolume=");
        sb.append(d6);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        int iHashCode3 = 0;
        int iHashCode4 = (i2 % 2 != 0 ? (str = this.dateAndTime) != null : (str = this.dateAndTime) != null) ? str.hashCode() : 0;
        Long l = this.timestamp;
        if (l == null) {
            int i3 = IsEnabledMessageCompanion + 41;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = l.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.open);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.high);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.low);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.close);
        Double d = this.tradeVolume;
        if (d == null) {
            int i5 = FlutterError + 71;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d.hashCode();
        }
        Double d2 = this.financialVolume;
        if (d2 != null) {
            int i7 = IsEnabledMessageCompanion + 9;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = d2.hashCode();
        }
        return (((((((((((((iHashCode4 * 31) + iHashCode) * 31) + iM) * 31) + iM2) * 31) + iM3) * 31) + iM4) * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final Double getTradeVolume() {
        Double d;
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            d = this.tradeVolume;
            int i4 = 75 / 0;
        } else {
            d = this.tradeVolume;
        }
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Long getTimestamp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.timestamp;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final double getOpen() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.open;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getLow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.low;
        int i4 = i3 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getHigh() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.high;
        }
        throw null;
    }

    public final Double getFinancialVolume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.financialVolume;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String getDateAndTime() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dateAndTime;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getClose() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.close;
        int i4 = i2 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CandleHistory)) {
            int i4 = IsEnabledMessageCompanion + 9;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        CandleHistory candleHistory = (CandleHistory) other;
        if (!Intrinsics.areEqual(this.dateAndTime, candleHistory.dateAndTime)) {
            int i6 = IsEnabledMessageCompanion + 121;
            FlutterError = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.timestamp, candleHistory.timestamp)) {
            return false;
        }
        if (Double.compare(this.open, candleHistory.open) == 0) {
            return Double.compare(this.high, candleHistory.high) == 0 && Double.compare(this.low, candleHistory.low) == 0 && Double.compare(this.close, candleHistory.close) == 0 && Intrinsics.areEqual((Object) this.tradeVolume, (Object) candleHistory.tradeVolume) && Intrinsics.areEqual((Object) this.financialVolume, (Object) candleHistory.financialVolume);
        }
        int i7 = IsEnabledMessageCompanion + 27;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final CandleHistory copy(String dateAndTime, Long timestamp, double open, double high, double low, double close, Double tradeVolume, Double financialVolume) {
        int i = 2 % 2;
        CandleHistory candleHistory = new CandleHistory(dateAndTime, timestamp, open, high, low, close, tradeVolume, financialVolume);
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return candleHistory;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.financialVolume;
        int i4 = i3 + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.tradeVolume;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.close;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 73 / 0;
        }
        return d;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.low;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.high;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.open;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Long component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Long l = this.timestamp;
        int i4 = i3 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return l;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.dateAndTime;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CandleHistory copy$default(CandleHistory candleHistory, String str, Long l, double d, double d2, double d3, double d4, Double d5, Double d6, int i, Object obj) {
        String str2;
        Long l2;
        double d7;
        Double d8;
        Double d9;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 125;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str2 = candleHistory.dateAndTime;
        } else {
            str2 = str;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 101;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                l2 = candleHistory.timestamp;
                int i6 = 80 / 0;
            } else {
                l2 = candleHistory.timestamp;
            }
        } else {
            l2 = l;
        }
        double d10 = (i & 4) != 0 ? candleHistory.open : d;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessageCompanion + 103;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            d7 = candleHistory.high;
        } else {
            d7 = d2;
        }
        double d11 = (i & 16) != 0 ? candleHistory.low : d3;
        double d12 = (i & 32) != 0 ? candleHistory.close : d4;
        if ((i & 64) != 0) {
            int i9 = IsEnabledMessageCompanion + 91;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            d8 = candleHistory.tradeVolume;
        } else {
            d8 = d5;
        }
        if ((i & 128) != 0) {
            int i11 = FlutterError + 45;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                Double d13 = candleHistory.financialVolume;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d9 = candleHistory.financialVolume;
        } else {
            d9 = d6;
        }
        return candleHistory.copy(str2, l2, d10, d7, d11, d12, d8, d9);
    }
}
