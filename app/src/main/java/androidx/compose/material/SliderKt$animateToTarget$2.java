package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/DragScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt$animateToTarget$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {959}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SliderKt$animateToTarget$2 extends SuspendLambda implements Function2<DragScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float ColorUtils;
    final /* synthetic */ float ColorUtilsCompanion;
    final /* synthetic */ float FlutterError;
    int IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final DragScope dragScope = (DragScope) this.IsEnabledMessageCompanion;
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = this.FlutterError;
            this.IsEnabledMessage = 1;
            if (AnimatableKt.FlutterError(this.FlutterError).ColorUtils(Boxing.boxFloat(this.ColorUtilsCompanion), SliderKt.IsEnabledMessage, Boxing.boxFloat(this.ColorUtils), new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.material.SliderKt$animateToTarget$2.1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Animatable<Float, AnimationVector1D> animatable) {
                    IsEnabledMessageCompanion(animatable);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Animatable<Float, AnimationVector1D> animatable) {
                    dragScope.ColorUtils(((Number) animatable.ColorUtils.getIsEnabledMessage()).floatValue() - floatRef.element);
                    floatRef.element = ((Number) animatable.ColorUtils.getIsEnabledMessage()).floatValue();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            }, this) == coroutine_suspended) {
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
    public final /* synthetic */ Object invoke(DragScope dragScope, Continuation<? super Unit> continuation) {
        return ((SliderKt$animateToTarget$2) create(dragScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SliderKt$animateToTarget$2 sliderKt$animateToTarget$2 = new SliderKt$animateToTarget$2(this.FlutterError, this.ColorUtilsCompanion, this.ColorUtils, continuation);
        sliderKt$animateToTarget$2.IsEnabledMessageCompanion = obj;
        return sliderKt$animateToTarget$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SliderKt$animateToTarget$2(float f, float f2, float f3, Continuation<? super SliderKt$animateToTarget$2> continuation) {
        super(2, continuation);
        this.FlutterError = f;
        this.ColorUtilsCompanion = f2;
        this.ColorUtils = f3;
    }
}
