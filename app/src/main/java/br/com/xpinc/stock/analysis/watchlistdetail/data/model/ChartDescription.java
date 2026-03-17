package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/ChartDescription;", "", "", "close", "dateAndTime", "high", "low", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "amountVolume", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/ChartDescription;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getClose", "getDateAndTime", "getHigh", "getLow", "getOpen", "getAmountVolume"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChartDescription {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String amountVolume;
    private final String close;
    private final String dateAndTime;
    private final String high;
    private final String low;
    private final String open;

    public ChartDescription(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.close = str;
        this.dateAndTime = str2;
        this.high = str3;
        this.low = str4;
        this.open = str5;
        this.amountVolume = str6;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.close;
        String str2 = this.dateAndTime;
        String str3 = this.high;
        String str4 = this.low;
        String str5 = this.open;
        String str6 = this.amountVolume;
        StringBuilder sb = new StringBuilder("ChartDescription(close=");
        sb.append(str);
        sb.append(", dateAndTime=");
        sb.append(str2);
        sb.append(", high=");
        sb.append(str3);
        sb.append(", low=");
        sb.append(str4);
        sb.append(", open=");
        sb.append(str5);
        sb.append(", amountVolume=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.close.hashCode() * 31) + this.dateAndTime.hashCode()) * 31) + this.high.hashCode()) * 31) + this.low.hashCode()) * 31) + this.open.hashCode()) * 31) + this.amountVolume.hashCode();
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getOpen() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.open;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLow() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.low;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getHigh() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.high;
            int i4 = 93 / 0;
        } else {
            str = this.high;
        }
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getDateAndTime() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.dateAndTime;
            int i4 = 78 / 0;
        } else {
            str = this.dateAndTime;
        }
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getClose() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.close;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAmountVolume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.amountVolume;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChartDescription)) {
            return false;
        }
        ChartDescription chartDescription = (ChartDescription) other;
        if (!Intrinsics.areEqual(this.close, chartDescription.close)) {
            int i2 = IsEnabledMessage + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.dateAndTime, chartDescription.dateAndTime)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.high, chartDescription.high)) {
            int i4 = ColorUtils + 91;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.low, chartDescription.low)) {
            return false;
        }
        if (Intrinsics.areEqual(this.open, chartDescription.open)) {
            return Intrinsics.areEqual(this.amountVolume, chartDescription.amountVolume);
        }
        int i5 = IsEnabledMessage + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final ChartDescription copy(String close, String dateAndTime, String high, String low, String open, String amountVolume) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(close, "");
        Intrinsics.checkNotNullParameter(dateAndTime, "");
        Intrinsics.checkNotNullParameter(high, "");
        Intrinsics.checkNotNullParameter(low, "");
        Intrinsics.checkNotNullParameter(open, "");
        Intrinsics.checkNotNullParameter(amountVolume, "");
        ChartDescription chartDescription = new ChartDescription(close, dateAndTime, high, low, open, amountVolume);
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return chartDescription;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.amountVolume;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.open;
        int i5 = i3 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.low;
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.high;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dateAndTime;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.close;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ChartDescription copy$default(ChartDescription chartDescription, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = chartDescription.close;
        }
        String str7 = str;
        if ((i & 2) != 0) {
            str2 = chartDescription.dateAndTime;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            int i3 = ColorUtils + 77;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 != 0) {
                String str9 = chartDescription.high;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = chartDescription.high;
            int i5 = i4 + 15;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        String str10 = str3;
        if ((i & 8) != 0) {
            str4 = chartDescription.low;
        }
        String str11 = str4;
        if ((i & 16) != 0) {
            int i7 = ColorUtils + 123;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str5 = chartDescription.open;
            if (i8 != 0) {
                int i9 = 20 / 0;
            }
        }
        String str12 = str5;
        if ((i & 32) != 0) {
            str6 = chartDescription.amountVolume;
        }
        return chartDescription.copy(str7, str8, str10, str11, str12, str6);
    }
}
