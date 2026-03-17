package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JX\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\t\u001a\u00020\u00022\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b)\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010\u0010R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0018"}, d2 = {"Lbr/com/xp/dynamic/data/model/MultipleLineChartVO;", "", "", "title", "", "wealth", "", "profit", "percent", FirebaseAnalytics.Param.INDEX, "", "Lbr/com/xp/dynamic/data/model/MultipleChartItemVO;", "chart", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "()Ljava/lang/Float;", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/dynamic/data/model/MultipleLineChartVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/lang/Double;", "getWealth", "Ljava/lang/Float;", "getProfit", "getPercent", "getIndex", "Ljava/util/List;", "getChart"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MultipleLineChartVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final List<MultipleChartItemVO> chart;
    private final String index;
    private final Float percent;
    private final Float profit;
    private final String title;
    private final Double wealth;

    @JsonCreator
    public MultipleLineChartVO(@JsonProperty("title") String str, @JsonProperty("wealth") Double d, @JsonProperty("profit") Float f, @JsonProperty("percent") Float f2, @JsonProperty(FirebaseAnalytics.Param.INDEX) String str2, @JsonProperty("chart") List<MultipleChartItemVO> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.wealth = d;
        this.profit = f;
        this.percent = f2;
        this.index = str2;
        this.chart = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        Double d = this.wealth;
        Float f = this.profit;
        Float f2 = this.percent;
        String str2 = this.index;
        List<MultipleChartItemVO> list = this.chart;
        StringBuilder sb = new StringBuilder("MultipleLineChartVO(title=");
        sb.append(str);
        sb.append(", wealth=");
        sb.append(d);
        sb.append(", profit=");
        sb.append(f);
        sb.append(", percent=");
        sb.append(f2);
        sb.append(", index=");
        sb.append(str2);
        sb.append(", chart=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.title.hashCode();
        Double d = this.wealth;
        if (d == null) {
            int i2 = ColorUtilsCompanion + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        Float f = this.profit;
        if (f == null) {
            int i4 = ColorUtilsCompanion + 31;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = f.hashCode();
        }
        Float f2 = this.percent;
        return (((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + (f2 != null ? f2.hashCode() : 0)) * 31) + this.index.hashCode()) * 31) + this.chart.hashCode();
    }

    public final Double getWealth() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.wealth;
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Float getProfit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Float f = this.profit;
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final Float getPercent() {
        Float f;
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            f = this.percent;
            int i4 = 91 / 0;
        } else {
            f = this.percent;
        }
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIndex() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.index;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<MultipleChartItemVO> getChart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.chart;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(!(other instanceof MultipleLineChartVO))) {
            MultipleLineChartVO multipleLineChartVO = (MultipleLineChartVO) other;
            if (!Intrinsics.areEqual(this.title, multipleLineChartVO.title)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.wealth, (Object) multipleLineChartVO.wealth)) {
                int i4 = ColorUtils + 49;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.profit, (Object) multipleLineChartVO.profit)) {
                return false;
            }
            if (!(!Intrinsics.areEqual((Object) this.percent, (Object) multipleLineChartVO.percent))) {
                if (!Intrinsics.areEqual(this.index, multipleLineChartVO.index)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.chart, multipleLineChartVO.chart)) {
                    return true;
                }
                int i6 = ColorUtils + 33;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = ColorUtils + 67;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        return false;
    }

    public final MultipleLineChartVO copy(@JsonProperty("title") String title, @JsonProperty("wealth") Double wealth, @JsonProperty("profit") Float profit, @JsonProperty("percent") Float percent, @JsonProperty(FirebaseAnalytics.Param.INDEX) String index, @JsonProperty("chart") List<MultipleChartItemVO> chart) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(index, "");
        Intrinsics.checkNotNullParameter(chart, "");
        MultipleLineChartVO multipleLineChartVO = new MultipleLineChartVO(title, wealth, profit, percent, index, chart);
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return multipleLineChartVO;
        }
        throw null;
    }

    public final List<MultipleChartItemVO> component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.chart;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.index;
        int i5 = i3 + 27;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Float component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Float f = this.percent;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final Float component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.profit;
        }
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.wealth;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultipleLineChartVO copy$default(MultipleLineChartVO multipleLineChartVO, String str, Double d, Float f, Float f2, String str2, List list, int i, Object obj) {
        String str3;
        Double d2;
        Float f3;
        String str4;
        List list2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str3 = multipleLineChartVO.title;
            int i3 = ColorUtils + 5;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str3 = str;
        }
        if ((i & 2) != 0) {
            d2 = multipleLineChartVO.wealth;
            int i5 = ColorUtils + 27;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            d2 = d;
        }
        Float f4 = (i & 4) != 0 ? multipleLineChartVO.profit : f;
        if ((i & 8) != 0) {
            int i7 = ColorUtilsCompanion + 109;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            f3 = multipleLineChartVO.percent;
        } else {
            f3 = f2;
        }
        if ((i & 16) != 0) {
            int i9 = ColorUtils + 11;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                str4 = multipleLineChartVO.index;
                int i10 = 52 / 0;
            } else {
                str4 = multipleLineChartVO.index;
            }
        } else {
            str4 = str2;
        }
        if ((i & 32) != 0) {
            list2 = multipleLineChartVO.chart;
            int i11 = ColorUtilsCompanion + 17;
            ColorUtils = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 3 / 5;
            }
        } else {
            list2 = list;
        }
        return multipleLineChartVO.copy(str3, d2, f4, f3, str4, list2);
    }
}
