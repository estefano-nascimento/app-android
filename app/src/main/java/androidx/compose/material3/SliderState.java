package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\t\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJA\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000f2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0010¢\u0006\u0002\b\u0014H\u0096@¢\u0006\u0004\b\r\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\r\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR+\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u001e8A@CX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\u0016\u0010\"R\u0016\u0010\u0016\u001a\u00020\u001e8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u0016\u0010#R$\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010$8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u001b\u0010%R\"\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b'\u0010\u001cR+\u0010(\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0017\"\u0004\b\u001b\u0010\u000eR+\u0010 \u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010)\u001a\u0004\b\r\u0010\u0017\"\u0004\b\u001d\u0010\u000eR\u0014\u0010,\u001a\u00020+8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00100\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010.\u001a\u0004\b&\u0010/R+\u00101\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010)\u001a\u0004\b2\u0010\u0017\"\u0004\b\u0018\u0010\u000eR\u001a\u00106\u001a\u0002038\u0001X\u0081\u0004¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b,\u00105R+\u0010*\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b\u001d\u0010/\"\u0004\b\u0018\u00108R\u001e\u00102\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@GX\u0086\u000e¢\u0006\u0006\"\u0004\b\u0016\u0010\u000eR \u0010;\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b(\u0010:R+\u0010<\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010)\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b&\u0010\u000e"}, d2 = {"Landroidx/compose/material3/SliderState;", "Landroidx/compose/foundation/gestures/DraggableState;", "", "p0", "", "p1", "Lkotlin/Function0;", "", "p2", "Lkotlin/ranges/ClosedFloatingPointRange;", "p3", "<init>", "(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "ColorUtilsCompanion", "(F)V", "Landroidx/compose/foundation/MutatePriority;", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/DragScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "()F", "IsEnabledMessage", "Landroidx/compose/foundation/gestures/DragScope;", "Lkotlin/jvm/functions/Function0;", "ColorUtils", "()Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "", "Landroidx/compose/runtime/MutableState;", "WakelockPlusApi", "()Z", "(Z)V", "Z", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "Messages_gKt", "ToggleMessage", "ToggleMessageCompanion", "Landroidx/compose/runtime/MutableFloatState;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/foundation/MutatorMutex;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/MutatorMutex;", "I", "()I", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "", "[F", "()[F", "ArtificialStackFrames", "Landroidx/compose/runtime/MutableIntState;", "(I)V", "Lkotlin/ranges/ClosedFloatingPointRange;", "()Lkotlin/ranges/ClosedFloatingPointRange;", "_BOUNDARY", "CoroutineDebuggingKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SliderState implements DraggableState {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final MutableIntState WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Function1<? super Float, Unit> Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessageCompanion;
    boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final DragScope ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableState ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableFloatState WakelockPlusApi;
    private final MutableFloatState ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Function0<Unit> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final ClosedFloatingPointRange<Float> _BOUNDARY;
    private final MutatorMutex WakelockPlusApiCompanion;
    private final MutableFloatState WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableFloatState CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final float[] ArtificialStackFrames;

    public SliderState(float f, int i, Function0<Unit> function0, ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        this.WakelockPlusApiCodec = i;
        this.ToggleMessage = function0;
        this._BOUNDARY = closedFloatingPointRange;
        this.CoroutineDebuggingKt = PrimitiveSnapshotStateKt.ColorUtils(f);
        this.ArtificialStackFrames = SliderKt.ColorUtilsCompanion(i);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = SnapshotIntStateKt.ColorUtils(0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
        this.IsEnabledMessageCompanion = new Function0<Unit>() { // from class: androidx.compose.material3.SliderState$gestureEndAction$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage() {
                Function0<Unit> function0ToggleMessage;
                if (this.IsEnabledMessageCompanion.WakelockPlusApi() || (function0ToggleMessage = this.IsEnabledMessageCompanion.ToggleMessage()) == null) {
                    return;
                }
                function0ToggleMessage.invoke();
            }

            {
                super(0);
            }
        };
        this.WakelockPlusApi = PrimitiveSnapshotStateKt.ColorUtils(SliderKt.ColorUtilsCompanion(closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange.getEndInclusive().floatValue(), f, 0.0f, 0.0f));
        this.ToggleMessageCompanion = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.ColorUtilsCompanion = new DragScope() { // from class: androidx.compose.material3.SliderState$dragScope$1
            @Override // androidx.compose.foundation.gestures.DragScope
            public final void ColorUtils(float p0) {
                this.ColorUtils.ColorUtilsCompanion(p0);
            }
        };
        this.WakelockPlusApiCompanion = new MutatorMutex();
    }

    public /* synthetic */ SliderState(float f, int i, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : function0, (i2 & 8) != 0 ? RangesKt.rangeTo(0.0f, 1.0f) : closedFloatingPointRange);
    }

    final float IsEnabledMessage() {
        return this.CoroutineDebuggingKt.IsEnabledMessageCompanion();
    }

    public final void FlutterError(float f) {
        Messages_gKt(SliderKt.ColorUtilsCompanion(RangesKt.coerceIn(f, this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue()), this.ArtificialStackFrames, this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue()));
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final Object ColorUtilsCompanion(MutatePriority mutatePriority, Function2<? super DragScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new SliderState$drag$2(this, mutatePriority, function2, null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final void ColorUtilsCompanion(float p0) {
        float fMax = Math.max(IsEnabledMessageCompanion() - (WakelockPlusApiCompanioncodec2() / 2.0f), 0.0f);
        float fMin = Math.min(WakelockPlusApiCompanioncodec2() / 2.0f, fMax);
        IsEnabledMessageCompanion(ColorUtilsCompanion() + p0 + WakelockPlusApiCompanionExternalSyntheticLambda1());
        ColorUtils(0.0f);
        float fColorUtilsCompanion = SliderKt.ColorUtilsCompanion(fMin, fMax, SliderKt.ColorUtilsCompanion(ColorUtilsCompanion(), this.ArtificialStackFrames, fMin, fMax), this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue());
        if (fColorUtilsCompanion != IsEnabledMessage()) {
            Function1<? super Float, Unit> function1 = this.Messages_gKt;
            if (function1 == null) {
                FlutterError(fColorUtilsCompanion);
            } else if (function1 != null) {
                function1.invoke(Float.valueOf(fColorUtilsCompanion));
            }
        }
    }

    final int IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion();
    }

    private final float WakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion();
    }

    public final float FlutterError() {
        return SliderKt.IsEnabledMessageCompanion(this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue(), RangesKt.coerceIn(IsEnabledMessage(), this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean WakelockPlusApi() {
        return ((Boolean) this.ColorUtils.getIsEnabledMessage()).booleanValue();
    }

    final float ColorUtilsCompanion() {
        return this.WakelockPlusApi.IsEnabledMessageCompanion();
    }

    private final float WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.ToggleMessageCompanion.IsEnabledMessageCompanion();
    }

    private final void Messages_gKt(float f) {
        this.CoroutineDebuggingKt.IsEnabledMessage(f);
    }

    final void IsEnabledMessage(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(i);
    }

    final void IsEnabledMessage(float f) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FlutterError(boolean z) {
        this.ColorUtils.IsEnabledMessage(Boolean.valueOf(z));
    }

    private final void IsEnabledMessageCompanion(float f) {
        this.WakelockPlusApi.IsEnabledMessage(f);
    }

    final void ColorUtils(float f) {
        this.ToggleMessageCompanion.IsEnabledMessage(f);
    }

    public final ClosedFloatingPointRange<Float> ToggleMessageCompanion() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final float[] getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final int getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    public final Function0<Unit> ToggleMessage() {
        return this.ToggleMessage;
    }

    public final Function0<Unit> ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    public SliderState() {
        this(0.0f, 0, null, null, 15, null);
    }
}
