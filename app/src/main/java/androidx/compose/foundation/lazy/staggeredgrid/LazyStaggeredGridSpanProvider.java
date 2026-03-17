package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "", "Landroidx/compose/foundation/lazy/layout/IntervalList;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridInterval;", "p0", "<init>", "(Landroidx/compose/foundation/lazy/layout/IntervalList;)V", "", "", "FlutterError", "(I)Z", "Landroidx/compose/foundation/lazy/layout/IntervalList;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridSpanProvider {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IntervalList<LazyStaggeredGridInterval> ColorUtilsCompanion;

    public LazyStaggeredGridSpanProvider(IntervalList<LazyStaggeredGridInterval> intervalList) {
        this.ColorUtilsCompanion = intervalList;
    }

    public final boolean FlutterError(int p0) {
        if (p0 < 0 || p0 >= this.ColorUtilsCompanion.IsEnabledMessage()) {
            return false;
        }
        IntervalList.Interval<LazyStaggeredGridInterval> intervalIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
        Function1<Integer, StaggeredGridItemSpan> function1IsEnabledMessage = intervalIsEnabledMessageCompanion.ColorUtils().IsEnabledMessage();
        int colorUtils = intervalIsEnabledMessageCompanion.getColorUtils();
        if (function1IsEnabledMessage == null) {
            return false;
        }
        StaggeredGridItemSpan staggeredGridItemSpanInvoke = function1IsEnabledMessage.invoke(Integer.valueOf(p0 - colorUtils));
        StaggeredGridItemSpan.Companion companion = StaggeredGridItemSpan.INSTANCE;
        return staggeredGridItemSpanInvoke == StaggeredGridItemSpan.Companion.IsEnabledMessageCompanion();
    }
}
