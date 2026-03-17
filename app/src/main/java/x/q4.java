package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q4 {
    public final String ColorUtils;
    public final String ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;
    public final String ToggleMessage;

    public final String toString() {
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.FlutterError;
        String str3 = this.IsEnabledMessage;
        String str4 = this.ColorUtils;
        String str5 = this.ColorUtilsCompanion;
        String str6 = this.ToggleMessage;
        StringBuilder sb = new StringBuilder("SendCollectDataInput(iv=");
        sb.append(str);
        sb.append(", data=");
        sb.append(str2);
        sb.append(", fingerPrintSessionId=");
        sb.append(str3);
        sb.append(", alg=");
        sb.append(str4);
        sb.append(", token=");
        sb.append(str5);
        sb.append(", version=");
        sb.append(str6);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.IsEnabledMessageCompanion;
        int iHashCode = str == null ? 0 : str.hashCode();
        int iHashCode2 = this.FlutterError.hashCode();
        int iHashCode3 = this.IsEnabledMessage.hashCode();
        return this.ToggleMessage.hashCode() + ((this.ColorUtilsCompanion.hashCode() + ((this.ColorUtils.hashCode() + ((iHashCode3 + ((iHashCode2 + (iHashCode * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) obj;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, q4Var.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, q4Var.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, q4Var.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, q4Var.ColorUtils) && Intrinsics.areEqual(this.ColorUtilsCompanion, q4Var.ColorUtilsCompanion) && Intrinsics.areEqual(this.ToggleMessage, q4Var.ToggleMessage);
    }

    public q4(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter("2.0.40", "");
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = str2;
        this.IsEnabledMessage = str3;
        this.ColorUtils = str4;
        this.ColorUtilsCompanion = str5;
        this.ToggleMessage = "2.0.40";
    }
}
