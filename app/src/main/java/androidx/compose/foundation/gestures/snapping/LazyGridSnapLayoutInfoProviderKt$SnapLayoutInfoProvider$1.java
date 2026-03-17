package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.SplineBasedDecayKt;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\n\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1;", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "", "IsEnabledMessageCompanion", "()F", "p0", "IsEnabledMessage", "(F)F", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1 implements SnapLayoutInfoProvider {
    final /* synthetic */ LazyGridState ColorUtilsCompanion;
    final /* synthetic */ SnapPositionInLayout IsEnabledMessageCompanion;

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float ColorUtilsCompanion(float p0) {
        List<LazyGridItemInfo> listWakelockPlusApi = this.ColorUtilsCompanion.IsEnabledMessage.getIsEnabledMessage().WakelockPlusApi();
        SnapPositionInLayout snapPositionInLayout = this.IsEnabledMessageCompanion;
        int size = listWakelockPlusApi.size();
        float f = Float.NEGATIVE_INFINITY;
        float f2 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            LazyGridItemInfo lazyGridItemInfo = listWakelockPlusApi.get(i);
            float fIsEnabledMessage = SnapPositionInLayoutKt.IsEnabledMessage(LazyGridSnapLayoutInfoProviderKt.ColorUtilsCompanion(this.ColorUtilsCompanion.IsEnabledMessage.getIsEnabledMessage()), this.ColorUtilsCompanion.IsEnabledMessage.getIsEnabledMessage().IsEnabledMessageCompanion(), this.ColorUtilsCompanion.IsEnabledMessage.getIsEnabledMessage().getColorUtilsCompanion(), LazyGridSnapLayoutInfoProviderKt.ColorUtilsCompanion(lazyGridItemInfo, this.ColorUtilsCompanion.IsEnabledMessage.getIsEnabledMessage().getWakelockPlusApi()), LazyGridSnapLayoutInfoProviderKt.FlutterError(lazyGridItemInfo, this.ColorUtilsCompanion.IsEnabledMessage.getIsEnabledMessage().getWakelockPlusApi()), lazyGridItemInfo.getICustomTabsCallback(), snapPositionInLayout);
            if (fIsEnabledMessage <= 0.0f && fIsEnabledMessage > f) {
                f = fIsEnabledMessage;
            }
            if (fIsEnabledMessage >= 0.0f && fIsEnabledMessage < f2) {
                f2 = fIsEnabledMessage;
            }
        }
        return SnapFlingBehaviorKt.IsEnabledMessageCompanion(LazyListSnapLayoutInfoProviderKt.ColorUtilsCompanion(this.ColorUtilsCompanion.ColorUtilsCompanion, p0), f, f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float IsEnabledMessageCompanion() {
        /*
            r10 = this;
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = r10.ColorUtilsCompanion
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r0 = r0.IsEnabledMessage
            java.lang.Object r0 = r0.getIsEnabledMessage()
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r0 = (androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo) r0
            java.util.List r0 = r0.WakelockPlusApi()
            androidx.compose.foundation.lazy.grid.LazyGridState r1 = r10.ColorUtilsCompanion
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r0.size()
            r2.<init>(r3)
            int r3 = r0.size()
            r4 = 0
            r5 = r4
        L1f:
            if (r5 >= r3) goto L4e
            java.lang.Object r6 = r0.get(r5)
            r7 = r6
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r7 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r7
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r8 = r1.IsEnabledMessage
            java.lang.Object r8 = r8.getIsEnabledMessage()
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r8 = (androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo) r8
            androidx.compose.foundation.gestures.Orientation r8 = r8.getWakelockPlusApi()
            androidx.compose.foundation.gestures.Orientation r9 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r8 != r9) goto L3f
            int r7 = r7.getWakelockPlusApiCompanioncodec2()
            if (r7 != 0) goto L4b
            goto L45
        L3f:
            int r7 = r7.getIsEnabledMessageCompanion()
            if (r7 != 0) goto L4b
        L45:
            r7 = r2
            java.util.Collection r7 = (java.util.Collection) r7
            r7.add(r6)
        L4b:
            int r5 = r5 + 1
            goto L1f
        L4e:
            java.util.List r2 = (java.util.List) r2
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto La7
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = r10.ColorUtilsCompanion
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r0 = r0.IsEnabledMessage
            java.lang.Object r0 = r0.getIsEnabledMessage()
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r0 = (androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo) r0
            androidx.compose.foundation.gestures.Orientation r0 = r0.getWakelockPlusApi()
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r1) goto L86
            int r0 = r2.size()
            r1 = r4
        L72:
            if (r1 >= r0) goto L9f
            java.lang.Object r3 = r2.get(r1)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r3 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r3
            long r5 = r3.getICustomTabsCallbackStub()
            int r3 = androidx.compose.ui.unit.IntSize.IsEnabledMessageCompanion(r5)
            int r4 = r4 + r3
            int r1 = r1 + 1
            goto L72
        L86:
            int r0 = r2.size()
            r1 = r4
        L8b:
            if (r1 >= r0) goto L9f
            java.lang.Object r3 = r2.get(r1)
            androidx.compose.foundation.lazy.grid.LazyGridItemInfo r3 = (androidx.compose.foundation.lazy.grid.LazyGridItemInfo) r3
            long r5 = r3.getICustomTabsCallbackStub()
            int r3 = androidx.compose.ui.unit.IntSize.ColorUtilsCompanion(r5)
            int r4 = r4 + r3
            int r1 = r1 + 1
            goto L8b
        L9f:
            float r0 = (float) r4
            int r1 = r2.size()
            float r1 = (float) r1
            float r0 = r0 / r1
            goto La8
        La7:
            r0 = 0
        La8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1.IsEnabledMessageCompanion():float");
    }

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float IsEnabledMessage(float p0) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast((((float) Math.floor(Math.abs(Math.abs(DecayAnimationSpecKt.IsEnabledMessage(SplineBasedDecayKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion.ColorUtilsCompanion), p0))) / IsEnabledMessageCompanion())) * IsEnabledMessageCompanion()) - IsEnabledMessageCompanion(), 0.0f);
        return fCoerceAtLeast == 0.0f ? fCoerceAtLeast : fCoerceAtLeast * Math.signum(p0);
    }
}
