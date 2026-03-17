package br.com.xpinc.stock.widget.xpviewcomponents;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0011\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0011\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/GeniusDialog;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ToggleMessageCompanion", "Ljava/lang/String;", "ColorUtils", "IsEnabledMessageCompanion", "FlutterError", "IsEnabledMessage", "ColorUtilsCompanion", "Lkotlin/Function0;", "", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GeniusDialog {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        String str2 = this.IsEnabledMessageCompanion;
        String str3 = this.IsEnabledMessage;
        String str4 = this.FlutterError;
        Function0<Unit> function0 = this.ColorUtilsCompanion;
        Function0<Unit> function02 = this.ToggleMessageCompanion;
        StringBuilder sb = new StringBuilder("GeniusDialog(ColorUtils=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str2);
        sb.append(", IsEnabledMessage=");
        sb.append(str3);
        sb.append(", FlutterError=");
        sb.append(str4);
        sb.append(", ColorUtilsCompanion=");
        sb.append(function0);
        sb.append(", ToggleMessageCompanion=");
        sb.append(function02);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.ColorUtils.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.FlutterError.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.ToggleMessageCompanion.hashCode();
        int i4 = ToggleMessage + 13;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = WakelockPlusApiCompanion + 91;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof GeniusDialog)) {
            int i4 = ToggleMessage + 105;
            WakelockPlusApiCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        GeniusDialog geniusDialog = (GeniusDialog) p0;
        if (!Intrinsics.areEqual(this.ColorUtils, geniusDialog.ColorUtils) || !Intrinsics.areEqual(this.IsEnabledMessageCompanion, geniusDialog.IsEnabledMessageCompanion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessage, geniusDialog.IsEnabledMessage)) {
            int i5 = ToggleMessage + 89;
            WakelockPlusApiCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.FlutterError, geniusDialog.FlutterError)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, geniusDialog.ColorUtilsCompanion)) {
            return Intrinsics.areEqual(this.ToggleMessageCompanion, geniusDialog.ToggleMessageCompanion);
        }
        int i6 = ToggleMessage + 59;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }
}
