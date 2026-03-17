package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import androidx.compose.ui.layout.Remeasurement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridBeyondBoundsState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "p0", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)V", "", "IsEnabledMessage", "()V", "", "IsEnabledMessageCompanion", "()I", "", "ColorUtils", "()Z", "ColorUtilsCompanion", "FlutterError", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridBeyondBoundsState implements LazyLayoutBeyondBoundsState {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LazyStaggeredGridState ColorUtils;

    public LazyStaggeredGridBeyondBoundsState(LazyStaggeredGridState lazyStaggeredGridState) {
        this.ColorUtils = lazyStaggeredGridState;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int ColorUtilsCompanion() {
        return this.ColorUtils.FlutterError.getIsEnabledMessage().getWakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final boolean ColorUtils() {
        return !this.ColorUtils.FlutterError.getIsEnabledMessage().ColorUtilsCompanion().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtils.WakelockPlusApi.ColorUtilsCompanion();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int FlutterError() {
        return ((LazyStaggeredGridItemInfo) CollectionsKt.last((List) this.ColorUtils.FlutterError.getIsEnabledMessage().ColorUtilsCompanion())).getWakelockPlusApiCompanion();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final void IsEnabledMessage() {
        Remeasurement remeasurement = this.ColorUtils.WakelockPlusApiCompanion;
        if (remeasurement != null) {
            remeasurement.ToggleMessage();
        }
    }
}
