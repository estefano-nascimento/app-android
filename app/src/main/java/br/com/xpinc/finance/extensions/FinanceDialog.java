package br.com.xpinc.finance.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0011\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/extensions/FinanceDialog;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "IsEnabledMessage", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinanceDialog {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.ColorUtilsCompanion;
        int i3 = this.IsEnabledMessageCompanion;
        String str = this.ColorUtils;
        String str2 = this.FlutterError;
        StringBuilder sb = new StringBuilder("FinanceDialog(ColorUtilsCompanion=");
        sb.append(i2);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(i3);
        sb.append(", ColorUtils=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i4 = FlutterError + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.ColorUtilsCompanion * 31) + this.IsEnabledMessageCompanion) * 31) + this.ColorUtils.hashCode()) * 31) + this.FlutterError.hashCode();
        int i4 = FlutterError + 11;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof FinanceDialog)) {
            int i2 = FlutterError + 63;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        FinanceDialog financeDialog = (FinanceDialog) p0;
        if (this.ColorUtilsCompanion != financeDialog.ColorUtilsCompanion) {
            return false;
        }
        if (this.IsEnabledMessageCompanion != financeDialog.IsEnabledMessageCompanion) {
            int i4 = FlutterError + 75;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 75 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, financeDialog.ColorUtils)) {
            int i6 = ToggleMessageCompanion + 51;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.FlutterError, financeDialog.FlutterError)) {
            return true;
        }
        int i8 = ToggleMessageCompanion + 93;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }
}
