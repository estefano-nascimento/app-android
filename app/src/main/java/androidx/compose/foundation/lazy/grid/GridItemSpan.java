package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\u0088\u0001\f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "", "", "p0", "ColorUtilsCompanion", "(J)J", "", "IsEnabledMessageCompanion", "(J)I", "IsEnabledMessage", "J", "ColorUtils", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class GridItemSpan {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final long ColorUtils;

    public static long ColorUtilsCompanion(long j) {
        return j;
    }

    public static final int IsEnabledMessageCompanion(long j) {
        return (int) j;
    }

    private /* synthetic */ GridItemSpan(long j) {
        this.ColorUtils = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GridItemSpan) && this.ColorUtils == ((GridItemSpan) obj).ColorUtils;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public final String toString() {
        long j = this.ColorUtils;
        StringBuilder sb = new StringBuilder("GridItemSpan(packedValue=");
        sb.append(j);
        sb.append(')');
        return sb.toString();
    }

    public static final /* synthetic */ GridItemSpan FlutterError(long j) {
        return new GridItemSpan(j);
    }
}
