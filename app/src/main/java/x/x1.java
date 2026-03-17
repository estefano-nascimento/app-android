package x;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x1 {
    public final byte[] ColorUtils;
    public final String ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public final String toString() {
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.IsEnabledMessage;
        String string = Arrays.toString(this.ColorUtils);
        String str3 = this.ColorUtilsCompanion;
        String str4 = this.FlutterError;
        StringBuilder sb = new StringBuilder("ExternalEncryptDataInput(data=");
        sb.append(str);
        sb.append(", key=");
        sb.append(str2);
        sb.append(", iv=");
        sb.append(string);
        sb.append(", alias=");
        sb.append(str3);
        sb.append(", alg=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode2 = this.IsEnabledMessage.hashCode();
        byte[] bArr = this.ColorUtils;
        int iHashCode3 = bArr == null ? 0 : Arrays.hashCode(bArr);
        String str = this.ColorUtilsCompanion;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.FlutterError;
        return ((((((iHashCode2 + (iHashCode * 31)) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, x1Var.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, x1Var.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, x1Var.ColorUtils) && Intrinsics.areEqual(this.ColorUtilsCompanion, x1Var.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, x1Var.FlutterError);
    }

    public x1(String str, String str2, byte[] bArr, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = str2;
        this.ColorUtils = bArr;
        this.ColorUtilsCompanion = str3;
        this.FlutterError = str4;
    }
}
