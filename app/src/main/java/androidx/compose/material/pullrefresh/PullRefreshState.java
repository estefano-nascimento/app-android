package androidx.compose.material.pullrefresh;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0018\u00002\u00020\u0001R+\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR+\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\"\u0004\b\b\u0010\u000eR+\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0005\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0004\u0010\tR+\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0005\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001b\u0010\b\u001a\u00020\u00028CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\n\u0010\u0007R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R+\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0005\u001a\u0004\b\u0004\u0010\u0007\"\u0004\b\u0006\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012"}, d2 = {"Landroidx/compose/material/pullrefresh/PullRefreshState;", "", "", "p0", "ColorUtils", "Landroidx/compose/runtime/MutableFloatState;", "IsEnabledMessage", "()F", "FlutterError", "(F)V", "ColorUtilsCompanion", "", "Landroidx/compose/runtime/MutableState;", "()Z", "(Z)V", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/runtime/State;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "WakelockPlusApi", "Messages_gKt", "Landroidx/compose/foundation/MutatorMutex;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/MutatorMutex;", "Landroidx/compose/runtime/State;", "Lkotlin/Function0;", ""}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PullRefreshState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableFloatState ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final CoroutineScope WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableFloatState ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final State<Function0<Unit>> WakelockPlusApiCompanion;
    private final MutableFloatState Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final State FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableFloatState IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutatorMutex ToggleMessage;

    /* JADX WARN: Multi-variable type inference failed */
    final boolean FlutterError() {
        return ((Boolean) this.IsEnabledMessageCompanion.IsEnabledMessage()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final float IsEnabledMessage() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final float ColorUtils() {
        return this.Messages_gKt.IsEnabledMessageCompanion();
    }

    final float ToggleMessageCompanion() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    final float IsEnabledMessageCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    final float ColorUtilsCompanion() {
        return ((Number) this.FlutterError.IsEnabledMessage()).floatValue();
    }

    final void FlutterError(boolean z) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void FlutterError(float f) {
        this.ColorUtilsCompanion.IsEnabledMessage(f);
    }

    final void IsEnabledMessage(float f) {
        this.Messages_gKt.IsEnabledMessage(f);
    }

    final void IsEnabledMessageCompanion(float f) {
        this.IsEnabledMessage.IsEnabledMessage(f);
    }

    final void ColorUtils(float f) {
        this.ColorUtils.IsEnabledMessage(f);
    }
}
