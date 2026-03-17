package br.com.xpinc.stock.exchange.domain.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0018J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010\u001aJ´\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b4\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00107\u001a\u0004\b9\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010\u001dR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b<\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b=\u0010\u0018R\"\u0010\u000b\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00107\u001a\u0004\b>\u0010\u001a\"\u0004\b?\u0010@R\"\u0010\f\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00107\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u0010@R\"\u0010\r\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00107\u001a\u0004\bC\u0010\u001a\"\u0004\bD\u0010@R\"\u0010\u000e\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u00107\u001a\u0004\bE\u0010\u001a\"\u0004\bF\u0010@R\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\bG\u0010\u0018R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010H\u001a\u0004\bI\u0010&R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010J\u001a\u0004\bK\u0010(R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010H\u001a\u0004\bL\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00107\u001a\u0004\bM\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/GraphPoint;", "", "", "close", "", "dateAndTime", "tradeDateTimeUnixString", "", "tradeDateTimeUnix", "high", "low", "lowString", "highString", "openString", "closeString", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "amountVolume", "Ljava/util/Date;", "dateDay", "financialVolume", "datetimeFormat", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;Ljava/util/Date;Ljava/lang/Double;Ljava/lang/String;)V", "component1", "()D", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/lang/Long;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/lang/Double;", "component13", "()Ljava/util/Date;", "component14", "component15", "copy", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;Ljava/util/Date;Ljava/lang/Double;Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/domain/model/GraphPoint;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getClose", "Ljava/lang/String;", "getDateAndTime", "getTradeDateTimeUnixString", "Ljava/lang/Long;", "getTradeDateTimeUnix", "getHigh", "getLow", "getLowString", "setLowString", "(Ljava/lang/String;)V", "getHighString", "setHighString", "getOpenString", "setOpenString", "getCloseString", "setCloseString", "getOpen", "Ljava/lang/Double;", "getAmountVolume", "Ljava/util/Date;", "getDateDay", "getFinancialVolume", "getDatetimeFormat"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphPoint {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Double amountVolume;
    private final double close;
    private String closeString;
    private final String dateAndTime;
    private final Date dateDay;
    private final String datetimeFormat;
    private final Double financialVolume;
    private final double high;
    private String highString;
    private final double low;
    private String lowString;
    private final double open;
    private String openString;
    private final Long tradeDateTimeUnix;
    private final String tradeDateTimeUnixString;

    public GraphPoint(double d, String str, String str2, Long l, double d2, double d3, String str3, String str4, String str5, String str6, double d4, Double d5, Date date, Double d6, String str7) {
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.close = d;
        this.dateAndTime = str;
        this.tradeDateTimeUnixString = str2;
        this.tradeDateTimeUnix = l;
        this.high = d2;
        this.low = d3;
        this.lowString = str3;
        this.highString = str4;
        this.openString = str5;
        this.closeString = str6;
        this.open = d4;
        this.amountVolume = d5;
        this.dateDay = date;
        this.financialVolume = d6;
        this.datetimeFormat = str7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GraphPoint(double d, String str, String str2, Long l, double d2, double d3, String str3, String str4, String str5, String str6, double d4, Double d5, Date date, Double d6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d7;
        Date date2;
        Double d8;
        String str8;
        if ((i & 2048) != 0) {
            int i2 = IsEnabledMessage + 63;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i3 = 2 % 2;
            d7 = null;
        } else {
            d7 = d5;
        }
        if ((i & 4096) != 0) {
            int i4 = FlutterError + 1;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 78 / 0;
            }
            int i6 = 2 % 2;
            date2 = null;
        } else {
            date2 = date;
        }
        if ((i & 8192) != 0) {
            int i7 = IsEnabledMessage + 85;
            int i8 = i7 % 128;
            FlutterError = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 47;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 2 % 2;
            }
            d8 = null;
        } else {
            d8 = d6;
        }
        if ((i & 16384) != 0) {
            int i12 = FlutterError + 101;
            IsEnabledMessage = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
            str8 = null;
        } else {
            str8 = str7;
        }
        this(d, str, str2, l, d2, d3, str3, str4, str5, str6, d4, d7, date2, d8, str8);
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.close;
        String str = this.dateAndTime;
        String str2 = this.tradeDateTimeUnixString;
        Long l = this.tradeDateTimeUnix;
        double d2 = this.high;
        double d3 = this.low;
        String str3 = this.lowString;
        String str4 = this.highString;
        String str5 = this.openString;
        String str6 = this.closeString;
        double d4 = this.open;
        Double d5 = this.amountVolume;
        Date date = this.dateDay;
        Double d6 = this.financialVolume;
        String str7 = this.datetimeFormat;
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
        sb.append(", lowString=");
        sb.append(str3);
        sb.append(", highString=");
        sb.append(str4);
        sb.append(", openString=");
        sb.append(str5);
        sb.append(", closeString=");
        sb.append(str6);
        sb.append(", open=");
        sb.append(d4);
        sb.append(", amountVolume=");
        sb.append(d5);
        sb.append(", dateDay=");
        sb.append(date);
        sb.append(", financialVolume=");
        sb.append(d6);
        sb.append(", datetimeFormat=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return string;
    }

    public final void setOpenString(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.openString = str;
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
    }

    public final void setLowString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.lowString = str;
        int i4 = IsEnabledMessage + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setHighString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.highString = str;
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        int i5 = IsEnabledMessage + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
    }

    public final void setCloseString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.closeString = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i;
        int iHashCode3;
        int iHashCode4;
        int i2 = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.close);
        String str = this.dateAndTime;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.tradeDateTimeUnixString;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        Long l = this.tradeDateTimeUnix;
        int iHashCode7 = l == null ? 0 : l.hashCode();
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.high);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.low);
        int iHashCode8 = this.lowString.hashCode();
        int iHashCode9 = this.highString.hashCode();
        int iHashCode10 = this.openString.hashCode();
        int iHashCode11 = this.closeString.hashCode();
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.open);
        Double d = this.amountVolume;
        if (d == null) {
            int i3 = IsEnabledMessage + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        Date date = this.dateDay;
        if (date == null) {
            int i5 = IsEnabledMessage + 83;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = date.hashCode();
        }
        Double d2 = this.financialVolume;
        if (d2 == null) {
            int i7 = IsEnabledMessage + 75;
            i = iHashCode2;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = 0;
        } else {
            i = iHashCode2;
            iHashCode3 = d2.hashCode();
        }
        String str3 = this.datetimeFormat;
        if (str3 != null) {
            int i9 = FlutterError + 3;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                str3.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode4 = str3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        return (((((((((((((((((((((((((((iM * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iM2) * 31) + iM3) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iM4) * 31) + iHashCode) * 31) + i) * 31) + iHashCode3) * 31) + iHashCode4;
    }

    public final String getTradeDateTimeUnixString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tradeDateTimeUnixString;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long getTradeDateTimeUnix() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.tradeDateTimeUnix;
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return l;
        }
        throw null;
    }

    public final String getOpenString() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.openString;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getOpen() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.open;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getLowString() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.lowString;
            int i4 = 6 / 0;
        } else {
            str = this.lowString;
        }
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getLow() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.low;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getHighString() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.highString;
        int i4 = i2 + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return str;
    }

    public final double getHigh() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.high;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getFinancialVolume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.financialVolume;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
        return d;
    }

    public final String getDatetimeFormat() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.datetimeFormat;
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public final Date getDateDay() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.dateDay;
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return date;
    }

    public final String getDateAndTime() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.dateAndTime;
        int i4 = i3 + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return str;
    }

    public final String getCloseString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.closeString;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getClose() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.close;
        int i4 = i2 + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getAmountVolume() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amountVolume;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 69;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof GraphPoint)) {
            return false;
        }
        GraphPoint graphPoint = (GraphPoint) other;
        if (Double.compare(this.close, graphPoint.close) != 0) {
            int i4 = IsEnabledMessage + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.dateAndTime, graphPoint.dateAndTime) || !Intrinsics.areEqual(this.tradeDateTimeUnixString, graphPoint.tradeDateTimeUnixString)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tradeDateTimeUnix, graphPoint.tradeDateTimeUnix)) {
            int i6 = IsEnabledMessage + 11;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Double.compare(this.high, graphPoint.high) != 0) {
            int i8 = IsEnabledMessage + 89;
            int i9 = i8 % 128;
            FlutterError = i9;
            int i10 = i8 % 2;
            int i11 = i9 + 69;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (Double.compare(this.low, graphPoint.low) != 0 || (!Intrinsics.areEqual(this.lowString, graphPoint.lowString)) || !Intrinsics.areEqual(this.highString, graphPoint.highString) || (!Intrinsics.areEqual(this.openString, graphPoint.openString))) {
            return false;
        }
        if (Intrinsics.areEqual(this.closeString, graphPoint.closeString)) {
            return Double.compare(this.open, graphPoint.open) == 0 && !(Intrinsics.areEqual((Object) this.amountVolume, (Object) graphPoint.amountVolume) ^ true) && Intrinsics.areEqual(this.dateDay, graphPoint.dateDay) && Intrinsics.areEqual((Object) this.financialVolume, (Object) graphPoint.financialVolume) && Intrinsics.areEqual(this.datetimeFormat, graphPoint.datetimeFormat);
        }
        int i13 = FlutterError + 51;
        IsEnabledMessage = i13 % 128;
        return i13 % 2 == 0;
    }

    public final GraphPoint copy(double close, String dateAndTime, String tradeDateTimeUnixString, Long tradeDateTimeUnix, double high, double low, String lowString, String highString, String openString, String closeString, double open, Double amountVolume, Date dateDay, Double financialVolume, String datetimeFormat) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lowString, "");
        Intrinsics.checkNotNullParameter(highString, "");
        Intrinsics.checkNotNullParameter(openString, "");
        Intrinsics.checkNotNullParameter(closeString, "");
        GraphPoint graphPoint = new GraphPoint(close, dateAndTime, tradeDateTimeUnixString, tradeDateTimeUnix, high, low, lowString, highString, openString, closeString, open, amountVolume, dateDay, financialVolume, datetimeFormat);
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return graphPoint;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.openString;
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.highString;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.lowString;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.low;
        int i4 = i2 + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.high;
        int i4 = i2 + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Long component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Long l = this.tradeDateTimeUnix;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return l;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.tradeDateTimeUnixString;
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.dateAndTime;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.datetimeFormat;
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component14() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.financialVolume;
        }
        throw null;
    }

    public final Date component13() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Date date = this.dateDay;
        int i4 = i3 + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return date;
        }
        throw null;
    }

    public final Double component12() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.amountVolume;
        int i4 = i3 + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component11() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.open;
        int i4 = i2 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.closeString;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.close;
        }
        throw null;
    }

    public static /* synthetic */ GraphPoint copy$default(GraphPoint graphPoint, double d, String str, String str2, Long l, double d2, double d3, String str3, String str4, String str5, String str6, double d4, Double d5, Date date, Double d6, String str7, int i, Object obj) {
        String str8;
        String str9;
        double d7;
        double d8;
        String str10;
        String str11;
        Double d9;
        Double d10;
        Date date2;
        Date date3;
        Double d11;
        String str12;
        int i2 = 2 % 2;
        double d12 = (i & 1) != 0 ? graphPoint.close : d;
        if ((i & 2) != 0) {
            str8 = graphPoint.dateAndTime;
            int i3 = IsEnabledMessage + 9;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str8 = str;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 53;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            int i7 = i5 % 2;
            str9 = graphPoint.tradeDateTimeUnixString;
            int i8 = i6 + 49;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        } else {
            str9 = str2;
        }
        Long l2 = (i & 8) != 0 ? graphPoint.tradeDateTimeUnix : l;
        if ((i & 16) != 0) {
            int i10 = FlutterError + 71;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            d7 = graphPoint.high;
        } else {
            d7 = d2;
        }
        if ((i & 32) != 0) {
            d8 = graphPoint.low;
            int i12 = IsEnabledMessage + 113;
            FlutterError = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 4 / 4;
            }
        } else {
            d8 = d3;
        }
        String str13 = (i & 64) != 0 ? graphPoint.lowString : str3;
        String str14 = (i & 128) != 0 ? graphPoint.highString : str4;
        String str15 = (i & 256) != 0 ? graphPoint.openString : str5;
        if ((i & 512) != 0) {
            int i14 = FlutterError + 29;
            str10 = str15;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            str11 = graphPoint.closeString;
            if (i15 == 0) {
                int i16 = 0 / 0;
            }
        } else {
            str10 = str15;
            str11 = str6;
        }
        double d13 = d12;
        double d14 = (i & 1024) != 0 ? graphPoint.open : d4;
        if ((i & 2048) != 0) {
            int i17 = IsEnabledMessage + 19;
            FlutterError = i17 % 128;
            if (i17 % 2 != 0) {
                Double d15 = graphPoint.amountVolume;
                throw null;
            }
            d9 = graphPoint.amountVolume;
        } else {
            d9 = d5;
        }
        if ((i & 4096) != 0) {
            int i18 = IsEnabledMessage + 45;
            d10 = d9;
            FlutterError = i18 % 128;
            if (i18 % 2 != 0) {
                Date date4 = graphPoint.dateDay;
                throw null;
            }
            date2 = graphPoint.dateDay;
        } else {
            d10 = d9;
            date2 = date;
        }
        if ((i & 8192) != 0) {
            int i19 = IsEnabledMessage + 113;
            date3 = date2;
            FlutterError = i19 % 128;
            int i20 = i19 % 2;
            d11 = graphPoint.financialVolume;
        } else {
            date3 = date2;
            d11 = d6;
        }
        if ((i & 16384) != 0) {
            int i21 = IsEnabledMessage + 9;
            FlutterError = i21 % 128;
            if (i21 % 2 != 0) {
                str12 = graphPoint.datetimeFormat;
                int i22 = 41 / 0;
            } else {
                str12 = graphPoint.datetimeFormat;
            }
        } else {
            str12 = str7;
        }
        return graphPoint.copy(d13, str8, str9, l2, d7, d8, str13, str14, str10, str11, d14, d10, date3, d11, str12);
    }
}
