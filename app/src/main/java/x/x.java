package x;

import com.google.gson.annotations.SerializedName;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes6.dex */
public final class x {

    @SerializedName("lbtas")
    public final long ColorUtils;

    @SerializedName("tsas")
    public final long IsEnabledMessageCompanion;

    public final String toString() {
        long j = this.IsEnabledMessageCompanion;
        long j2 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("CdnData(tsas=");
        sb.append(j);
        sb.append(", lbtas=");
        sb.append(j2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils) + (UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion) * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.IsEnabledMessageCompanion == xVar.IsEnabledMessageCompanion && this.ColorUtils == xVar.ColorUtils;
    }

    public x(long j, long j2) {
        this.IsEnabledMessageCompanion = j;
        this.ColorUtils = j2;
    }
}
