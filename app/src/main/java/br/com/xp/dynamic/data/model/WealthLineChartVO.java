package br.com.xp.dynamic.data.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001Bm\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0001\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019Jt\u0010\u001b\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0003\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b$\u0010%R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010\u0012R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u0012R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010&\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010+R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0016R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b.\u0010\u0012R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u0010\u0019R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b1\u0010\u0019"}, d2 = {"Lbr/com/xp/dynamic/data/model/WealthLineChartVO;", "", "", "Lbr/com/xp/dynamic/data/model/MultipleLineChartVO;", "charts", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "indexers", "filters", "Lbr/com/xp/dynamic/data/model/LegendVO;", "legend", "", "queryStringList", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analyticsChart", "analyticsIndexer", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lbr/com/xp/dynamic/data/model/LegendVO;Ljava/util/List;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "()Lbr/com/xp/dynamic/data/model/LegendVO;", "component5", "component6", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "component7", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lbr/com/xp/dynamic/data/model/LegendVO;Ljava/util/List;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xp/dynamic/data/model/WealthLineChartVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getCharts", "getIndexers", "getFilters", "setFilters", "(Ljava/util/List;)V", "Lbr/com/xp/dynamic/data/model/LegendVO;", "getLegend", "getQueryStringList", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalyticsChart", "getAnalyticsIndexer"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WealthLineChartVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final AnalyticsModel analyticsChart;
    private final AnalyticsModel analyticsIndexer;
    private final List<MultipleLineChartVO> charts;
    private List<OptionFilterVO> filters;
    private final List<OptionFilterVO> indexers;
    private final LegendVO legend;
    private final List<String> queryStringList;

    @JsonCreator
    public WealthLineChartVO(@JsonProperty("charts") List<MultipleLineChartVO> list, @JsonProperty("indexers") List<OptionFilterVO> list2, @JsonProperty("filters") List<OptionFilterVO> list3, @JsonProperty("legend") LegendVO legendVO, @JsonProperty("optionPreview") List<String> list4, @JsonProperty("analyticsChart") AnalyticsModel analyticsModel, @JsonProperty("analyticsIndexer") AnalyticsModel analyticsModel2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(list3, "");
        Intrinsics.checkNotNullParameter(list4, "");
        this.charts = list;
        this.indexers = list2;
        this.filters = list3;
        this.legend = legendVO;
        this.queryStringList = list4;
        this.analyticsChart = analyticsModel;
        this.analyticsIndexer = analyticsModel2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<MultipleLineChartVO> list = this.charts;
        List<OptionFilterVO> list2 = this.indexers;
        List<OptionFilterVO> list3 = this.filters;
        LegendVO legendVO = this.legend;
        List<String> list4 = this.queryStringList;
        AnalyticsModel analyticsModel = this.analyticsChart;
        AnalyticsModel analyticsModel2 = this.analyticsIndexer;
        StringBuilder sb = new StringBuilder("WealthLineChartVO(charts=");
        sb.append(list);
        sb.append(", indexers=");
        sb.append(list2);
        sb.append(", filters=");
        sb.append(list3);
        sb.append(", legend=");
        sb.append(legendVO);
        sb.append(", queryStringList=");
        sb.append(list4);
        sb.append(", analyticsChart=");
        sb.append(analyticsModel);
        sb.append(", analyticsIndexer=");
        sb.append(analyticsModel2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final void setFilters(List<OptionFilterVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.filters = list;
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.charts.hashCode();
        int iHashCode4 = this.indexers.hashCode();
        int iHashCode5 = this.filters.hashCode();
        LegendVO legendVO = this.legend;
        int iHashCode6 = 0;
        if (legendVO == null) {
            int i2 = FlutterError + 7;
            ColorUtils = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = legendVO.hashCode();
        }
        int iHashCode7 = this.queryStringList.hashCode();
        AnalyticsModel analyticsModel = this.analyticsChart;
        if (analyticsModel == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = analyticsModel.hashCode();
            int i3 = FlutterError + 105;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        AnalyticsModel analyticsModel2 = this.analyticsIndexer;
        if (analyticsModel2 != null) {
            int i5 = FlutterError + 107;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                analyticsModel2.hashCode();
                throw null;
            }
            iHashCode6 = analyticsModel2.hashCode();
        }
        int i6 = (((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode6;
        int i7 = ColorUtils + 11;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return i6;
    }

    public final List<String> getQueryStringList() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.queryStringList;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 71 / 0;
        }
        return list;
    }

    public final LegendVO getLegend() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        LegendVO legendVO = this.legend;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return legendVO;
    }

    public final List<OptionFilterVO> getIndexers() {
        List<OptionFilterVO> list;
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            list = this.indexers;
            int i4 = 10 / 0;
        } else {
            list = this.indexers;
        }
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<OptionFilterVO> getFilters() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<OptionFilterVO> list = this.filters;
        int i4 = i3 + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<MultipleLineChartVO> getCharts() {
        List<MultipleLineChartVO> list;
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            list = this.charts;
            int i4 = 80 / 0;
        } else {
            list = this.charts;
        }
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel getAnalyticsIndexer() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analyticsIndexer;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final AnalyticsModel getAnalyticsChart() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analyticsChart;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof WealthLineChartVO)) {
            int i7 = i3 + 21;
            ColorUtils = i7 % 128;
            return i7 % 2 != 0;
        }
        WealthLineChartVO wealthLineChartVO = (WealthLineChartVO) other;
        if (!Intrinsics.areEqual(this.charts, wealthLineChartVO.charts)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.indexers, wealthLineChartVO.indexers)) {
            int i8 = FlutterError + 5;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.filters, wealthLineChartVO.filters) || !Intrinsics.areEqual(this.legend, wealthLineChartVO.legend)) {
            return false;
        }
        if (Intrinsics.areEqual(this.queryStringList, wealthLineChartVO.queryStringList)) {
            return Intrinsics.areEqual(this.analyticsChart, wealthLineChartVO.analyticsChart) && Intrinsics.areEqual(this.analyticsIndexer, wealthLineChartVO.analyticsIndexer);
        }
        int i10 = FlutterError + 69;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final WealthLineChartVO copy(@JsonProperty("charts") List<MultipleLineChartVO> charts, @JsonProperty("indexers") List<OptionFilterVO> indexers, @JsonProperty("filters") List<OptionFilterVO> filters, @JsonProperty("legend") LegendVO legend, @JsonProperty("optionPreview") List<String> queryStringList, @JsonProperty("analyticsChart") AnalyticsModel analyticsChart, @JsonProperty("analyticsIndexer") AnalyticsModel analyticsIndexer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(charts, "");
        Intrinsics.checkNotNullParameter(indexers, "");
        Intrinsics.checkNotNullParameter(filters, "");
        Intrinsics.checkNotNullParameter(queryStringList, "");
        WealthLineChartVO wealthLineChartVO = new WealthLineChartVO(charts, indexers, filters, legend, queryStringList, analyticsChart, analyticsIndexer);
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return wealthLineChartVO;
    }

    public final AnalyticsModel component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analyticsIndexer;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return analyticsModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analyticsChart;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<String> list = this.queryStringList;
        int i4 = i2 + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final LegendVO component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        LegendVO legendVO = this.legend;
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
        return legendVO;
    }

    public final List<OptionFilterVO> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<OptionFilterVO> list = this.filters;
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final List<OptionFilterVO> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        List<OptionFilterVO> list = this.indexers;
        int i4 = i2 + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final List<MultipleLineChartVO> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<MultipleLineChartVO> list = this.charts;
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WealthLineChartVO copy$default(WealthLineChartVO wealthLineChartVO, List list, List list2, List list3, LegendVO legendVO, List list4, AnalyticsModel analyticsModel, AnalyticsModel analyticsModel2, int i, Object obj) {
        LegendVO legendVO2;
        List list5;
        AnalyticsModel analyticsModel3;
        int i2 = 2 % 2;
        List list6 = (i & 1) != 0 ? wealthLineChartVO.charts : list;
        List list7 = (i & 2) != 0 ? wealthLineChartVO.indexers : list2;
        List list8 = (i & 4) != 0 ? wealthLineChartVO.filters : list3;
        if ((i & 8) != 0) {
            int i3 = ColorUtils + 49;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                LegendVO legendVO3 = wealthLineChartVO.legend;
                throw null;
            }
            legendVO2 = wealthLineChartVO.legend;
        } else {
            legendVO2 = legendVO;
        }
        if ((i & 16) != 0) {
            int i4 = FlutterError + 81;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            list5 = wealthLineChartVO.queryStringList;
        } else {
            list5 = list4;
        }
        if ((i & 32) != 0) {
            analyticsModel3 = wealthLineChartVO.analyticsChart;
            int i6 = ColorUtils + 27;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        } else {
            analyticsModel3 = analyticsModel;
        }
        WealthLineChartVO wealthLineChartVOCopy = wealthLineChartVO.copy(list6, list7, list8, legendVO2, list5, analyticsModel3, (i & 64) != 0 ? wealthLineChartVO.analyticsIndexer : analyticsModel2);
        int i8 = FlutterError + 19;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return wealthLineChartVOCopy;
    }
}
