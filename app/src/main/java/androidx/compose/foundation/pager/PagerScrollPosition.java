package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR+\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@CX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b\f\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u000e\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001f"}, d2 = {"Landroidx/compose/foundation/pager/PagerScrollPosition;", "", "", "p0", "", "p1", "Landroidx/compose/foundation/pager/PagerState;", "p2", "<init>", "(IFLandroidx/compose/foundation/pager/PagerState;)V", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "", "FlutterError", "(Landroidx/compose/foundation/pager/PagerMeasureResult;)V", "IsEnabledMessage", "Landroidx/compose/runtime/MutableIntState;", "IsEnabledMessageCompanion", "()I", "ColorUtils", "(I)V", "Landroidx/compose/runtime/MutableFloatState;", "()F", "(F)V", "", "WakelockPlusApi", "Z", "Ljava/lang/Object;", "ColorUtilsCompanion", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/foundation/pager/PagerState;", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PagerScrollPosition {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableFloatState FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final PagerState WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final LazyLayoutNearestRangeState IsEnabledMessageCompanion;
    private final MutableIntState IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Object ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean ColorUtils;

    public PagerScrollPosition(int i, float f, PagerState pagerState) {
        this.WakelockPlusApiCompanion = pagerState;
        this.IsEnabledMessage = SnapshotIntStateKt.ColorUtils(i);
        this.FlutterError = PrimitiveSnapshotStateKt.ColorUtils(f);
        this.IsEnabledMessageCompanion = new LazyLayoutNearestRangeState(i, 30, 100);
    }

    public final int IsEnabledMessageCompanion() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    public final float ColorUtils() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    public final void FlutterError(PagerMeasureResult p0) {
        MeasuredPage toggleMessage = p0.getToggleMessage();
        this.ColorUtilsCompanion = toggleMessage != null ? toggleMessage.getColorUtils() : null;
        if (this.ColorUtils || (!p0.WakelockPlusApi().isEmpty())) {
            this.ColorUtils = true;
            MeasuredPage toggleMessage2 = p0.getToggleMessage();
            int isEnabledMessage = toggleMessage2 != null ? toggleMessage2.getIsEnabledMessage() : 0;
            float f = p0.WakelockPlusApiCompanion;
            ColorUtils(isEnabledMessage);
            this.IsEnabledMessageCompanion.IsEnabledMessage(isEnabledMessage);
            if (Math.abs(f) == 0.0f) {
                f = 0.0f;
            }
            FlutterError(f);
        }
    }

    final void ColorUtils(int i) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(i);
    }

    final void FlutterError(float f) {
        this.FlutterError.IsEnabledMessage(f);
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final LazyLayoutNearestRangeState getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
