package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ScrollExtensions.kt", FlutterError = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {41}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ScrollExtensionsKt$animateScrollBy$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float ColorUtils;
    final /* synthetic */ Ref.FloatRef ColorUtilsCompanion;
    int FlutterError;
    private /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ AnimationSpec<Float> IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ScrollScope scrollScope = (ScrollScope) this.IsEnabledMessage;
            float f = this.ColorUtils;
            AnimationSpec<Float> animationSpec = this.IsEnabledMessageCompanion;
            final Ref.FloatRef floatRef = this.ColorUtilsCompanion;
            this.FlutterError = 1;
            if (SuspendAnimationKt.IsEnabledMessage(0.0f, f, animationSpec, new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Float f2, Float f3) {
                    ColorUtilsCompanion(f2.floatValue(), f3.floatValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(float f2, float f3) {
                    floatRef.element += scrollScope.IsEnabledMessageCompanion(f2 - floatRef.element);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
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
    public final /* synthetic */ Object invoke(ScrollScope scrollScope, Continuation<? super Unit> continuation) {
        return ((ScrollExtensionsKt$animateScrollBy$2) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScrollExtensionsKt$animateScrollBy$2 scrollExtensionsKt$animateScrollBy$2 = new ScrollExtensionsKt$animateScrollBy$2(this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, continuation);
        scrollExtensionsKt$animateScrollBy$2.IsEnabledMessage = obj;
        return scrollExtensionsKt$animateScrollBy$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollExtensionsKt$animateScrollBy$2(float f, AnimationSpec<Float> animationSpec, Ref.FloatRef floatRef, Continuation<? super ScrollExtensionsKt$animateScrollBy$2> continuation) {
        super(2, continuation);
        this.ColorUtils = f;
        this.IsEnabledMessageCompanion = animationSpec;
        this.ColorUtilsCompanion = floatRef;
    }
}
