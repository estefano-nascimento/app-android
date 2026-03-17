package br.com.xpinc.soma.riskgenius.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0010"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusVO;", "", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderVO;", "riskHeader", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;", "riskChart", "", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusSubtitle;", "subtitles", "<init>", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderVO;Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;Ljava/util/List;)V", "component1", "()Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderVO;", "component2", "()Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;", "component3", "()Ljava/util/List;", "copy", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderVO;Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;Ljava/util/List;)Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderVO;", "getRiskHeader", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;", "getRiskChart", "Ljava/util/List;", "getSubtitles"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaRiskGeniusVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final SomaRiskGeniusChartData riskChart;
    private final SomaRiskGeniusHeaderVO riskHeader;
    private final List<SomaRiskGeniusSubtitle> subtitles;

    public SomaRiskGeniusVO(SomaRiskGeniusHeaderVO somaRiskGeniusHeaderVO, SomaRiskGeniusChartData somaRiskGeniusChartData, List<SomaRiskGeniusSubtitle> list) {
        Intrinsics.checkNotNullParameter(somaRiskGeniusHeaderVO, "");
        Intrinsics.checkNotNullParameter(somaRiskGeniusChartData, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.riskHeader = somaRiskGeniusHeaderVO;
        this.riskChart = somaRiskGeniusChartData;
        this.subtitles = list;
    }

    public final String toString() {
        int i = 2 % 2;
        SomaRiskGeniusHeaderVO somaRiskGeniusHeaderVO = this.riskHeader;
        SomaRiskGeniusChartData somaRiskGeniusChartData = this.riskChart;
        List<SomaRiskGeniusSubtitle> list = this.subtitles;
        StringBuilder sb = new StringBuilder("SomaRiskGeniusVO(riskHeader=");
        sb.append(somaRiskGeniusHeaderVO);
        sb.append(", riskChart=");
        sb.append(somaRiskGeniusChartData);
        sb.append(", subtitles=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.riskHeader.hashCode() * 31) + this.riskChart.hashCode()) * 31) + this.subtitles.hashCode();
        int i4 = ColorUtils + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<SomaRiskGeniusSubtitle> getSubtitles() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<SomaRiskGeniusSubtitle> list = this.subtitles;
        int i5 = i3 + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final SomaRiskGeniusHeaderVO getRiskHeader() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SomaRiskGeniusHeaderVO somaRiskGeniusHeaderVO = this.riskHeader;
        int i4 = i2 + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaRiskGeniusHeaderVO;
    }

    public final SomaRiskGeniusChartData getRiskChart() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        SomaRiskGeniusChartData somaRiskGeniusChartData = this.riskChart;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaRiskGeniusChartData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaRiskGeniusVO)) {
            return false;
        }
        SomaRiskGeniusVO somaRiskGeniusVO = (SomaRiskGeniusVO) other;
        if (!Intrinsics.areEqual(this.riskHeader, somaRiskGeniusVO.riskHeader)) {
            int i3 = ColorUtilsCompanion + 55;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.riskChart, somaRiskGeniusVO.riskChart)) {
            return Intrinsics.areEqual(this.subtitles, somaRiskGeniusVO.subtitles);
        }
        int i5 = ColorUtils + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final SomaRiskGeniusVO copy(SomaRiskGeniusHeaderVO riskHeader, SomaRiskGeniusChartData riskChart, List<SomaRiskGeniusSubtitle> subtitles) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskHeader, "");
        Intrinsics.checkNotNullParameter(riskChart, "");
        Intrinsics.checkNotNullParameter(subtitles, "");
        SomaRiskGeniusVO somaRiskGeniusVO = new SomaRiskGeniusVO(riskHeader, riskChart, subtitles);
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaRiskGeniusVO;
    }

    public final List<SomaRiskGeniusSubtitle> component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<SomaRiskGeniusSubtitle> list = this.subtitles;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final SomaRiskGeniusChartData component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SomaRiskGeniusChartData somaRiskGeniusChartData = this.riskChart;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return somaRiskGeniusChartData;
    }

    public final SomaRiskGeniusHeaderVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SomaRiskGeniusHeaderVO somaRiskGeniusHeaderVO = this.riskHeader;
        int i5 = i2 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return somaRiskGeniusHeaderVO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SomaRiskGeniusVO copy$default(SomaRiskGeniusVO somaRiskGeniusVO, SomaRiskGeniusHeaderVO somaRiskGeniusHeaderVO, SomaRiskGeniusChartData somaRiskGeniusChartData, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            somaRiskGeniusHeaderVO = somaRiskGeniusVO.riskHeader;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            SomaRiskGeniusChartData somaRiskGeniusChartData2 = somaRiskGeniusVO.riskChart;
            int i6 = i3 + 67;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            somaRiskGeniusChartData = somaRiskGeniusChartData2;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtilsCompanion + 23;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                List<SomaRiskGeniusSubtitle> list2 = somaRiskGeniusVO.subtitles;
                throw null;
            }
            list = somaRiskGeniusVO.subtitles;
        }
        return somaRiskGeniusVO.copy(somaRiskGeniusHeaderVO, somaRiskGeniusChartData, list);
    }
}
