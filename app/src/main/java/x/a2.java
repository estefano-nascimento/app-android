package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a2 {
    public final String ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public final String toString() {
        String str = this.ColorUtilsCompanion;
        String str2 = this.IsEnabledMessage;
        String str3 = this.FlutterError;
        String str4 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("ExternalHmacDataInput(data=");
        sb.append(str);
        sb.append(", key=");
        sb.append(str2);
        sb.append(", alias=");
        sb.append(str3);
        sb.append(", size=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int iHashCode2 = this.IsEnabledMessage.hashCode();
        String str = this.FlutterError;
        return this.IsEnabledMessageCompanion.hashCode() + ((((iHashCode2 + (iHashCode * 31)) * 31) + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) obj;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, a2Var.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, a2Var.IsEnabledMessage) && Intrinsics.areEqual(this.FlutterError, a2Var.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, a2Var.IsEnabledMessageCompanion);
    }

    public a2(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = str2;
        this.FlutterError = str3;
        this.IsEnabledMessageCompanion = str4;
    }
}
