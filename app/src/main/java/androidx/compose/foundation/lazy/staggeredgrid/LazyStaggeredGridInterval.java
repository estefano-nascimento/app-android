package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001R3\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u00078\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR-\u0010\u0012\u001a\u0015\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\b\u0010\u0011R-\u0010\b\u001a\u0015\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u000e\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0012\u0010\u0011R-\u0010\u0014\u001a\u0015\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\f\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridInterval;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent$Interval;", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function4;", "ColorUtils", "()Lkotlin/jvm/functions/Function4;", "FlutterError", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "IsEnabledMessage", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridInterval implements LazyLayoutIntervalContent.Interval {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function4<LazyStaggeredGridItemScope, Integer, Composer, Integer, Unit> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<Integer, Object> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<Integer, StaggeredGridItemSpan> ColorUtilsCompanion;
    private final Function1<Integer, Object> IsEnabledMessageCompanion;

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval
    public final Function1<Integer, Object> FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    public final Function1<Integer, StaggeredGridItemSpan> IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval
    public final Function1<Integer, Object> ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    public final Function4<LazyStaggeredGridItemScope, Integer, Composer, Integer, Unit> ColorUtils() {
        return this.FlutterError;
    }
}
