package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR+\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012\"\u0004\b\u0010\u0010\fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\b\u0010\u0012\"\u0004\b\u000e\u0010\f"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridScrollPosition;", "", "", "p0", "p1", "<init>", "(II)V", "", "FlutterError", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "IsEnabledMessage", "(Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;)V", "(I)V", "", "ColorUtils", "Z", "ColorUtilsCompanion", "Landroidx/compose/runtime/MutableIntState;", "()I", "Ljava/lang/Object;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridScrollPosition {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final LazyLayoutNearestRangeState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableIntState ColorUtils;
    Object IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableIntState FlutterError;

    public LazyGridScrollPosition(int i, int i2) {
        this.ColorUtils = SnapshotIntStateKt.ColorUtils(i);
        this.FlutterError = SnapshotIntStateKt.ColorUtils(i2);
        this.IsEnabledMessageCompanion = new LazyLayoutNearestRangeState(i, 90, 200);
    }

    public /* synthetic */ LazyGridScrollPosition(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public final int ColorUtils() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    public final int FlutterError() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    public final void IsEnabledMessage(LazyGridMeasureResult p0) {
        LazyGridMeasuredItem[] colorUtilsCompanion;
        LazyGridMeasuredItem lazyGridMeasuredItem;
        LazyGridMeasuredItem[] colorUtilsCompanion2;
        LazyGridMeasuredItem lazyGridMeasuredItem2;
        LazyGridMeasuredLine wakelockPlusApiCompanion = p0.getWakelockPlusApiCompanion();
        this.IsEnabledMessage = (wakelockPlusApiCompanion == null || (colorUtilsCompanion2 = wakelockPlusApiCompanion.getColorUtilsCompanion()) == null || (lazyGridMeasuredItem2 = (LazyGridMeasuredItem) ArraysKt.firstOrNull(colorUtilsCompanion2)) == null) ? null : lazyGridMeasuredItem2.getCoroutineDebuggingKt();
        if (this.ColorUtilsCompanion || p0.getArtificialStackFrames() > 0) {
            this.ColorUtilsCompanion = true;
            int i = p0.ToggleMessageCompanion;
            if (i < 0.0f) {
                StringBuilder sb = new StringBuilder("scrollOffset should be non-negative (");
                sb.append(i);
                sb.append(')');
                throw new IllegalStateException(sb.toString().toString());
            }
            LazyGridMeasuredLine wakelockPlusApiCompanion2 = p0.getWakelockPlusApiCompanion();
            FlutterError((wakelockPlusApiCompanion2 == null || (colorUtilsCompanion = wakelockPlusApiCompanion2.getColorUtilsCompanion()) == null || (lazyGridMeasuredItem = (LazyGridMeasuredItem) ArraysKt.firstOrNull(colorUtilsCompanion)) == null) ? 0 : lazyGridMeasuredItem.getICustomTabsCallback(), i);
        }
    }

    public final void IsEnabledMessage(int p0) {
        if (p0 < 0.0f) {
            StringBuilder sb = new StringBuilder("scrollOffset should be non-negative (");
            sb.append(p0);
            sb.append(')');
            throw new IllegalStateException(sb.toString().toString());
        }
        ColorUtils(p0);
    }

    final void FlutterError(int p0, int p1) {
        if (p0 < 0.0f) {
            StringBuilder sb = new StringBuilder("Index should be non-negative (");
            sb.append(p0);
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        ColorUtilsCompanion(p0);
        this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        ColorUtils(p1);
    }

    final void ColorUtilsCompanion(int i) {
        this.ColorUtils.IsEnabledMessageCompanion(i);
    }

    private final void ColorUtils(int i) {
        this.FlutterError.IsEnabledMessageCompanion(i);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final LazyLayoutNearestRangeState getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LazyGridScrollPosition() {
        int i = 0;
        this(i, i, 3, null);
    }
}
