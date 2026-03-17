package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s1 {
    public final String FlutterError;
    public final String IsEnabledMessage;
    public String IsEnabledMessageCompanion;

    public final String toString() {
        String str = this.IsEnabledMessage;
        String str2 = this.FlutterError;
        String str3 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("EncryptDataOutput(iv=");
        sb.append(str);
        sb.append(", data=");
        sb.append(str2);
        sb.append(", alg=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.IsEnabledMessage;
        return this.IsEnabledMessageCompanion.hashCode() + ((this.FlutterError.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return Intrinsics.areEqual(this.IsEnabledMessage, s1Var.IsEnabledMessage) && Intrinsics.areEqual(this.FlutterError, s1Var.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, s1Var.IsEnabledMessageCompanion);
    }

    public s1(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.IsEnabledMessage = str;
        this.FlutterError = str2;
        this.IsEnabledMessageCompanion = str3;
    }
}
