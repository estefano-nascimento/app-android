package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013\"\u0004\b\b\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017R+\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u0012\u001a\u0004\b\n\u0010\u0013\"\u0004\b\u0010\u0010\f"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListScrollPosition;", "", "", "p0", "p1", "<init>", "(II)V", "", "FlutterError", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "IsEnabledMessage", "(Landroidx/compose/foundation/lazy/LazyListMeasureResult;)V", "(I)V", "", "ColorUtilsCompanion", "Z", "IsEnabledMessageCompanion", "ColorUtils", "Landroidx/compose/runtime/MutableIntState;", "()I", "Ljava/lang/Object;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyListScrollPosition {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableIntState FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final LazyLayoutNearestRangeState ColorUtilsCompanion;
    private final MutableIntState IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Object ColorUtils;

    public LazyListScrollPosition(int i, int i2) {
        this.FlutterError = SnapshotIntStateKt.ColorUtils(i);
        this.IsEnabledMessage = SnapshotIntStateKt.ColorUtils(i2);
        this.ColorUtilsCompanion = new LazyLayoutNearestRangeState(i, 30, 100);
    }

    public /* synthetic */ LazyListScrollPosition(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public final int ColorUtilsCompanion() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    public final int IsEnabledMessage() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    public final void IsEnabledMessage(LazyListMeasureResult p0) {
        LazyListMeasuredItem toggleMessageCompanion = p0.getToggleMessageCompanion();
        this.ColorUtils = toggleMessageCompanion != null ? toggleMessageCompanion.getMessages_gKt() : null;
        if (this.IsEnabledMessageCompanion || p0.getWakelockPlusApiCodec() > 0) {
            this.IsEnabledMessageCompanion = true;
            int i = p0.WakelockPlusApiCompanion;
            if (i < 0.0f) {
                StringBuilder sb = new StringBuilder("scrollOffset should be non-negative (");
                sb.append(i);
                sb.append(')');
                throw new IllegalStateException(sb.toString().toString());
            }
            LazyListMeasuredItem toggleMessageCompanion2 = p0.getToggleMessageCompanion();
            FlutterError(toggleMessageCompanion2 != null ? toggleMessageCompanion2.getWakelockPlusApi() : 0, i);
        }
    }

    public final void IsEnabledMessage(int p0) {
        if (p0 < 0.0f) {
            StringBuilder sb = new StringBuilder("scrollOffset should be non-negative (");
            sb.append(p0);
            sb.append(')');
            throw new IllegalStateException(sb.toString().toString());
        }
        IsEnabledMessageCompanion(p0);
    }

    final void FlutterError(int p0, int p1) {
        if (p0 < 0.0f) {
            StringBuilder sb = new StringBuilder("Index should be non-negative (");
            sb.append(p0);
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        FlutterError(p0);
        this.ColorUtilsCompanion.IsEnabledMessage(p0);
        IsEnabledMessageCompanion(p1);
    }

    public final void FlutterError(int i) {
        this.FlutterError.IsEnabledMessageCompanion(i);
    }

    private final void IsEnabledMessageCompanion(int i) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(i);
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final LazyLayoutNearestRangeState getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LazyListScrollPosition() {
        int i = 0;
        this(i, i, 3, null);
    }
}
