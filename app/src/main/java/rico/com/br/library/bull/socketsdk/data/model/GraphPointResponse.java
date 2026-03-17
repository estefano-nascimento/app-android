package rico.com.br.library.bull.socketsdk.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJh\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b$\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b.\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001a"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/GraphPointResponse;", "", "", "close", "high", "low", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "amountVolume", "", "dateAndTime", "financialVolume", "", "tradeDateTimeUnix", "<init>", "(DDDDLjava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)V", "component1", "()D", "component2", "component3", "component4", "component5", "()Ljava/lang/Double;", "component6", "()Ljava/lang/String;", "component7", "component8", "()Ljava/lang/Long;", "copy", "(DDDDLjava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)Lrico/com/br/library/bull/socketsdk/data/model/GraphPointResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getClose", "getHigh", "getLow", "getOpen", "Ljava/lang/Double;", "getAmountVolume", "Ljava/lang/String;", "getDateAndTime", "getFinancialVolume", "Ljava/lang/Long;", "getTradeDateTimeUnix"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphPointResponse {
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
        return sb.toString();
    }

    public final int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.close);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.high);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.low);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.open);
        Double d = this.amountVolume;
        int iHashCode = d == null ? 0 : d.hashCode();
        String str = this.dateAndTime;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        Double d2 = this.financialVolume;
        int iHashCode3 = d2 == null ? 0 : d2.hashCode();
        Long l = this.tradeDateTimeUnix;
        return (((((((((((((iM * 31) + iM2) * 31) + iM3) * 31) + iM4) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (l != null ? l.hashCode() : 0);
    }

    public final Long getTradeDateTimeUnix() {
        return this.tradeDateTimeUnix;
    }

    public final double getOpen() {
        return this.open;
    }

    public final double getLow() {
        return this.low;
    }

    public final double getHigh() {
        return this.high;
    }

    public final Double getFinancialVolume() {
        return this.financialVolume;
    }

    public final String getDateAndTime() {
        return this.dateAndTime;
    }

    public final double getClose() {
        return this.close;
    }

    public final Double getAmountVolume() {
        return this.amountVolume;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphPointResponse)) {
            return false;
        }
        GraphPointResponse graphPointResponse = (GraphPointResponse) other;
        return Double.compare(this.close, graphPointResponse.close) == 0 && Double.compare(this.high, graphPointResponse.high) == 0 && Double.compare(this.low, graphPointResponse.low) == 0 && Double.compare(this.open, graphPointResponse.open) == 0 && Intrinsics.areEqual((Object) this.amountVolume, (Object) graphPointResponse.amountVolume) && Intrinsics.areEqual(this.dateAndTime, graphPointResponse.dateAndTime) && Intrinsics.areEqual((Object) this.financialVolume, (Object) graphPointResponse.financialVolume) && Intrinsics.areEqual(this.tradeDateTimeUnix, graphPointResponse.tradeDateTimeUnix);
    }

    public final GraphPointResponse copy(@Json(name = "Close") double close, @Json(name = "High") double high, @Json(name = "Low") double low, @Json(name = "Open") double open, @Json(name = "VolAmo") Double amountVolume, @Json(name = "DateAndTime") String dateAndTime, @Json(name = "VolFin") Double financialVolume, @Json(name = "TradeDateTimeUnix") Long tradeDateTimeUnix) {
        return new GraphPointResponse(close, high, low, open, amountVolume, dateAndTime, financialVolume, tradeDateTimeUnix);
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getTradeDateTimeUnix() {
        return this.tradeDateTimeUnix;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getFinancialVolume() {
        return this.financialVolume;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDateAndTime() {
        return this.dateAndTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getAmountVolume() {
        return this.amountVolume;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLow() {
        return this.low;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getHigh() {
        return this.high;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getClose() {
        return this.close;
    }
}
