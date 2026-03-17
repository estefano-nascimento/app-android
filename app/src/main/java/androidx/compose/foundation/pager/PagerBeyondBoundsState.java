package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import androidx.compose.ui.layout.Remeasurement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0014\u0010\t\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013"}, d2 = {"Landroidx/compose/foundation/pager/PagerBeyondBoundsState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "Landroidx/compose/foundation/pager/PagerState;", "p0", "", "p1", "<init>", "(Landroidx/compose/foundation/pager/PagerState;I)V", "", "IsEnabledMessage", "()V", "ColorUtils", "I", "IsEnabledMessageCompanion", "()I", "FlutterError", "", "()Z", "ColorUtilsCompanion", "Landroidx/compose/foundation/pager/PagerState;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PagerBeyondBoundsState implements LazyLayoutBeyondBoundsState {
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PagerState Messages_gKt;

    public PagerBeyondBoundsState(PagerState pagerState, int i) {
        this.Messages_gKt = pagerState;
        this.ColorUtils = i;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final void IsEnabledMessage() {
        Remeasurement remeasurementWakelockPlusApiCompanioncodec2 = this.Messages_gKt.WakelockPlusApiCompanioncodec2();
        if (remeasurementWakelockPlusApiCompanioncodec2 != null) {
            remeasurementWakelockPlusApiCompanioncodec2.ToggleMessage();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int ColorUtilsCompanion() {
        return this.Messages_gKt.ToggleMessageCompanion();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final boolean ColorUtils() {
        return !this.Messages_gKt.WakelockPlusApi.getIsEnabledMessage().WakelockPlusApi().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int FlutterError() {
        return Math.min(this.Messages_gKt.ToggleMessageCompanion() - 1, ((PageInfo) CollectionsKt.last((List) this.Messages_gKt.WakelockPlusApi.getIsEnabledMessage().WakelockPlusApi())).getIsEnabledMessage() + this.ColorUtils);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int IsEnabledMessageCompanion() {
        return Math.max(0, this.Messages_gKt.ColorUtils - this.ColorUtils);
    }
}
