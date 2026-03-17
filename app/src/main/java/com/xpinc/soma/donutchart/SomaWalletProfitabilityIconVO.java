package com.xpinc.soma.donutchart;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0013\u0010\f\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\r"}, d2 = {"Lcom/xpinc/soma/donutchart/SomaWalletProfitabilityIconVO;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaWalletProfitabilityIconVO {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final String ColorUtils;

    public final String toString() {
        String str = this.ColorUtilsCompanion;
        String str2 = this.FlutterError;
        String str3 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("SomaWalletProfitabilityIconVO(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(str2);
        sb.append(", ColorUtils=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        String str = this.FlutterError;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.ColorUtils;
        return (((iHashCode * 31) + iHashCode2) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaWalletProfitabilityIconVO)) {
            return false;
        }
        SomaWalletProfitabilityIconVO somaWalletProfitabilityIconVO = (SomaWalletProfitabilityIconVO) p0;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, somaWalletProfitabilityIconVO.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, somaWalletProfitabilityIconVO.FlutterError) && Intrinsics.areEqual(this.ColorUtils, somaWalletProfitabilityIconVO.ColorUtils);
    }
}
