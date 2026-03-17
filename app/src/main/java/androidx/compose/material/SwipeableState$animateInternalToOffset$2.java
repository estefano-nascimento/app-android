package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.DragScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Landroidx/compose/foundation/gestures/DragScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Swipeable.kt", FlutterError = "androidx.compose.material.SwipeableState$animateInternalToOffset$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {228}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SwipeableState$animateInternalToOffset$2 extends SuspendLambda implements Function2<DragScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ AnimationSpec<Float> IsEnabledMessage;
    final /* synthetic */ SwipeableState<T> IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final DragScope dragScope = (DragScope) this.ColorUtilsCompanion;
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                floatRef.element = this.IsEnabledMessageCompanion.ColorUtilsCompanion.IsEnabledMessageCompanion();
                ((SwipeableState) this.IsEnabledMessageCompanion).IsEnabledMessageCompanion.IsEnabledMessage(Boxing.boxFloat(this.ColorUtils));
                this.IsEnabledMessageCompanion.ColorUtils(true);
                this.FlutterError = 1;
                if (Animatable.FlutterError(AnimatableKt.FlutterError(floatRef.element), Boxing.boxFloat(this.ColorUtils), this.IsEnabledMessage, null, new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.material.SwipeableState$animateInternalToOffset$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Animatable<Float, AnimationVector1D> animatable) {
                        FlutterError(animatable);
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError(Animatable<Float, AnimationVector1D> animatable) {
                        dragScope.ColorUtils(((Number) animatable.ColorUtils.getIsEnabledMessage()).floatValue() - floatRef.element);
                        floatRef.element = ((Number) animatable.ColorUtils.getIsEnabledMessage()).floatValue();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                }, this, 4) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ((SwipeableState) this.IsEnabledMessageCompanion).IsEnabledMessageCompanion.IsEnabledMessage(null);
            this.IsEnabledMessageCompanion.ColorUtils(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ((SwipeableState) this.IsEnabledMessageCompanion).IsEnabledMessageCompanion.IsEnabledMessage(null);
            this.IsEnabledMessageCompanion.ColorUtils(false);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(DragScope dragScope, Continuation<? super Unit> continuation) {
        return ((SwipeableState$animateInternalToOffset$2) create(dragScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwipeableState$animateInternalToOffset$2 swipeableState$animateInternalToOffset$2 = new SwipeableState$animateInternalToOffset$2(this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage, continuation);
        swipeableState$animateInternalToOffset$2.ColorUtilsCompanion = obj;
        return swipeableState$animateInternalToOffset$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwipeableState$animateInternalToOffset$2(SwipeableState<T> swipeableState, float f, AnimationSpec<Float> animationSpec, Continuation<? super SwipeableState$animateInternalToOffset$2> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = swipeableState;
        this.ColorUtils = f;
        this.IsEnabledMessage = animationSpec;
    }
}
