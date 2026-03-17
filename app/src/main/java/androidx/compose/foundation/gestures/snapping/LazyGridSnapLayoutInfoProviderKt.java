package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\"\u0018\u0010\u0006\u001a\u00020\u0003*\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridItemInfo;", "Landroidx/compose/foundation/gestures/Orientation;", "p0", "", "FlutterError", "(Landroidx/compose/foundation/lazy/grid/LazyGridItemInfo;Landroidx/compose/foundation/gestures/Orientation;)I", "ColorUtilsCompanion", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "(Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyGridSnapLayoutInfoProviderKt {
    public static final int ColorUtilsCompanion(LazyGridLayoutInfo lazyGridLayoutInfo) {
        if (lazyGridLayoutInfo.ColorUtils() == Orientation.Vertical) {
            return IntSize.IsEnabledMessageCompanion(lazyGridLayoutInfo.ToggleMessageCompanion());
        }
        return IntSize.ColorUtilsCompanion(lazyGridLayoutInfo.ToggleMessageCompanion());
    }

    public static final int ColorUtilsCompanion(LazyGridItemInfo lazyGridItemInfo, Orientation orientation) {
        if (orientation == Orientation.Vertical) {
            return IntSize.IsEnabledMessageCompanion(lazyGridItemInfo.ColorUtils());
        }
        return IntSize.ColorUtilsCompanion(lazyGridItemInfo.ColorUtils());
    }

    public static final int FlutterError(LazyGridItemInfo lazyGridItemInfo, Orientation orientation) {
        if (orientation == Orientation.Vertical) {
            return IntOffset.ToggleMessageCompanion(lazyGridItemInfo.FlutterError());
        }
        return IntOffset.ColorUtilsCompanion(lazyGridItemInfo.FlutterError());
    }
}
