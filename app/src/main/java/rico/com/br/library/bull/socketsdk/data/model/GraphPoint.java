package rico.com.br.library.bull.socketsdk.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJt\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b.\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b/\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b0\u0010\u0011R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b3\u0010\u001b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/GraphPoint;", "", "", "close", "", "dateAndTime", "tradeDateTimeUnixString", "", "tradeDateTimeUnix", "high", "low", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "amountVolume", "financialVolume", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;DDDLjava/lang/Double;Ljava/lang/Double;)V", "component1", "()D", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/lang/Long;", "component5", "component6", "component7", "component8", "()Ljava/lang/Double;", "component9", "copy", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;DDDLjava/lang/Double;Ljava/lang/Double;)Lrico/com/br/library/bull/socketsdk/data/model/GraphPoint;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getClose", "Ljava/lang/String;", "getDateAndTime", "getTradeDateTimeUnixString", "Ljava/lang/Long;", "getTradeDateTimeUnix", "getHigh", "getLow", "getOpen", "Ljava/lang/Double;", "getAmountVolume", "getFinancialVolume"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphPoint {
    private final Double amountVolume;
    private final double close;
    private final String dateAndTime;
    private final Double financialVolume;
    private final double high;
    private final double low;
    private final double open;
    private final Long tradeDateTimeUnix;
    private final String tradeDateTimeUnixString;

    public GraphPoint(double d, String str, String str2, Long l, double d2, double d3, double d4, Double d5, Double d6) {
        this.close = d;
        this.dateAndTime = str;
        this.tradeDateTimeUnixString = str2;
        this.tradeDateTimeUnix = l;
        this.high = d2;
        this.low = d3;
        this.open = d4;
        this.amountVolume = d5;
        this.financialVolume = d6;
    }

    public final String toString() {
        double d = this.close;
        String str = this.dateAndTime;
        String str2 = this.tradeDateTimeUnixString;
        Long l = this.tradeDateTimeUnix;
        double d2 = this.high;
        double d3 = this.low;
        double d4 = this.open;
        Double d5 = this.amountVolume;
        Double d6 = this.financialVolume;
        StringBuilder sb = new StringBuilder("GraphPoint(close=");
        sb.append(d);
        sb.append(", dateAndTime=");
        sb.append(str);
        sb.append(", tradeDateTimeUnixString=");
        sb.append(str2);
        sb.append(", tradeDateTimeUnix=");
        sb.append(l);
        sb.append(", high=");
        sb.append(d2);
        sb.append(", low=");
        sb.append(d3);
        sb.append(", open=");
        sb.append(d4);
        sb.append(", amountVolume=");
        sb.append(d5);
        sb.append(", financialVolume=");
        sb.append(d6);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.close);
        String str = this.dateAndTime;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.tradeDateTimeUnixString;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        Long l = this.tradeDateTimeUnix;
        int iHashCode3 = l == null ? 0 : l.hashCode();
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.high);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.low);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.open);
        Double d = this.amountVolume;
        int iHashCode4 = d == null ? 0 : d.hashCode();
        Double d2 = this.financialVolume;
        return (((((((((((((((iM * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iM2) * 31) + iM3) * 31) + iM4) * 31) + iHashCode4) * 31) + (d2 != null ? d2.hashCode() : 0);
    }

    public final String getTradeDateTimeUnixString() {
        return this.tradeDateTimeUnixString;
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
        if (!(other instanceof GraphPoint)) {
            return false;
        }
        GraphPoint graphPoint = (GraphPoint) other;
        return Double.compare(this.close, graphPoint.close) == 0 && Intrinsics.areEqual(this.dateAndTime, graphPoint.dateAndTime) && Intrinsics.areEqual(this.tradeDateTimeUnixString, graphPoint.tradeDateTimeUnixString) && Intrinsics.areEqual(this.tradeDateTimeUnix, graphPoint.tradeDateTimeUnix) && Double.compare(this.high, graphPoint.high) == 0 && Double.compare(this.low, graphPoint.low) == 0 && Double.compare(this.open, graphPoint.open) == 0 && Intrinsics.areEqual((Object) this.amountVolume, (Object) graphPoint.amountVolume) && Intrinsics.areEqual((Object) this.financialVolume, (Object) graphPoint.financialVolume);
    }

    public final GraphPoint copy(double close, String dateAndTime, String tradeDateTimeUnixString, Long tradeDateTimeUnix, double high, double low, double open, Double amountVolume, Double financialVolume) {
        return new GraphPoint(close, dateAndTime, tradeDateTimeUnixString, tradeDateTimeUnix, high, low, open, amountVolume, financialVolume);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getFinancialVolume() {
        return this.financialVolume;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getAmountVolume() {
        return this.amountVolume;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getLow() {
        return this.low;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getHigh() {
        return this.high;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTradeDateTimeUnix() {
        return this.tradeDateTimeUnix;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTradeDateTimeUnixString() {
        return this.tradeDateTimeUnixString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateAndTime() {
        return this.dateAndTime;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getClose() {
        return this.close;
    }
}
