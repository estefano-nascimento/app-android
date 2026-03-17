package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b2 extends w4 {
    public final String FlutterError;
    public final String IsEnabledMessage;

    public final String toString() {
        String str = this.FlutterError;
        String str2 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("ExternalHmacDataOutput(data=");
        sb.append(str);
        sb.append(", size=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return this.IsEnabledMessage.hashCode() + (this.FlutterError.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return Intrinsics.areEqual(this.FlutterError, b2Var.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, b2Var.IsEnabledMessage);
    }

    public b2(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.FlutterError = str;
        this.IsEnabledMessage = str2;
    }
}
