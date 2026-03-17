package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JH\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00022\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000eR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014"}, d2 = {"Lbr/com/xp/dynamic/data/model/LineChartVO;", "", "", "action", "title", "", "value", "monthlyIndex", "", "Lbr/com/xp/dynamic/data/model/ChartItem;", "chart", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()D", "component4", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/util/List;)Lbr/com/xp/dynamic/data/model/LineChartVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAction", "getTitle", "D", "getValue", "getMonthlyIndex", "Ljava/util/List;", "getChart"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LineChartVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String action;
    private final List<ChartItem> chart;
    private final String monthlyIndex;
    private final String title;
    private final double value;

    @JsonCreator
    public LineChartVO(@JsonProperty("action") String str, @JsonProperty("title") String str2, @JsonProperty("value") double d, @JsonProperty(FirebaseAnalytics.Param.INDEX) String str3, @JsonProperty("chart") List<ChartItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.action = str;
        this.title = str2;
        this.value = d;
        this.monthlyIndex = str3;
        this.chart = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.action;
        String str2 = this.title;
        double d = this.value;
        String str3 = this.monthlyIndex;
        List<ChartItem> list = this.chart;
        StringBuilder sb = new StringBuilder("LineChartVO(action=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(d);
        sb.append(", monthlyIndex=");
        sb.append(str3);
        sb.append(", chart=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.action.hashCode() * 31) + this.title.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.value)) * 31) + this.monthlyIndex.hashCode()) * 31) + this.chart.hashCode();
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final double getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getMonthlyIndex() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.monthlyIndex;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<ChartItem> getChart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<ChartItem> list = this.chart;
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        return list;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 65;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof LineChartVO)) {
            int i4 = ColorUtilsCompanion + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        LineChartVO lineChartVO = (LineChartVO) other;
        if (!Intrinsics.areEqual(this.action, lineChartVO.action)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, lineChartVO.title)) {
            int i6 = ColorUtilsCompanion + 101;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Double.compare(this.value, lineChartVO.value) == 0) {
            return Intrinsics.areEqual(this.monthlyIndex, lineChartVO.monthlyIndex) && Intrinsics.areEqual(this.chart, lineChartVO.chart);
        }
        int i8 = ColorUtils + 15;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final LineChartVO copy(@JsonProperty("action") String action, @JsonProperty("title") String title, @JsonProperty("value") double value, @JsonProperty(FirebaseAnalytics.Param.INDEX) String monthlyIndex, @JsonProperty("chart") List<ChartItem> chart) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(monthlyIndex, "");
        Intrinsics.checkNotNullParameter(chart, "");
        LineChartVO lineChartVO = new LineChartVO(action, title, value, monthlyIndex, chart);
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return lineChartVO;
    }

    public final List<ChartItem> component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<ChartItem> list = this.chart;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.monthlyIndex;
        int i4 = i3 + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.title;
            int i4 = 54 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.action;
            int i4 = 43 / 0;
        } else {
            str = this.action;
        }
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LineChartVO copy$default(LineChartVO lineChartVO, String str, String str2, double d, String str3, List list, int i, Object obj) {
        double d2;
        String str4;
        List list2;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        String str5 = (i & 1) != 0 ? lineChartVO.action : str;
        String str6 = (i & 2) != 0 ? lineChartVO.title : str2;
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i6 = i3 + 13;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                double d3 = lineChartVO.value;
                obj2.hashCode();
                throw null;
            }
            d2 = lineChartVO.value;
        } else {
            d2 = d;
        }
        if ((i & 8) != 0) {
            int i7 = i3 + 107;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                String str7 = lineChartVO.monthlyIndex;
                throw null;
            }
            str4 = lineChartVO.monthlyIndex;
        } else {
            str4 = str3;
        }
        if ((i & 16) != 0) {
            list2 = lineChartVO.chart;
            int i8 = ColorUtils + 51;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            list2 = list;
        }
        LineChartVO lineChartVOCopy = lineChartVO.copy(str5, str6, d2, str4, list2);
        int i10 = ColorUtilsCompanion + 9;
        ColorUtils = i10 % 128;
        if (i10 % 2 != 0) {
            return lineChartVOCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
