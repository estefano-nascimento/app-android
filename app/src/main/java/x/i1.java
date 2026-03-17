package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i1 {
    public final String ColorUtils;
    public final String ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public final String toString() {
        String str = this.FlutterError;
        String str2 = this.ColorUtils;
        String str3 = this.IsEnabledMessage;
        String str4 = this.ColorUtilsCompanion;
        String str5 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("DecryptDataInput(data=");
        sb.append(str);
        sb.append(", k=");
        sb.append(str2);
        sb.append(", iv=");
        sb.append(str3);
        sb.append(", alias=");
        sb.append(str4);
        sb.append(", alg=");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        int iHashCode2 = this.ColorUtils.hashCode();
        int iHashCode3 = this.IsEnabledMessage.hashCode();
        String str = this.ColorUtilsCompanion;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.IsEnabledMessageCompanion;
        return ((((iHashCode3 + ((iHashCode2 + (iHashCode * 31)) * 31)) * 31) + iHashCode4) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return Intrinsics.areEqual(this.FlutterError, i1Var.FlutterError) && Intrinsics.areEqual(this.ColorUtils, i1Var.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessage, i1Var.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, i1Var.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, i1Var.IsEnabledMessageCompanion);
    }

    public i1(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.FlutterError = str;
        this.ColorUtils = str2;
        this.IsEnabledMessage = str3;
        this.ColorUtilsCompanion = str4;
        this.IsEnabledMessageCompanion = str5;
    }
}
