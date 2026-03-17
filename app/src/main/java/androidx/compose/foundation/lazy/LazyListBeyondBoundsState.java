package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import androidx.compose.ui.layout.Remeasurement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\t\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u000b\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListBeyondBoundsState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "Landroidx/compose/foundation/lazy/LazyListState;", "p0", "", "p1", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;I)V", "", "IsEnabledMessage", "()V", "IsEnabledMessageCompanion", "I", "()I", "ColorUtilsCompanion", "", "ColorUtils", "()Z", "FlutterError", "Landroidx/compose/foundation/lazy/LazyListState;", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyListBeyondBoundsState implements LazyLayoutBeyondBoundsState {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LazyListState WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public LazyListBeyondBoundsState(LazyListState lazyListState, int i) {
        this.WakelockPlusApi = lazyListState;
        this.IsEnabledMessage = i;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int ColorUtilsCompanion() {
        return this.WakelockPlusApi.Messages_gKt.getIsEnabledMessage().getWakelockPlusApiCodec();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final boolean ColorUtils() {
        return !this.WakelockPlusApi.Messages_gKt.getIsEnabledMessage().ToggleMessage().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int IsEnabledMessageCompanion() {
        return Math.max(0, this.WakelockPlusApi.WakelockPlusApiCodec.ColorUtilsCompanion() - this.IsEnabledMessage);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final int FlutterError() {
        return Math.min(this.WakelockPlusApi.Messages_gKt.getIsEnabledMessage().getWakelockPlusApiCodec() - 1, ((LazyListItemInfo) CollectionsKt.last((List) this.WakelockPlusApi.Messages_gKt.getIsEnabledMessage().ToggleMessage())).getWakelockPlusApi() + this.IsEnabledMessage);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState
    public final void IsEnabledMessage() {
        Remeasurement remeasurement = this.WakelockPlusApi.ArtificialStackFrames;
        if (remeasurement != null) {
            remeasurement.ToggleMessage();
        }
    }
}
