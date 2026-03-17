package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 {
    public final String IsEnabledMessageCompanion;

    public final String toString() {
        String str = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("CompressDataOutput(data=");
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
        return (obj instanceof r0) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((r0) obj).IsEnabledMessageCompanion);
    }

    public r0(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
    }
}
