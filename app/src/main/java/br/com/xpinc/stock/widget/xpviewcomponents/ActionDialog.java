package br.com.xpinc.stock.widget.xpviewcomponents;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/ActionDialog;", "", "", "p0", "p1", "p2", "p3", "Lkotlin/Function0;", "", "p4", "p5", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ToggleMessageCompanion", "Ljava/lang/String;", "FlutterError", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActionDialog {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<Unit> Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    public ActionDialog(String str, String str2, String str3, String str4, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function02, "");
        this.FlutterError = str;
        this.ColorUtils = str2;
        this.ColorUtilsCompanion = str3;
        this.IsEnabledMessage = str4;
        this.IsEnabledMessageCompanion = function0;
        this.Messages_gKt = function02;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.FlutterError;
        String str2 = this.ColorUtils;
        String str3 = this.ColorUtilsCompanion;
        String str4 = this.IsEnabledMessage;
        Function0<Unit> function0 = this.IsEnabledMessageCompanion;
        Function0<Unit> function02 = this.Messages_gKt;
        StringBuilder sb = new StringBuilder("ActionDialog(FlutterError=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(str2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str3);
        sb.append(", IsEnabledMessage=");
        sb.append(str4);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(function0);
        sb.append(", Messages_gKt=");
        sb.append(function02);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApi + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.FlutterError.hashCode() * 31) + this.ColorUtils.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.Messages_gKt.hashCode();
        int i4 = WakelockPlusApi + 117;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        if (this == p0) {
            int i5 = i3 + 95;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(p0 instanceof ActionDialog)) {
            return false;
        }
        ActionDialog actionDialog = (ActionDialog) p0;
        if (!Intrinsics.areEqual(this.FlutterError, actionDialog.FlutterError)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, actionDialog.ColorUtils)) {
            int i7 = WakelockPlusApi + 7;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, actionDialog.ColorUtilsCompanion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessage, actionDialog.IsEnabledMessage)) {
            int i9 = WakelockPlusApi + 103;
            Messages_gKt = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, actionDialog.IsEnabledMessageCompanion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.Messages_gKt, actionDialog.Messages_gKt)) {
            return true;
        }
        int i11 = Messages_gKt + 23;
        WakelockPlusApi = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }
}
