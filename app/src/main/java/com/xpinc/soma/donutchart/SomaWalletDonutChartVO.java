package com.xpinc.soma.donutchart;

import com.xpinc.soma.donutchart.model.SomaDonutSegment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0007¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0013\u001a\u00020\u00108\u0007¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u001a8\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u001b"}, d2 = {"Lcom/xpinc/soma/donutchart/SomaWalletDonutChartVO;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;", "FlutterError", "Ljava/util/List;", "Lcom/xpinc/soma/donutchart/SomaWalletTitleVO;", "WakelockPlusApi", "Lcom/xpinc/soma/donutchart/SomaWalletTitleVO;", "IsEnabledMessage", "Lcom/xpinc/soma/donutchart/SomaWalletProfitabilityVO;", "ColorUtilsCompanion", "Lcom/xpinc/soma/donutchart/SomaWalletProfitabilityVO;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "Lcom/xpinc/soma/donutchart/SomaWalletRiskVO;", "Lcom/xpinc/soma/donutchart/SomaWalletRiskVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaWalletDonutChartVO {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final String IsEnabledMessageCompanion;
    final SomaWalletProfitabilityVO ColorUtilsCompanion;
    final List<SomaDonutSegment> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final SomaWalletRiskVO WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final String ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    final SomaWalletTitleVO IsEnabledMessage;

    public final String toString() {
        List<SomaDonutSegment> list = this.FlutterError;
        SomaWalletTitleVO somaWalletTitleVO = this.IsEnabledMessage;
        SomaWalletProfitabilityVO somaWalletProfitabilityVO = this.ColorUtilsCompanion;
        String str = this.ColorUtils;
        String str2 = this.IsEnabledMessageCompanion;
        SomaWalletRiskVO somaWalletRiskVO = this.WakelockPlusApi;
        StringBuilder sb = new StringBuilder("SomaWalletDonutChartVO(FlutterError=");
        sb.append(list);
        sb.append(", IsEnabledMessage=");
        sb.append(somaWalletTitleVO);
        sb.append(", ColorUtilsCompanion=");
        sb.append(somaWalletProfitabilityVO);
        sb.append(", ColorUtils=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str2);
        sb.append(", WakelockPlusApi=");
        sb.append(somaWalletRiskVO);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        int iHashCode2 = this.IsEnabledMessage.hashCode();
        SomaWalletProfitabilityVO somaWalletProfitabilityVO = this.ColorUtilsCompanion;
        int iHashCode3 = somaWalletProfitabilityVO == null ? 0 : somaWalletProfitabilityVO.hashCode();
        String str = this.ColorUtils;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.IsEnabledMessageCompanion;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        SomaWalletRiskVO somaWalletRiskVO = this.WakelockPlusApi;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (somaWalletRiskVO != null ? somaWalletRiskVO.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaWalletDonutChartVO)) {
            return false;
        }
        SomaWalletDonutChartVO somaWalletDonutChartVO = (SomaWalletDonutChartVO) p0;
        return Intrinsics.areEqual(this.FlutterError, somaWalletDonutChartVO.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, somaWalletDonutChartVO.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, somaWalletDonutChartVO.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, somaWalletDonutChartVO.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaWalletDonutChartVO.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApi, somaWalletDonutChartVO.WakelockPlusApi);
    }
}
