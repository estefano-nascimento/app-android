package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j1 {
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public final String toString() {
        String str = this.FlutterError;
        String str2 = this.IsEnabledMessageCompanion;
        String str3 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("DecryptDataOutput(iv=");
        sb.append(str);
        sb.append(", data=");
        sb.append(str2);
        sb.append(", alg=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.FlutterError;
        return this.IsEnabledMessage.hashCode() + ((this.IsEnabledMessageCompanion.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return Intrinsics.areEqual(this.FlutterError, j1Var.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, j1Var.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, j1Var.IsEnabledMessage);
    }

    public j1(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = str2;
        this.IsEnabledMessage = str3;
    }
}
