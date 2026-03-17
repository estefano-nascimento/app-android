package x;

import br.com.xpinc.xmd.common.external.ExtraParam;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 {
    public final ExtraParam ColorUtilsCompanion;
    public final boolean FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ExtraParam extraParam = this.ColorUtilsCompanion;
        int iHashCode = extraParam == null ? 0 : extraParam.IsEnabledMessageCompanion.hashCode();
        boolean z = this.FlutterError;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return (iHashCode * 31) + r1;
    }

    public final String toString() {
        ExtraParam extraParam = this.ColorUtilsCompanion;
        boolean z = this.FlutterError;
        StringBuilder sb = new StringBuilder("CollectDataInput(value=");
        sb.append(extraParam);
        sb.append(", sendData=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, j0Var.ColorUtilsCompanion) && this.FlutterError == j0Var.FlutterError;
    }

    public j0(ExtraParam extraParam, boolean z) {
        this.ColorUtilsCompanion = extraParam;
        this.FlutterError = z;
    }
}
