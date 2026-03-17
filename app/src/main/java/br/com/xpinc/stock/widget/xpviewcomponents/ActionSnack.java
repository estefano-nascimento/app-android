package br.com.xpinc.stock.widget.xpviewcomponents;

import com.xpinc.soma.alerts.SomaAlert;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/ActionSnack;", "", "", "p0", "", "p1", "p2", "p3", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "p4", "<init>", "(Ljava/lang/String;IIILcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "()Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActionSnack {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaAlert.Mode.Type IsEnabledMessageCompanion;
    private final String ColorUtilsCompanion;
    private final int FlutterError;
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    public ActionSnack(String str, int i, int i2, int i3, SomaAlert.Mode.Type type) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(type, "");
        this.ColorUtilsCompanion = str;
        this.FlutterError = i;
        this.IsEnabledMessage = i2;
        this.ColorUtils = i3;
        this.IsEnabledMessageCompanion = type;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        int i2 = this.FlutterError;
        int i3 = this.IsEnabledMessage;
        int i4 = this.ColorUtils;
        SomaAlert.Mode.Type type = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("ActionSnack(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(i2);
        sb.append(", IsEnabledMessage=");
        sb.append(i3);
        sb.append(", ColorUtils=");
        sb.append(i4);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(type);
        sb.append(")");
        String string = sb.toString();
        int i5 = WakelockPlusApi + 109;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        SomaAlert.Mode.Type type;
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = ((((((this.ColorUtilsCompanion.hashCode() * 16) % this.FlutterError) / 86) * this.IsEnabledMessage) * 118) >>> this.ColorUtils) << 87;
            type = this.IsEnabledMessageCompanion;
        } else {
            iHashCode = ((((((this.ColorUtilsCompanion.hashCode() * 31) + this.FlutterError) * 31) + this.IsEnabledMessage) * 31) + this.ColorUtils) * 31;
            type = this.IsEnabledMessageCompanion;
        }
        int iHashCode2 = iHashCode + type.hashCode();
        int i3 = ToggleMessage + 63;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    public final SomaAlert.Mode.Type FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        SomaAlert.Mode.Type type = this.IsEnabledMessageCompanion;
        int i5 = i3 + 17;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return type;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        if (this == p0) {
            int i5 = i3 + 101;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(p0 instanceof ActionSnack)) {
            return false;
        }
        ActionSnack actionSnack = (ActionSnack) p0;
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, actionSnack.ColorUtilsCompanion) || this.FlutterError != actionSnack.FlutterError) {
            return false;
        }
        if (this.IsEnabledMessage != actionSnack.IsEnabledMessage) {
            int i7 = WakelockPlusApi + 13;
            ToggleMessage = i7 % 128;
            return i7 % 2 == 0;
        }
        if (this.ColorUtils != actionSnack.ColorUtils) {
            return false;
        }
        if (this.IsEnabledMessageCompanion != actionSnack.IsEnabledMessageCompanion) {
            int i8 = WakelockPlusApi + 93;
            ToggleMessage = i8 % 128;
            return i8 % 2 == 0;
        }
        int i9 = ToggleMessage + 1;
        WakelockPlusApi = i9 % 128;
        if (i9 % 2 == 0) {
            return true;
        }
        throw null;
    }
}
