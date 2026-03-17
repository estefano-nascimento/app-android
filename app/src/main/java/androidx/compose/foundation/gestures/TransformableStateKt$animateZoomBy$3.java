package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.TransformScope;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/TransformScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TransformableState.kt", FlutterError = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_DTS}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TransformableStateKt$animateZoomBy$3 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    final /* synthetic */ float ColorUtilsCompanion;
    private /* synthetic */ Object FlutterError;
    final /* synthetic */ AnimationSpec<Float> IsEnabledMessage;
    final /* synthetic */ Ref.FloatRef IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final TransformScope transformScope = (TransformScope) this.FlutterError;
            AnimationState animationStateFlutterError = AnimationStateKt.FlutterError(this.IsEnabledMessageCompanion.element, 0.0f, 0L, 0L, 30);
            Float fBoxFloat = Boxing.boxFloat(this.ColorUtilsCompanion);
            AnimationSpec<Float> animationSpec = this.IsEnabledMessage;
            final Ref.FloatRef floatRef = this.IsEnabledMessageCompanion;
            this.ColorUtils = 1;
            if (SuspendAnimationKt.ColorUtils(animationStateFlutterError, fBoxFloat, animationSpec, false, new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3.1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                    FlutterError(animationScope);
                    return Unit.INSTANCE;
                }

                public final void FlutterError(AnimationScope<Float, AnimationVector1D> animationScope) {
                    TransformScope.CC.ColorUtilsCompanion(transformScope, floatRef.element == 0.0f ? 1.0f : animationScope.FlutterError().floatValue() / floatRef.element, 0L, 0.0f, 6);
                    floatRef.element = animationScope.FlutterError().floatValue();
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
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(TransformScope transformScope, Continuation<? super Unit> continuation) {
        return ((TransformableStateKt$animateZoomBy$3) create(transformScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TransformableStateKt$animateZoomBy$3 transformableStateKt$animateZoomBy$3 = new TransformableStateKt$animateZoomBy$3(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
        transformableStateKt$animateZoomBy$3.FlutterError = obj;
        return transformableStateKt$animateZoomBy$3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TransformableStateKt$animateZoomBy$3(Ref.FloatRef floatRef, float f, AnimationSpec<Float> animationSpec, Continuation<? super TransformableStateKt$animateZoomBy$3> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = floatRef;
        this.ColorUtilsCompanion = f;
        this.IsEnabledMessage = animationSpec;
    }
}
