package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 {
    public final String IsEnabledMessageCompanion;

    public final String toString() {
        String str = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("CompressDataInput(data=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q0) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((q0) obj).IsEnabledMessageCompanion);
    }

    public q0(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
    }
}
