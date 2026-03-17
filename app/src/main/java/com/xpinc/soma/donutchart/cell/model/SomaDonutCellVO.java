package com.xpinc.soma.donutchart.cell.model;

import com.xpinc.soma.donutchart.model.SomaDonutSegment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JP\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b'\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017"}, d2 = {"Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellVO;", "", "Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;", "chart", "", "percentage", "title", "value", "Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellRiskVO;", "risk", "Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellProfitabilityVO;", "profitability", "<init>", "(Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellRiskVO;Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellProfitabilityVO;)V", "component1", "()Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellRiskVO;", "component6", "()Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellProfitabilityVO;", "copy", "(Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellRiskVO;Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellProfitabilityVO;)Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;", "getChart", "Ljava/lang/String;", "getPercentage", "getTitle", "getValue", "Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellRiskVO;", "getRisk", "Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellProfitabilityVO;", "getProfitability"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaDonutCellVO {
    private final SomaDonutSegment chart;
    private final String percentage;
    private final SomaDonutCellProfitabilityVO profitability;
    private final SomaDonutCellRiskVO risk;
    private final String title;
    private final String value;

    public SomaDonutCellVO(SomaDonutSegment somaDonutSegment, String str, String str2, String str3, SomaDonutCellRiskVO somaDonutCellRiskVO, SomaDonutCellProfitabilityVO somaDonutCellProfitabilityVO) {
        Intrinsics.checkNotNullParameter(somaDonutSegment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.chart = somaDonutSegment;
        this.percentage = str;
        this.title = str2;
        this.value = str3;
        this.risk = somaDonutCellRiskVO;
        this.profitability = somaDonutCellProfitabilityVO;
    }

    public /* synthetic */ SomaDonutCellVO(SomaDonutSegment somaDonutSegment, String str, String str2, String str3, SomaDonutCellRiskVO somaDonutCellRiskVO, SomaDonutCellProfitabilityVO somaDonutCellProfitabilityVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(somaDonutSegment, str, str2, str3, (i & 16) != 0 ? null : somaDonutCellRiskVO, (i & 32) != 0 ? null : somaDonutCellProfitabilityVO);
    }

    public final String toString() {
        SomaDonutSegment somaDonutSegment = this.chart;
        String str = this.percentage;
        String str2 = this.title;
        String str3 = this.value;
        SomaDonutCellRiskVO somaDonutCellRiskVO = this.risk;
        SomaDonutCellProfitabilityVO somaDonutCellProfitabilityVO = this.profitability;
        StringBuilder sb = new StringBuilder("SomaDonutCellVO(chart=");
        sb.append(somaDonutSegment);
        sb.append(", percentage=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(", risk=");
        sb.append(somaDonutCellRiskVO);
        sb.append(", profitability=");
        sb.append(somaDonutCellProfitabilityVO);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.chart.hashCode();
        int iHashCode2 = this.percentage.hashCode();
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.value.hashCode();
        SomaDonutCellRiskVO somaDonutCellRiskVO = this.risk;
        int iHashCode5 = somaDonutCellRiskVO == null ? 0 : somaDonutCellRiskVO.hashCode();
        SomaDonutCellProfitabilityVO somaDonutCellProfitabilityVO = this.profitability;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (somaDonutCellProfitabilityVO != null ? somaDonutCellProfitabilityVO.hashCode() : 0);
    }

    public final String getValue() {
        return this.value;
    }

    public final String getTitle() {
        return this.title;
    }

    public final SomaDonutCellRiskVO getRisk() {
        return this.risk;
    }

    public final SomaDonutCellProfitabilityVO getProfitability() {
        return this.profitability;
    }

    public final String getPercentage() {
        return this.percentage;
    }

    public final SomaDonutSegment getChart() {
        return this.chart;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaDonutCellVO)) {
            return false;
        }
        SomaDonutCellVO somaDonutCellVO = (SomaDonutCellVO) other;
        return Intrinsics.areEqual(this.chart, somaDonutCellVO.chart) && Intrinsics.areEqual(this.percentage, somaDonutCellVO.percentage) && Intrinsics.areEqual(this.title, somaDonutCellVO.title) && Intrinsics.areEqual(this.value, somaDonutCellVO.value) && Intrinsics.areEqual(this.risk, somaDonutCellVO.risk) && Intrinsics.areEqual(this.profitability, somaDonutCellVO.profitability);
    }

    public final SomaDonutCellVO copy(SomaDonutSegment chart, String percentage, String title, String value, SomaDonutCellRiskVO risk, SomaDonutCellProfitabilityVO profitability) {
        Intrinsics.checkNotNullParameter(chart, "");
        Intrinsics.checkNotNullParameter(percentage, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        return new SomaDonutCellVO(chart, percentage, title, value, risk, profitability);
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SomaDonutCellProfitabilityVO getProfitability() {
        return this.profitability;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SomaDonutCellRiskVO getRisk() {
        return this.risk;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SomaDonutSegment getChart() {
        return this.chart;
    }

    public static /* synthetic */ SomaDonutCellVO copy$default(SomaDonutCellVO somaDonutCellVO, SomaDonutSegment somaDonutSegment, String str, String str2, String str3, SomaDonutCellRiskVO somaDonutCellRiskVO, SomaDonutCellProfitabilityVO somaDonutCellProfitabilityVO, int i, Object obj) {
        if ((i & 1) != 0) {
            somaDonutSegment = somaDonutCellVO.chart;
        }
        if ((i & 2) != 0) {
            str = somaDonutCellVO.percentage;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = somaDonutCellVO.title;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = somaDonutCellVO.value;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            somaDonutCellRiskVO = somaDonutCellVO.risk;
        }
        SomaDonutCellRiskVO somaDonutCellRiskVO2 = somaDonutCellRiskVO;
        if ((i & 32) != 0) {
            somaDonutCellProfitabilityVO = somaDonutCellVO.profitability;
        }
        return somaDonutCellVO.copy(somaDonutSegment, str4, str5, str6, somaDonutCellRiskVO2, somaDonutCellProfitabilityVO);
    }
}
