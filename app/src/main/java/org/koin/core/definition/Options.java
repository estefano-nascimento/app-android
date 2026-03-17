package org.koin.core.definition;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010"}, d2 = {"Lorg/koin/core/definition/Options;", "", "", "p0", "p1", "<init>", "(ZZ)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Z", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 2, 0})
public final /* data */ class Options {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean IsEnabledMessage;
    public boolean ColorUtilsCompanion;

    public Options(boolean z, boolean z2) {
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessage = z2;
    }

    public /* synthetic */ Options(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Options(ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final int hashCode() {
        boolean z = this.ColorUtilsCompanion;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        boolean z2 = this.IsEnabledMessage;
        return (r0 * 31) + (z2 ? 1 : z2);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Options)) {
            return false;
        }
        Options options = (Options) p0;
        return this.ColorUtilsCompanion == options.ColorUtilsCompanion && this.IsEnabledMessage == options.IsEnabledMessage;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Options() {
        boolean z = false;
        this(z, z, 3, null);
    }
}
