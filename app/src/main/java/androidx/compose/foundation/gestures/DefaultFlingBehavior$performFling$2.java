package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {965}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"velocityLeft", "animationState"})
final class DefaultFlingBehavior$performFling$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Float>, Object> {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ float FlutterError;
    final /* synthetic */ ScrollScope IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final /* synthetic */ DefaultFlingBehavior ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        final Ref.FloatRef floatRef;
        AnimationState animationState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Math.abs(this.FlutterError) > 1.0f) {
                floatRef = new Ref.FloatRef();
                floatRef.element = this.FlutterError;
                final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                AnimationState animationStateFlutterError = AnimationStateKt.FlutterError(0.0f, this.FlutterError, 0L, 0L, 28);
                try {
                    DecayAnimationSpec<Float> decayAnimationSpec = this.ToggleMessageCompanion.ColorUtils;
                    final ScrollScope scrollScope = this.IsEnabledMessage;
                    final DefaultFlingBehavior defaultFlingBehavior = this.ToggleMessageCompanion;
                    this.ColorUtilsCompanion = floatRef;
                    this.ColorUtils = animationStateFlutterError;
                    this.IsEnabledMessageCompanion = 1;
                    if (SuspendAnimationKt.FlutterError(animationStateFlutterError, decayAnimationSpec, false, new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2.1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                            FlutterError(animationScope);
                            return Unit.INSTANCE;
                        }

                        public final void FlutterError(AnimationScope<Float, AnimationVector1D> animationScope) {
                            float fFloatValue = animationScope.FlutterError().floatValue() - floatRef2.element;
                            float fIsEnabledMessageCompanion = scrollScope.IsEnabledMessageCompanion(fFloatValue);
                            floatRef2.element = animationScope.FlutterError().floatValue();
                            floatRef.element = ((Number) animationScope.ToggleMessageCompanion.FlutterError().invoke(animationScope.ToggleMessage)).floatValue();
                            if (Math.abs(fFloatValue - fIsEnabledMessageCompanion) > 0.5f) {
                                animationScope.IsEnabledMessage(false);
                                animationScope.ColorUtils.invoke();
                            }
                            defaultFlingBehavior.ColorUtilsCompanion++;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (CancellationException unused) {
                    animationState = animationStateFlutterError;
                    floatRef.element = ((Number) animationState.ColorUtilsCompanion.FlutterError().invoke(animationState.ToggleMessage)).floatValue();
                }
                f = floatRef.element;
            } else {
                f = this.FlutterError;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            animationState = (AnimationState) this.ColorUtils;
            floatRef = (Ref.FloatRef) this.ColorUtilsCompanion;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CancellationException unused2) {
                floatRef.element = ((Number) animationState.ColorUtilsCompanion.FlutterError().invoke(animationState.ToggleMessage)).floatValue();
            }
            f = floatRef.element;
        }
        return Boxing.boxFloat(f);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Float> continuation) {
        return ((DefaultFlingBehavior$performFling$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultFlingBehavior$performFling$2(this.FlutterError, this.ToggleMessageCompanion, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultFlingBehavior$performFling$2(float f, DefaultFlingBehavior defaultFlingBehavior, ScrollScope scrollScope, Continuation<? super DefaultFlingBehavior$performFling$2> continuation) {
        super(2, continuation);
        this.FlutterError = f;
        this.ToggleMessageCompanion = defaultFlingBehavior;
        this.IsEnabledMessage = scrollScope;
    }
}
