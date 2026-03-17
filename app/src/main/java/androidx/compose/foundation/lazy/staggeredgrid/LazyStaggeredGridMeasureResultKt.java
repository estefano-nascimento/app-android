package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u000b\u001a\u00020\u00068\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "", "p0", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemInfo;", "ColorUtilsCompanion", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemInfo;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "ColorUtils", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "IsEnabledMessage", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasureResultKt {
    private static final LazyStaggeredGridMeasureResult ColorUtils;

    public static final LazyStaggeredGridItemInfo ColorUtilsCompanion(LazyStaggeredGridLayoutInfo lazyStaggeredGridLayoutInfo, final int i) {
        if (lazyStaggeredGridLayoutInfo.ColorUtilsCompanion().isEmpty()) {
            return null;
        }
        int wakelockPlusApiCompanion = ((LazyStaggeredGridItemInfo) CollectionsKt.first((List) lazyStaggeredGridLayoutInfo.ColorUtilsCompanion())).getWakelockPlusApiCompanion();
        if (i > ((LazyStaggeredGridItemInfo) CollectionsKt.last((List) lazyStaggeredGridLayoutInfo.ColorUtilsCompanion())).getWakelockPlusApiCompanion() || wakelockPlusApiCompanion > i) {
            return null;
        }
        return (LazyStaggeredGridItemInfo) CollectionsKt.getOrNull(lazyStaggeredGridLayoutInfo.ColorUtilsCompanion(), CollectionsKt.binarySearch$default(lazyStaggeredGridLayoutInfo.ColorUtilsCompanion(), 0, 0, new Function1<LazyStaggeredGridItemInfo, Integer>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt$findVisibleItem$index$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo) {
                return Integer.valueOf(lazyStaggeredGridItemInfo.getWakelockPlusApiCompanion() - i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, 3, (Object) null));
    }

    static {
        MeasureResult measureResult = new MeasureResult() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt$EmptyLazyStaggeredGridLayoutInfo$1

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final int ColorUtilsCompanion;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final Map<AlignmentLine, Integer> IsEnabledMessageCompanion = MapsKt.emptyMap();

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final int IsEnabledMessage;

            @Override // androidx.compose.ui.layout.MeasureResult
            public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
            public final int getColorUtilsCompanion() {
                return this.ColorUtilsCompanion;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
            public final int getIsEnabledMessage() {
                return this.IsEnabledMessage;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            public final Map<AlignmentLine, Integer> Messages_gKt() {
                return this.IsEnabledMessageCompanion;
            }
        };
        List listEmptyList = CollectionsKt.emptyList();
        IntSize.Companion companion = IntSize.INSTANCE;
        ColorUtils = new LazyStaggeredGridMeasureResult(new int[0], new int[0], 0.0f, measureResult, false, false, false, 0, listEmptyList, IntSize.Companion.IsEnabledMessage(), 0, 0, 0, 0, 0, null);
    }

    public static final LazyStaggeredGridMeasureResult IsEnabledMessage() {
        return ColorUtils;
    }
}
