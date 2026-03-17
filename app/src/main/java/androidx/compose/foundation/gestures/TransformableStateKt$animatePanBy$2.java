package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.gestures.TransformScope;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/TransformScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TransformableState.kt", FlutterError = "androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {182}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TransformableStateKt$animatePanBy$2 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ Ref.LongRef FlutterError;
    final /* synthetic */ AnimationSpec<Offset> IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final TransformScope transformScope = (TransformScope) this.ColorUtilsCompanion;
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            AnimationState animationState = new AnimationState(VectorConvertersKt.IsEnabledMessageCompanion(), Offset.ColorUtilsCompanion(this.FlutterError.element), null, 0L, 0L, false, 60, null);
            Offset offsetColorUtilsCompanion = Offset.ColorUtilsCompanion(this.ColorUtils);
            AnimationSpec<Offset> animationSpec = this.IsEnabledMessage;
            final Ref.LongRef longRef = this.FlutterError;
            this.IsEnabledMessageCompanion = 1;
            if (SuspendAnimationKt.ColorUtils(animationState, offsetColorUtilsCompanion, animationSpec, false, new Function1<AnimationScope<Offset, AnimationVector2D>, Unit>() { // from class: androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2.1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(AnimationScope<Offset, AnimationVector2D> animationScope) {
                    ColorUtils(animationScope);
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(AnimationScope<Offset, AnimationVector2D> animationScope) {
                    TransformScope.CC.ColorUtilsCompanion(transformScope, 0.0f, Offset.ColorUtilsCompanion(animationScope.FlutterError().ColorUtils, longRef.element), 0.0f, 5);
                    longRef.element = animationScope.FlutterError().ColorUtils;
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
        return ((TransformableStateKt$animatePanBy$2) create(transformScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TransformableStateKt$animatePanBy$2 transformableStateKt$animatePanBy$2 = new TransformableStateKt$animatePanBy$2(this.FlutterError, this.ColorUtils, this.IsEnabledMessage, continuation);
        transformableStateKt$animatePanBy$2.ColorUtilsCompanion = obj;
        return transformableStateKt$animatePanBy$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TransformableStateKt$animatePanBy$2(Ref.LongRef longRef, long j, AnimationSpec<Offset> animationSpec, Continuation<? super TransformableStateKt$animatePanBy$2> continuation) {
        super(2, continuation);
        this.FlutterError = longRef;
        this.ColorUtils = j;
        this.IsEnabledMessage = animationSpec;
    }
}
