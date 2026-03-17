package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.ScrollScope;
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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {174, 187}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"remainingScrollOffset"})
final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnimationResult<Float, AnimationVector1D>>, Object> {
    int ColorUtils;
    final /* synthetic */ Function1<Float, Unit> ColorUtilsCompanion;
    final /* synthetic */ ScrollScope FlutterError;
    final /* synthetic */ float IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ SnapFlingBehavior WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Ref.FloatRef floatRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            float fIsEnabledMessage = this.WakelockPlusApiCompanion.IsEnabledMessageCompanion.IsEnabledMessage(this.IsEnabledMessage);
            float f = this.IsEnabledMessage;
            float fAbs = Math.abs(fIsEnabledMessage);
            float fSignum = Math.signum(f);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.element = fAbs * fSignum;
            this.ColorUtilsCompanion.invoke(Boxing.boxFloat(floatRef2.element));
            SnapFlingBehavior snapFlingBehavior = this.WakelockPlusApiCompanion;
            ScrollScope scrollScope = this.FlutterError;
            float f2 = floatRef2.element;
            float f3 = this.IsEnabledMessage;
            final Function1<Float, Unit> function1 = this.ColorUtilsCompanion;
            this.IsEnabledMessageCompanion = floatRef2;
            this.ColorUtils = 1;
            obj = SnapFlingBehavior.IsEnabledMessageCompanion(snapFlingBehavior, scrollScope, f2, f3, new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1$animationState$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Float f4) {
                    ColorUtils(f4.floatValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(float f4) {
                    floatRef2.element -= f4;
                    function1.invoke(Float.valueOf(floatRef2.element));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            }, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            floatRef = floatRef2;
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) this.IsEnabledMessageCompanion;
            ResultKt.throwOnFailure(obj);
        }
        AnimationState animationState = (AnimationState) obj;
        floatRef.element = this.WakelockPlusApiCompanion.IsEnabledMessageCompanion.ColorUtilsCompanion(((Number) animationState.ColorUtilsCompanion.FlutterError().invoke(animationState.ToggleMessage)).floatValue());
        ScrollScope scrollScope2 = this.FlutterError;
        float f4 = floatRef.element;
        float f5 = floatRef.element;
        AnimationState animationStateColorUtilsCompanion = AnimationStateKt.ColorUtilsCompanion(animationState, 0.0f, 0.0f, 0L, 0L, false, 30);
        AnimationSpec animationSpec = this.WakelockPlusApiCompanion.FlutterError;
        final Function1<Float, Unit> function12 = this.ColorUtilsCompanion;
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = 2;
        obj = SnapFlingBehaviorKt.ColorUtils(scrollScope2, f4, f5, animationStateColorUtilsCompanion, animationSpec, new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1.2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Float f6) {
                IsEnabledMessage(f6.floatValue());
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(float f6) {
                floatRef.element -= f6;
                function12.invoke(Float.valueOf(floatRef.element));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        }, this);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super AnimationResult<Float, AnimationVector1D>> continuation) {
        return ((SnapFlingBehavior$fling$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SnapFlingBehavior$fling$result$1(this.WakelockPlusApiCompanion, this.IsEnabledMessage, this.ColorUtilsCompanion, this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SnapFlingBehavior$fling$result$1(SnapFlingBehavior snapFlingBehavior, float f, Function1<? super Float, Unit> function1, ScrollScope scrollScope, Continuation<? super SnapFlingBehavior$fling$result$1> continuation) {
        super(2, continuation);
        this.WakelockPlusApiCompanion = snapFlingBehavior;
        this.IsEnabledMessage = f;
        this.ColorUtilsCompanion = function1;
        this.FlutterError = scrollScope;
    }
}
