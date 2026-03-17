package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 {
    public final String IsEnabledMessage;

    public final String toString() {
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("CollectDataOutput(data=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && Intrinsics.areEqual(this.IsEnabledMessage, ((k0) obj).IsEnabledMessage);
    }

    public k0(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
    }
}
