package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\rJ\u0012\u0010\u000e\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\nR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/AnimatedPaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "Landroidx/compose/runtime/State;", "", "p0", "Landroidx/compose/ui/unit/Dp;", "p1", "<init>", "(Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;)V", "IsEnabledMessageCompanion", "()F", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "ColorUtils", "IsEnabledMessage", "Landroidx/compose/runtime/State;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AnimatedPaddingValues implements PaddingValues {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final State<Dp> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final State<Float> ColorUtils;

    public AnimatedPaddingValues(State<Float> state, State<Dp> state2) {
        this.ColorUtils = state;
        this.FlutterError = state2;
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: ColorUtils */
    public final float getFlutterError() {
        return Dp.FlutterError(this.FlutterError.getIsEnabledMessage().FlutterError * this.ColorUtils.getIsEnabledMessage().floatValue());
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final float getColorUtils() {
        return Dp.FlutterError(SearchBar_androidKt.WakelockPlusApi() * this.ColorUtils.getIsEnabledMessage().floatValue());
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    public final float ColorUtilsCompanion(LayoutDirection p0) {
        return Dp.FlutterError(0.0f);
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    public final float IsEnabledMessageCompanion(LayoutDirection p0) {
        return Dp.FlutterError(0.0f);
    }
}
