package com.xpinc.soma.inputs;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013"}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactionsColors;", "", "", "p0", "p1", "p2", "p3", "p4", "<init>", "(IIIII)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessageCompanion", "FlutterError", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaTransactionsColors {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final int IsEnabledMessage;

    private SomaTransactionsColors(int i, int i2, int i3, int i4, int i5) {
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
        this.IsEnabledMessage = i3;
        this.ColorUtilsCompanion = i4;
        this.FlutterError = i5;
    }

    public /* synthetic */ SomaTransactionsColors(int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 0 : i5);
    }

    public static /* synthetic */ SomaTransactionsColors ColorUtilsCompanion(SomaTransactionsColors somaTransactionsColors, int i, int i2, int i3, int i4, int i5, int i6) {
        if ((i6 & 1) != 0) {
            i = somaTransactionsColors.IsEnabledMessageCompanion;
        }
        int i7 = i;
        if ((i6 & 2) != 0) {
            i2 = somaTransactionsColors.ColorUtils;
        }
        int i8 = i2;
        if ((i6 & 4) != 0) {
            i3 = somaTransactionsColors.IsEnabledMessage;
        }
        int i9 = i3;
        if ((i6 & 8) != 0) {
            i4 = somaTransactionsColors.ColorUtilsCompanion;
        }
        int i10 = i4;
        if ((i6 & 16) != 0) {
            i5 = somaTransactionsColors.FlutterError;
        }
        return new SomaTransactionsColors(i7, i8, i9, i10, i5);
    }

    public final String toString() {
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.ColorUtils;
        int i3 = this.IsEnabledMessage;
        int i4 = this.ColorUtilsCompanion;
        int i5 = this.FlutterError;
        StringBuilder sb = new StringBuilder("SomaTransactionsColors(IsEnabledMessageCompanion=");
        sb.append(i);
        sb.append(", ColorUtils=");
        sb.append(i2);
        sb.append(", IsEnabledMessage=");
        sb.append(i3);
        sb.append(", ColorUtilsCompanion=");
        sb.append(i4);
        sb.append(", FlutterError=");
        sb.append(i5);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((this.IsEnabledMessageCompanion * 31) + this.ColorUtils) * 31) + this.IsEnabledMessage) * 31) + this.ColorUtilsCompanion) * 31) + this.FlutterError;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaTransactionsColors)) {
            return false;
        }
        SomaTransactionsColors somaTransactionsColors = (SomaTransactionsColors) p0;
        return this.IsEnabledMessageCompanion == somaTransactionsColors.IsEnabledMessageCompanion && this.ColorUtils == somaTransactionsColors.ColorUtils && this.IsEnabledMessage == somaTransactionsColors.IsEnabledMessage && this.ColorUtilsCompanion == somaTransactionsColors.ColorUtilsCompanion && this.FlutterError == somaTransactionsColors.FlutterError;
    }

    public SomaTransactionsColors() {
        this(0, 0, 0, 0, 0, 31, null);
    }
}
