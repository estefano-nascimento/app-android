package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.SplineBasedDecayKt;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1;", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "", "ColorUtilsCompanion", "()F", "p0", "IsEnabledMessage", "(F)F"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1 implements SnapLayoutInfoProvider {
    final /* synthetic */ SnapPositionInLayout ColorUtilsCompanion;
    final /* synthetic */ LazyListState FlutterError;

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float ColorUtilsCompanion(float p0) {
        List<LazyListItemInfo> listToggleMessage = this.FlutterError.Messages_gKt.getIsEnabledMessage().ToggleMessage();
        SnapPositionInLayout snapPositionInLayout = this.ColorUtilsCompanion;
        int size = listToggleMessage.size();
        float f = Float.NEGATIVE_INFINITY;
        float f2 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            LazyListItemInfo lazyListItemInfo = listToggleMessage.get(i);
            float fIsEnabledMessage = SnapPositionInLayoutKt.IsEnabledMessage(LazyListSnapLayoutInfoProviderKt.IsEnabledMessage(this.FlutterError.Messages_gKt.getIsEnabledMessage()), this.FlutterError.Messages_gKt.getIsEnabledMessage().ColorUtilsCompanion(), this.FlutterError.Messages_gKt.getIsEnabledMessage().getColorUtilsCompanion(), lazyListItemInfo.getCoroutineDebuggingKt(), lazyListItemInfo.getWakelockPlusApiCompanioncodec2(), lazyListItemInfo.getWakelockPlusApi(), snapPositionInLayout);
            if (fIsEnabledMessage <= 0.0f && fIsEnabledMessage > f) {
                f = fIsEnabledMessage;
            }
            if (fIsEnabledMessage >= 0.0f && fIsEnabledMessage < f2) {
                f2 = fIsEnabledMessage;
            }
        }
        return SnapFlingBehaviorKt.IsEnabledMessageCompanion(LazyListSnapLayoutInfoProviderKt.ColorUtilsCompanion(this.FlutterError.ColorUtils, p0), f, f2);
    }

    private float ColorUtilsCompanion() {
        LazyListMeasureResult isEnabledMessage = this.FlutterError.Messages_gKt.getIsEnabledMessage();
        if (!(!isEnabledMessage.ToggleMessage().isEmpty())) {
            return 0.0f;
        }
        List<LazyListItemInfo> listToggleMessage = isEnabledMessage.ToggleMessage();
        int size = listToggleMessage.size();
        int coroutineDebuggingKt = 0;
        for (int i = 0; i < size; i++) {
            coroutineDebuggingKt += listToggleMessage.get(i).getCoroutineDebuggingKt();
        }
        return coroutineDebuggingKt / isEnabledMessage.ToggleMessage().size();
    }

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float IsEnabledMessage(float p0) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast((((float) Math.floor(Math.abs(Math.abs(DecayAnimationSpecKt.IsEnabledMessage(SplineBasedDecayKt.IsEnabledMessageCompanion(this.FlutterError.ColorUtils), p0))) / ColorUtilsCompanion())) * ColorUtilsCompanion()) - ColorUtilsCompanion(), 0.0f);
        return fCoerceAtLeast == 0.0f ? fCoerceAtLeast : fCoerceAtLeast * Math.signum(p0);
    }
}
