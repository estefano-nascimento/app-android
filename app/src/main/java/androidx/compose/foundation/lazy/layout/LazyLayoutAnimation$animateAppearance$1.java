package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.FiniteAnimationSpec;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LazyLayoutAnimation.kt", FlutterError = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {155, 156}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class LazyLayoutAnimation$animateAppearance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyLayoutAnimation ColorUtils;
    final /* synthetic */ FiniteAnimationSpec<Float> FlutterError;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.IsEnabledMessageCompanion = 1;
                if (this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.ColorUtils.ColorUtilsCompanion(false);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            Animatable animatable = this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Float fBoxFloat = Boxing.boxFloat(1.0f);
            FiniteAnimationSpec<Float> finiteAnimationSpec = this.FlutterError;
            final LazyLayoutAnimation lazyLayoutAnimation = this.ColorUtils;
            this.IsEnabledMessageCompanion = 2;
            if (Animatable.FlutterError(animatable, fBoxFloat, finiteAnimationSpec, null, new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1.1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Animatable<Float, AnimationVector1D> animatable2) {
                    IsEnabledMessageCompanion(animatable2);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Animatable<Float, AnimationVector1D> animatable2) {
                    lazyLayoutAnimation.IsEnabledMessageCompanion(((Number) animatable2.ColorUtils.getIsEnabledMessage()).floatValue());
                }

                {
                    super(1);
                }
            }, this, 4) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.ColorUtils.ColorUtilsCompanion(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.ColorUtils.ColorUtilsCompanion(false);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LazyLayoutAnimation$animateAppearance$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LazyLayoutAnimation$animateAppearance$1(this.ColorUtils, this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutAnimation$animateAppearance$1(LazyLayoutAnimation lazyLayoutAnimation, FiniteAnimationSpec<Float> finiteAnimationSpec, Continuation<? super LazyLayoutAnimation$animateAppearance$1> continuation) {
        super(2, continuation);
        this.ColorUtils = lazyLayoutAnimation;
        this.FlutterError = finiteAnimationSpec;
    }
}
