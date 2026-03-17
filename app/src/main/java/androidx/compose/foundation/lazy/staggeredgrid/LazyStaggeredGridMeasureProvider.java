package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import io.flutter.embedding.android.KeyboardMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJG\u0010\u000e\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&¢\u0006\u0004\b\u000e\u0010\u0015J \u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "", "", "p0", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "p1", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "p2", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "p3", "<init>", "(ZLandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;)V", "", "Landroidx/compose/ui/unit/Constraints;", "ColorUtilsCompanion", "(II)J", "p4", "", "Landroidx/compose/ui/layout/Placeable;", "p5", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "(IIILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "ColorUtils", "(IJ)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "FlutterError", "Z", "IsEnabledMessage", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LazyStaggeredGridMeasureProvider {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LazyStaggeredGridSlots ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final LazyStaggeredGridItemProvider ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LazyLayoutMeasureScope FlutterError;

    public abstract LazyStaggeredGridMeasuredItem ColorUtilsCompanion(int p0, int p1, int p2, Object p3, Object p4, List<? extends Placeable> p5);

    public LazyStaggeredGridMeasureProvider(boolean z, LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, LazyLayoutMeasureScope lazyLayoutMeasureScope, LazyStaggeredGridSlots lazyStaggeredGridSlots) {
        this.IsEnabledMessage = z;
        this.ColorUtils = lazyStaggeredGridItemProvider;
        this.FlutterError = lazyLayoutMeasureScope;
        this.ColorUtilsCompanion = lazyStaggeredGridSlots;
    }

    private final long ColorUtilsCompanion(int p0, int p1) {
        int i;
        if (p1 == 1) {
            i = this.ColorUtilsCompanion.getFlutterError()[p0];
        } else {
            int i2 = this.ColorUtilsCompanion.getIsEnabledMessage()[p0];
            int i3 = (p0 + p1) - 1;
            i = (this.ColorUtilsCompanion.getIsEnabledMessage()[i3] + this.ColorUtilsCompanion.getFlutterError()[i3]) - i2;
        }
        if (this.IsEnabledMessage) {
            return Constraints.FlutterError.IsEnabledMessageCompanion(i);
        }
        return Constraints.FlutterError.IsEnabledMessage(i);
    }

    public final LazyStaggeredGridMeasuredItem ColorUtils(int p0, long p1) {
        Object objColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(p0);
        Object objIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(p0);
        int length = this.ColorUtilsCompanion.getFlutterError().length;
        int i = (int) (p1 >> 32);
        int iCoerceAtMost = RangesKt.coerceAtMost(i, length - 1);
        int iCoerceAtMost2 = RangesKt.coerceAtMost(((int) (p1 & KeyboardMap.kValueMask)) - i, length - iCoerceAtMost);
        return ColorUtilsCompanion(p0, iCoerceAtMost, iCoerceAtMost2, objColorUtilsCompanion, objIsEnabledMessageCompanion, this.FlutterError.ColorUtils(p0, ColorUtilsCompanion(iCoerceAtMost, iCoerceAtMost2)));
    }
}
