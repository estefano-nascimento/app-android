package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJA\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\n2'\u0010\u0010\u001a#\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b¢\u0006\u0002\b\u000fH\u0096@¢\u0006\u0004\b\b\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R+\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00148G@CX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\b\u0010\u0016\"\u0004\b\u0017\u0010\u0018R&\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001b\u001a\u00020\u001d8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001e"}, d2 = {"Landroidx/compose/material/SliderDraggableState;", "Landroidx/compose/foundation/gestures/DraggableState;", "Lkotlin/Function1;", "", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "ColorUtilsCompanion", "(F)V", "Landroidx/compose/foundation/MutatePriority;", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/DragScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "p1", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/DragScope;", "IsEnabledMessageCompanion", "", "Landroidx/compose/runtime/MutableState;", "()Z", "FlutterError", "(Z)V", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/foundation/MutatorMutex;", "Landroidx/compose/foundation/MutatorMutex;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SliderDraggableState implements DraggableState {
    private final Function1<Float, Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DragScope IsEnabledMessageCompanion = new DragScope() { // from class: androidx.compose.material.SliderDraggableState$dragScope$1
        @Override // androidx.compose.foundation.gestures.DragScope
        public final void ColorUtils(float p0) {
            this.ColorUtils.ColorUtils().invoke(Float.valueOf(p0));
        }
    };
    private final MutatorMutex ColorUtils = new MutatorMutex();

    /* JADX WARN: Multi-variable type inference failed */
    public SliderDraggableState(Function1<? super Float, Unit> function1) {
        this.FlutterError = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ColorUtilsCompanion() {
        return ((Boolean) this.IsEnabledMessage.getIsEnabledMessage()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final Object ColorUtilsCompanion(MutatePriority mutatePriority, Function2<? super DragScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new SliderDraggableState$drag$2(this, mutatePriority, function2, null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final void ColorUtilsCompanion(float p0) {
        this.FlutterError.invoke(Float.valueOf(p0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FlutterError(boolean z) {
        this.IsEnabledMessage.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final Function1<Float, Unit> ColorUtils() {
        return this.FlutterError;
    }
}
