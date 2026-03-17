package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.SuspendAnimationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u008a@"}, d2 = {"T", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AnchoredDraggable.kt", FlutterError = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {687}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AnchoredDraggableKt$animateTo$2<T> extends SuspendLambda implements Function4<AnchoredDragScope, DraggableAnchors<T>, T, Continuation<? super Unit>, Object> {
    int ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ float IsEnabledMessage;
    final /* synthetic */ AnchoredDraggableState<T> IsEnabledMessageCompanion;
    private /* synthetic */ Object WakelockPlusApiCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.WakelockPlusApiCompanion;
            float fColorUtils = ((DraggableAnchors) this.FlutterError).ColorUtils(this.ColorUtilsCompanion);
            if (!Float.isNaN(fColorUtils)) {
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                floatRef.element = Float.isNaN(this.IsEnabledMessageCompanion.ColorUtilsCompanion()) ? 0.0f : this.IsEnabledMessageCompanion.ColorUtilsCompanion();
                this.WakelockPlusApiCompanion = null;
                this.FlutterError = null;
                this.ColorUtils = 1;
                if (SuspendAnimationKt.IsEnabledMessageCompanion(floatRef.element, fColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(), new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$2.1
                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Unit invoke(Float f, Float f2) {
                        FlutterError(f.floatValue(), f2.floatValue());
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError(float f, float f2) {
                        anchoredDragScope.IsEnabledMessageCompanion(f, f2);
                        floatRef.element = f;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* synthetic */ Object invoke(AnchoredDragScope anchoredDragScope, Object obj, Object obj2, Continuation<? super Unit> continuation) {
        AnchoredDraggableKt$animateTo$2 anchoredDraggableKt$animateTo$2 = new AnchoredDraggableKt$animateTo$2(this.IsEnabledMessageCompanion, this.IsEnabledMessage, continuation);
        anchoredDraggableKt$animateTo$2.WakelockPlusApiCompanion = anchoredDragScope;
        anchoredDraggableKt$animateTo$2.FlutterError = (DraggableAnchors) obj;
        anchoredDraggableKt$animateTo$2.ColorUtilsCompanion = obj2;
        return anchoredDraggableKt$animateTo$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableKt$animateTo$2(AnchoredDraggableState<T> anchoredDraggableState, float f, Continuation<? super AnchoredDraggableKt$animateTo$2> continuation) {
        super(4, continuation);
        this.IsEnabledMessageCompanion = anchoredDraggableState;
        this.IsEnabledMessage = f;
    }
}
