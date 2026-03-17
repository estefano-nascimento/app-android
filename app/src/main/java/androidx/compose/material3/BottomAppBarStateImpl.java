package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028W@WX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\r\"\u0004\b\t\u0010\u000fR+\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028W@WX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u0010\u0010\u000f"}, d2 = {"Landroidx/compose/material3/BottomAppBarStateImpl;", "Landroidx/compose/material3/BottomAppBarState;", "", "p0", "p1", "p2", "<init>", "(FFF)V", "Landroidx/compose/runtime/MutableFloatState;", "ColorUtils", "Landroidx/compose/runtime/MutableFloatState;", "IsEnabledMessageCompanion", "FlutterError", "()F", "ColorUtilsCompanion", "(F)V", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BottomAppBarStateImpl implements BottomAppBarState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private MutableFloatState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableFloatState IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableFloatState ColorUtils;

    public BottomAppBarStateImpl(float f, float f2, float f3) {
        this.IsEnabledMessage = PrimitiveSnapshotStateKt.ColorUtils(f);
        this.ColorUtils = PrimitiveSnapshotStateKt.ColorUtils(f3);
        this.IsEnabledMessageCompanion = PrimitiveSnapshotStateKt.ColorUtils(f2);
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final float ColorUtilsCompanion() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final float ColorUtils() {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final void ColorUtils(float f) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(RangesKt.coerceIn(f, ColorUtilsCompanion(), 0.0f));
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final float IsEnabledMessageCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final float FlutterError() {
        if (ColorUtilsCompanion() != 0.0f) {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion() / ColorUtilsCompanion();
        }
        return 0.0f;
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final void IsEnabledMessage(float f) {
        this.IsEnabledMessage.IsEnabledMessage(f);
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final void ColorUtilsCompanion(float f) {
        this.ColorUtils.IsEnabledMessage(f);
    }
}
