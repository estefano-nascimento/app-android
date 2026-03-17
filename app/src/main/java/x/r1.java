package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r1 {
    public final String ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public final String toString() {
        String str = this.IsEnabledMessage;
        String str2 = this.FlutterError;
        String str3 = this.IsEnabledMessageCompanion;
        String str4 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("EncryptDataInput(ial=");
        sb.append(str);
        sb.append(", ik=");
        sb.append(str2);
        sb.append(", data=");
        sb.append(str3);
        sb.append(", alg=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.IsEnabledMessage;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.FlutterError;
        return this.ColorUtilsCompanion.hashCode() + ((this.IsEnabledMessageCompanion.hashCode() + (((iHashCode * 31) + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return Intrinsics.areEqual(this.IsEnabledMessage, r1Var.IsEnabledMessage) && Intrinsics.areEqual(this.FlutterError, r1Var.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, r1Var.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, r1Var.ColorUtilsCompanion);
    }

    public r1(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.IsEnabledMessage = str;
        this.FlutterError = str2;
        this.IsEnabledMessageCompanion = str3;
        this.ColorUtilsCompanion = str4;
    }
}
