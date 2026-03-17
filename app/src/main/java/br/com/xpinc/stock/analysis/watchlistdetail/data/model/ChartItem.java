package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ^\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\u001eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b&\u0010\u0019R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b'\u0010\u0017R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\"\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010*R\u001a\u0010\f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/ChartItem;", "", "", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/Candle;", "candle", "", "volume", "close", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/ChartDescription;", "chart", "", "guideListValues", "majorValue", "<init>", "(Ljava/util/List;[F[FLjava/util/List;Ljava/util/List;Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()Ljava/util/List;", "component2", "()[F", "component3", "component4", "component5", "component6", "()Ljava/lang/String;", "copy", "(Ljava/util/List;[F[FLjava/util/List;Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/ChartItem;", "toString", "Ljava/util/List;", "getCandle", "[F", "getVolume", "getClose", "getChart", "getGuideListValues", "setGuideListValues", "(Ljava/util/List;)V", "Ljava/lang/String;", "getMajorValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChartItem {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<Candle> candle;
    private final List<ChartDescription> chart;
    private final float[] close;
    private List<String> guideListValues;
    private final String majorValue;
    private final float[] volume;

    public ChartItem(List<Candle> list, float[] fArr, float[] fArr2, List<ChartDescription> list2, List<String> list3, String str) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        Intrinsics.checkNotNullParameter(fArr2, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(list3, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.candle = list;
        this.volume = fArr;
        this.close = fArr2;
        this.chart = list2;
        this.guideListValues = list3;
        this.majorValue = str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            cls.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            int i3 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        ChartItem chartItem = (ChartItem) other;
        if (!Intrinsics.areEqual(this.candle, chartItem.candle)) {
            return false;
        }
        if (Arrays.equals(this.volume, chartItem.volume)) {
            return Arrays.equals(this.close, chartItem.close);
        }
        int i5 = IsEnabledMessage;
        int i6 = i5 + 119;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        int i8 = i5 + 35;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.candle.hashCode();
        int iHashCode2 = (((iHashCode * 31) + Arrays.hashCode(this.volume)) * 31) + Arrays.hashCode(this.close);
        int i4 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<Candle> list = this.candle;
        String string = Arrays.toString(this.volume);
        String string2 = Arrays.toString(this.close);
        List<ChartDescription> list2 = this.chart;
        List<String> list3 = this.guideListValues;
        String str = this.majorValue;
        StringBuilder sb = new StringBuilder("ChartItem(candle=");
        sb.append(list);
        sb.append(", volume=");
        sb.append(string);
        sb.append(", close=");
        sb.append(string2);
        sb.append(", chart=");
        sb.append(list2);
        sb.append(", guideListValues=");
        sb.append(list3);
        sb.append(", majorValue=");
        sb.append(str);
        sb.append(")");
        String string3 = sb.toString();
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string3;
        }
        throw null;
    }

    public final void setGuideListValues(List<String> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.guideListValues = list;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final float[] getVolume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        float[] fArr = this.volume;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return fArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMajorValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.majorValue;
        int i4 = i3 + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<String> getGuideListValues() {
        List<String> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.guideListValues;
            int i4 = 5 / 0;
        } else {
            list = this.guideListValues;
        }
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final float[] getClose() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        float[] fArr = this.close;
        int i4 = i3 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return fArr;
        }
        obj.hashCode();
        throw null;
    }

    public final List<ChartDescription> getChart() {
        List<ChartDescription> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            list = this.chart;
            int i4 = 89 / 0;
        } else {
            list = this.chart;
        }
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final List<Candle> getCandle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<Candle> list = this.candle;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ChartItem copy(List<Candle> candle, float[] volume, float[] close, List<ChartDescription> chart, List<String> guideListValues, String majorValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(candle, "");
        Intrinsics.checkNotNullParameter(volume, "");
        Intrinsics.checkNotNullParameter(close, "");
        Intrinsics.checkNotNullParameter(chart, "");
        Intrinsics.checkNotNullParameter(guideListValues, "");
        Intrinsics.checkNotNullParameter(majorValue, "");
        ChartItem chartItem = new ChartItem(candle, volume, close, chart, guideListValues, majorValue);
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return chartItem;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.majorValue;
        int i5 = i2 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.guideListValues;
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return list;
    }

    public final List<ChartDescription> component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<ChartDescription> list = this.chart;
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return list;
    }

    public final float[] component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.close;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float[] component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.volume;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Candle> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Candle> list = this.candle;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChartItem copy$default(ChartItem chartItem, List list, float[] fArr, float[] fArr2, List list2, List list3, String str, int i, Object obj) {
        float[] fArr3;
        float[] fArr4;
        List list4;
        String str2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 105;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        List list5 = (i3 % 2 == 0 && (i & 1) != 0) ? chartItem.candle : list;
        if ((i & 2) != 0) {
            int i5 = i4 + 69;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            fArr3 = chartItem.volume;
        } else {
            fArr3 = fArr;
        }
        if ((i & 4) != 0) {
            fArr4 = chartItem.close;
            int i7 = i4 + 61;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            fArr4 = fArr2;
        }
        List list6 = (i & 8) != 0 ? chartItem.chart : list2;
        if ((i & 16) != 0) {
            int i9 = i4 + 85;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                list4 = chartItem.guideListValues;
                int i10 = 82 / 0;
            } else {
                list4 = chartItem.guideListValues;
            }
        } else {
            list4 = list3;
        }
        if ((i & 32) != 0) {
            int i11 = i4 + 119;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 == 0) {
                String str3 = chartItem.majorValue;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = chartItem.majorValue;
        } else {
            str2 = str;
        }
        return chartItem.copy(list5, fArr3, fArr4, list6, list4, str2);
    }
}
