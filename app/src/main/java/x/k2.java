package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k2 {
    public final String ColorUtilsCompanion;
    public final String FlutterError;

    public final String toString() {
        String str = this.ColorUtilsCompanion;
        String str2 = this.FlutterError;
        StringBuilder sb = new StringBuilder("HMACModel(output=");
        sb.append(str);
        sb.append(", size=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return this.FlutterError.hashCode() + (this.ColorUtilsCompanion.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) obj;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, k2Var.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, k2Var.FlutterError);
    }

    public k2(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtilsCompanion = str;
        this.FlutterError = str2;
    }
}
