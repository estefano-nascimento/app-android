package com.xpinc.soma.donutchart;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0011\u0010\f\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00118\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lcom/xpinc/soma/donutchart/SomaWalletProfitabilityVO;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "FlutterError", "ColorUtilsCompanion", "Lcom/xpinc/soma/donutchart/SomaWalletProfitabilityIconVO;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/donutchart/SomaWalletProfitabilityIconVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaWalletProfitabilityVO {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final String IsEnabledMessage;
    final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final SomaWalletProfitabilityIconVO ColorUtilsCompanion;

    public final String toString() {
        String str = this.ColorUtils;
        String str2 = this.FlutterError;
        String str3 = this.IsEnabledMessage;
        SomaWalletProfitabilityIconVO somaWalletProfitabilityIconVO = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("SomaWalletProfitabilityVO(ColorUtils=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(str2);
        sb.append(", IsEnabledMessage=");
        sb.append(str3);
        sb.append(", ColorUtilsCompanion=");
        sb.append(somaWalletProfitabilityIconVO);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (((((this.ColorUtils.hashCode() * 31) + this.FlutterError.hashCode()) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaWalletProfitabilityVO)) {
            return false;
        }
        SomaWalletProfitabilityVO somaWalletProfitabilityVO = (SomaWalletProfitabilityVO) p0;
        return Intrinsics.areEqual(this.ColorUtils, somaWalletProfitabilityVO.ColorUtils) && Intrinsics.areEqual(this.FlutterError, somaWalletProfitabilityVO.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, somaWalletProfitabilityVO.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, somaWalletProfitabilityVO.ColorUtilsCompanion);
    }
}
