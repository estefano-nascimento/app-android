package br.com.xpinc.stock.exchange.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJh\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b$\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b.\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/GraphPointResponse;", "", "", "close", "high", "low", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "amountVolume", "", "dateAndTime", "financialVolume", "", "tradeDateTimeUnix", "<init>", "(DDDDLjava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)V", "component1", "()D", "component2", "component3", "component4", "component5", "()Ljava/lang/Double;", "component6", "()Ljava/lang/String;", "component7", "component8", "()Ljava/lang/Long;", "copy", "(DDDDLjava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)Lbr/com/xpinc/stock/exchange/data/model/GraphPointResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getClose", "getHigh", "getLow", "getOpen", "Ljava/lang/Double;", "getAmountVolume", "Ljava/lang/String;", "getDateAndTime", "getFinancialVolume", "Ljava/lang/Long;", "getTradeDateTimeUnix"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphPointResponse {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Double amountVolume;
    private final double close;
    private final String dateAndTime;
    private final Double financialVolume;
    private final double high;
    private final double low;
    private final double open;
    private final Long tradeDateTimeUnix;

    public GraphPointResponse(@Json(name = "Close") double d, @Json(name = "High") double d2, @Json(name = "Low") double d3, @Json(name = "Open") double d4, @Json(name = "VolAmo") Double d5, @Json(name = "DateAndTime") String str, @Json(name = "VolFin") Double d6, @Json(name = "TradeDateTimeUnix") Long l) {
        this.close = d;
        this.high = d2;
        this.low = d3;
        this.open = d4;
        this.amountVolume = d5;
        this.dateAndTime = str;
        this.financialVolume = d6;
        this.tradeDateTimeUnix = l;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.close;
        double d2 = this.high;
        double d3 = this.low;
        double d4 = this.open;
        Double d5 = this.amountVolume;
        String str = this.dateAndTime;
        Double d6 = this.financialVolume;
        Long l = this.tradeDateTimeUnix;
        StringBuilder sb = new StringBuilder("GraphPointResponse(close=");
        sb.append(d);
        sb.append(", high=");
        sb.append(d2);
        sb.append(", low=");
        sb.append(d3);
        sb.append(", open=");
        sb.append(d4);
        sb.append(", amountVolume=");
        sb.append(d5);
        sb.append(", dateAndTime=");
        sb.append(str);
        sb.append(", financialVolume=");
        sb.append(d6);
        sb.append(", tradeDateTimeUnix=");
        sb.append(l);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.close);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.high);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.low);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.open);
        Double d = this.amountVolume;
        int iHashCode3 = 0;
        int iHashCode4 = d == null ? 0 : d.hashCode();
        String str = this.dateAndTime;
        if (str == null) {
            int i2 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        Double d2 = this.financialVolume;
        if (d2 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = d2.hashCode();
            int i4 = IsEnabledMessageCompanion + 81;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        Long l = this.tradeDateTimeUnix;
        if (l != null) {
            iHashCode3 = l.hashCode();
            int i6 = IsEnabledMessage + 111;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 5 / 3;
            }
        }
        return (((((((((((((iM * 31) + iM2) * 31) + iM3) * 31) + iM4) * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final Long getTradeDateTimeUnix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tradeDateTimeUnix;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getOpen() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.open;
        }
        throw null;
    }

    public final double getLow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.low;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getHigh() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.high;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 20 / 0;
        }
        return d;
    }

    public final Double getFinancialVolume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.financialVolume;
        int i4 = i3 + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getDateAndTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.dateAndTime;
        }
        throw null;
    }

    public final double getClose() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.close;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double getAmountVolume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amountVolume;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 13;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 117;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 78 / 0;
            }
            return true;
        }
        if (!(other instanceof GraphPointResponse)) {
            return false;
        }
        GraphPointResponse graphPointResponse = (GraphPointResponse) other;
        if (Double.compare(this.close, graphPointResponse.close) != 0) {
            int i7 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Double.compare(this.high, graphPointResponse.high) != 0 || Double.compare(this.low, graphPointResponse.low) != 0 || Double.compare(this.open, graphPointResponse.open) != 0 || !Intrinsics.areEqual((Object) this.amountVolume, (Object) graphPointResponse.amountVolume) || !Intrinsics.areEqual(this.dateAndTime, graphPointResponse.dateAndTime) || !Intrinsics.areEqual((Object) this.financialVolume, (Object) graphPointResponse.financialVolume)) {
            return false;
        }
        if (Intrinsics.areEqual(this.tradeDateTimeUnix, graphPointResponse.tradeDateTimeUnix)) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final GraphPointResponse copy(@Json(name = "Close") double close, @Json(name = "High") double high, @Json(name = "Low") double low, @Json(name = "Open") double open, @Json(name = "VolAmo") Double amountVolume, @Json(name = "DateAndTime") String dateAndTime, @Json(name = "VolFin") Double financialVolume, @Json(name = "TradeDateTimeUnix") Long tradeDateTimeUnix) {
        int i = 2 % 2;
        GraphPointResponse graphPointResponse = new GraphPointResponse(close, high, low, open, amountVolume, dateAndTime, financialVolume, tradeDateTimeUnix);
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return graphPointResponse;
        }
        throw null;
    }

    public final Long component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tradeDateTimeUnix;
        }
        throw null;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.financialVolume;
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return d;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.dateAndTime;
        int i4 = i2 + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.amountVolume;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.open;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.low;
        int i4 = i3 + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.high;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double component1() {
        double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.close;
            int i4 = 89 / 0;
        } else {
            d = this.close;
        }
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public static /* synthetic */ GraphPointResponse copy$default(GraphPointResponse graphPointResponse, double d, double d2, double d3, double d4, Double d5, String str, Double d6, Long l, int i, Object obj) {
        Double d7;
        Long l2;
        int i2 = 2 % 2;
        double d8 = (i & 1) != 0 ? graphPointResponse.close : d;
        double d9 = (i & 2) != 0 ? graphPointResponse.high : d2;
        double d10 = (i & 4) != 0 ? graphPointResponse.low : d3;
        double d11 = (i & 8) != 0 ? graphPointResponse.open : d4;
        Double d12 = (i & 16) != 0 ? graphPointResponse.amountVolume : d5;
        String str2 = (i & 32) != 0 ? graphPointResponse.dateAndTime : str;
        if ((i & 64) != 0) {
            int i3 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            d7 = graphPointResponse.financialVolume;
        } else {
            d7 = d6;
        }
        if ((i & 128) != 0) {
            int i5 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            l2 = graphPointResponse.tradeDateTimeUnix;
        } else {
            l2 = l;
        }
        GraphPointResponse graphPointResponseCopy = graphPointResponse.copy(d8, d9, d10, d11, d12, str2, d7, l2);
        int i7 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return graphPointResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
