package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LazyLayoutAnimation.kt", FlutterError = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {127, 133}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"finalSpec"})
final class LazyLayoutAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long ColorUtils;
    final /* synthetic */ LazyLayoutAnimation ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ FiniteAnimationSpec<IntOffset> IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SpringSpec springSpec;
        FiniteAnimationSpec<IntOffset> finiteAnimationSpec;
        SpringSpec springSpec2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.ColorUtilsCompanion.Messages_gKt.IsEnabledMessageCompanion()) {
                FiniteAnimationSpec<IntOffset> finiteAnimationSpec2 = this.IsEnabledMessage;
                if (finiteAnimationSpec2 instanceof SpringSpec) {
                    springSpec2 = (SpringSpec) finiteAnimationSpec2;
                } else {
                    springSpec2 = LazyLayoutAnimationKt.ColorUtils;
                }
                springSpec = springSpec2;
            } else {
                springSpec = this.IsEnabledMessage;
            }
            finiteAnimationSpec = springSpec;
            if (!this.ColorUtilsCompanion.Messages_gKt.IsEnabledMessageCompanion()) {
                this.IsEnabledMessageCompanion = finiteAnimationSpec;
                this.FlutterError = 1;
                if (this.ColorUtilsCompanion.Messages_gKt.ColorUtils(IntOffset.IsEnabledMessage(this.ColorUtils), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.ColorUtilsCompanion.FlutterError(false);
                return Unit.INSTANCE;
            }
            finiteAnimationSpec = (FiniteAnimationSpec) this.IsEnabledMessageCompanion;
            ResultKt.throwOnFailure(obj);
        }
        long j = ((IntOffset) this.ColorUtilsCompanion.Messages_gKt.ColorUtils.getIsEnabledMessage()).ColorUtilsCompanion;
        long j2 = this.ColorUtils;
        final long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j) - IntOffset.ColorUtilsCompanion(j2), IntOffset.ToggleMessageCompanion(j) - IntOffset.ToggleMessageCompanion(j2));
        Animatable animatable = this.ColorUtilsCompanion.Messages_gKt;
        IntOffset intOffsetIsEnabledMessage = IntOffset.IsEnabledMessage(jColorUtilsCompanion);
        FiniteAnimationSpec<IntOffset> finiteAnimationSpec3 = finiteAnimationSpec;
        final LazyLayoutAnimation lazyLayoutAnimation = this.ColorUtilsCompanion;
        this.IsEnabledMessageCompanion = null;
        this.FlutterError = 2;
        if (Animatable.FlutterError(animatable, intOffsetIsEnabledMessage, finiteAnimationSpec3, null, new Function1<Animatable<IntOffset, AnimationVector2D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Animatable<IntOffset, AnimationVector2D> animatable2) {
                IsEnabledMessage(animatable2);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(Animatable<IntOffset, AnimationVector2D> animatable2) {
                LazyLayoutAnimation lazyLayoutAnimation2 = lazyLayoutAnimation;
                long j3 = ((IntOffset) animatable2.ColorUtils.getIsEnabledMessage()).ColorUtilsCompanion;
                long j4 = jColorUtilsCompanion;
                lazyLayoutAnimation2.ColorUtilsCompanion(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j3) - IntOffset.ColorUtilsCompanion(j4), IntOffset.ToggleMessageCompanion(j3) - IntOffset.ToggleMessageCompanion(j4)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, this, 4) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.ColorUtilsCompanion.FlutterError(false);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LazyLayoutAnimation$animatePlacementDelta$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LazyLayoutAnimation$animatePlacementDelta$1(this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyLayoutAnimation$animatePlacementDelta$1(LazyLayoutAnimation lazyLayoutAnimation, FiniteAnimationSpec<IntOffset> finiteAnimationSpec, long j, Continuation<? super LazyLayoutAnimation$animatePlacementDelta$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = lazyLayoutAnimation;
        this.IsEnabledMessage = finiteAnimationSpec;
        this.ColorUtils = j;
    }
}
