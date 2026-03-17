package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.FinalSnappingItem;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0018\u0010\u0004\u001a\u00020\u0007*\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/unit/Density;", "", "p0", "Landroidx/compose/foundation/gestures/snapping/FinalSnappingItem;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;F)I", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "", "IsEnabledMessage", "(Landroidx/compose/foundation/lazy/LazyListLayoutInfo;)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyListSnapLayoutInfoProviderKt {
    public static final int IsEnabledMessage(LazyListLayoutInfo lazyListLayoutInfo) {
        return lazyListLayoutInfo.getWakelockPlusApi() == Orientation.Vertical ? IntSize.IsEnabledMessageCompanion(lazyListLayoutInfo.WakelockPlusApiCompanion()) : IntSize.ColorUtilsCompanion(lazyListLayoutInfo.WakelockPlusApiCompanion());
    }

    public static final int ColorUtilsCompanion(Density density, float f) {
        if (Math.abs(f) < density.IsEnabledMessageCompanion(SnapFlingBehaviorKt.IsEnabledMessage())) {
            FinalSnappingItem.Companion companion = FinalSnappingItem.INSTANCE;
            return FinalSnappingItem.Companion.IsEnabledMessageCompanion();
        }
        if (f > 0.0f) {
            FinalSnappingItem.Companion companion2 = FinalSnappingItem.INSTANCE;
            return FinalSnappingItem.Companion.ColorUtils();
        }
        FinalSnappingItem.Companion companion3 = FinalSnappingItem.INSTANCE;
        return FinalSnappingItem.Companion.ColorUtilsCompanion();
    }
}
