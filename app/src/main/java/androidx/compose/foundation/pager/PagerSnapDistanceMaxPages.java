package androidx.compose.foundation.pager;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/pager/PagerSnapDistanceMaxPages;", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "", "p0", "<init>", "(I)V", "p1", "", "p2", "p3", "p4", "FlutterError", "(II)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "IsEnabledMessageCompanion", "I", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PagerSnapDistanceMaxPages implements PagerSnapDistance {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils = 1;

    public PagerSnapDistanceMaxPages(int i) {
    }

    @Override // androidx.compose.foundation.pager.PagerSnapDistance
    public final int FlutterError(int i, int i2) {
        int i3 = this.ColorUtils;
        return RangesKt.coerceIn(i2, i - i3, i + i3);
    }

    public final boolean equals(Object p0) {
        return (p0 instanceof PagerSnapDistanceMaxPages) && this.ColorUtils == ((PagerSnapDistanceMaxPages) p0).ColorUtils;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }
}
