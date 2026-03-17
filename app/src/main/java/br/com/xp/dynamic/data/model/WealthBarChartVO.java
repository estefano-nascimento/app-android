package br.com.xp.dynamic.data.model;

import br.com.xp.components.chart.bar.BarChartItem;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ0\u0010\u000e\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001c\u0010\u000b"}, d2 = {"Lbr/com/xp/dynamic/data/model/WealthBarChartVO;", "", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "detail", "Lbr/com/xp/dynamic/data/model/BarChartItemVO;", "chart", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lbr/com/xp/components/chart/bar/BarChartItem;", "transformChart", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xp/dynamic/data/model/WealthBarChartVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getDetail", "getChart"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WealthBarChartVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final List<BarChartItemVO> chart;
    private final List<SimpleVO> detail;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public WealthBarChartVO(@JsonProperty("detail") List<? extends SimpleVO> list, @JsonProperty("chart") List<BarChartItemVO> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.detail = list;
        this.chart = list2;
    }

    public final List<BarChartItem> transformChart() {
        int i = 2 % 2;
        List<BarChartItemVO> list = this.chart;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BarChartItemVO barChartItemVO : list) {
            arrayList.add(new BarChartItem(barChartItemVO.getValue(), barChartItemVO.getLabel(), barChartItemVO.getEnabled()));
        }
        ArrayList arrayList2 = arrayList;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList2;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        List<SimpleVO> list = this.detail;
        List<BarChartItemVO> list2 = this.chart;
        StringBuilder sb = new StringBuilder("WealthBarChartVO(detail=");
        sb.append(list);
        sb.append(", chart=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.detail.hashCode() / 70) % this.chart.hashCode() : (this.detail.hashCode() * 31) + this.chart.hashCode();
        int i3 = ColorUtils + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final List<SimpleVO> getDetail() {
        List<SimpleVO> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            list = this.detail;
            int i4 = 49 / 0;
        } else {
            list = this.detail;
        }
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<BarChartItemVO> getChart() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<BarChartItemVO> list = this.chart;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WealthBarChartVO)) {
            return false;
        }
        WealthBarChartVO wealthBarChartVO = (WealthBarChartVO) other;
        if (Intrinsics.areEqual(this.detail, wealthBarChartVO.detail)) {
            return Intrinsics.areEqual(this.chart, wealthBarChartVO.chart);
        }
        int i4 = ColorUtilsCompanion + 105;
        ColorUtils = i4 % 128;
        return i4 % 2 != 0;
    }

    public final WealthBarChartVO copy(@JsonProperty("detail") List<? extends SimpleVO> detail, @JsonProperty("chart") List<BarChartItemVO> chart) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(chart, "");
        WealthBarChartVO wealthBarChartVO = new WealthBarChartVO(detail, chart);
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return wealthBarChartVO;
    }

    public final List<BarChartItemVO> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<BarChartItemVO> list = this.chart;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<SimpleVO> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<SimpleVO> list = this.detail;
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WealthBarChartVO copy$default(WealthBarChartVO wealthBarChartVO, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            list = wealthBarChartVO.detail;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 81;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            list2 = wealthBarChartVO.chart;
            if (i6 != 0) {
                int i7 = 24 / 0;
            }
        }
        WealthBarChartVO wealthBarChartVOCopy = wealthBarChartVO.copy(list, list2);
        int i8 = ColorUtilsCompanion + 87;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 82 / 0;
        }
        return wealthBarChartVOCopy;
    }
}
