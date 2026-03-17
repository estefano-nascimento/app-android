package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PagerState.kt", FlutterError = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {552}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PagerState$animateScrollToPage$3$1 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyLayoutAnimateScrollScope ColorUtils;
    final /* synthetic */ int ColorUtilsCompanion;
    final /* synthetic */ AnimationSpec<Float> FlutterError;
    final /* synthetic */ int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private /* synthetic */ Object ToggleMessage;
    final /* synthetic */ PagerState WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iCoerceAtMost;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ScrollScope scrollScope = (ScrollScope) this.ToggleMessage;
            PagerState pagerState = this.WakelockPlusApiCompanion;
            pagerState.IsEnabledMessageCompanion(pagerState.ToggleMessageCompanion() > 0 ? RangesKt.coerceIn(this.ColorUtilsCompanion, 0, pagerState.ToggleMessageCompanion() - 1) : 0);
            boolean z = this.ColorUtilsCompanion > this.ColorUtils.FlutterError();
            int iColorUtils = (this.ColorUtils.ColorUtils() - this.ColorUtils.FlutterError()) + 1;
            if (((z && this.ColorUtilsCompanion > this.ColorUtils.ColorUtils()) || (!z && this.ColorUtilsCompanion < this.ColorUtils.FlutterError())) && Math.abs(this.ColorUtilsCompanion - this.ColorUtils.FlutterError()) >= 3) {
                if (z) {
                    iCoerceAtMost = RangesKt.coerceAtLeast(this.ColorUtilsCompanion - iColorUtils, this.ColorUtils.FlutterError());
                } else {
                    iCoerceAtMost = RangesKt.coerceAtMost(this.ColorUtilsCompanion + iColorUtils, this.ColorUtils.FlutterError());
                }
                this.ColorUtils.IsEnabledMessage(scrollScope, iCoerceAtMost, 0);
            }
            int iIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
            int iIsEnabledMessageCompanion = this.WakelockPlusApiCompanion.Messages_gKt.IsEnabledMessageCompanion();
            int i2 = this.ColorUtilsCompanion;
            float f = iIsEnabledMessage;
            float fColorUtils = this.WakelockPlusApiCompanion.Messages_gKt.ColorUtils();
            float f2 = ((i2 * iIsEnabledMessage) - (iIsEnabledMessageCompanion * iIsEnabledMessage)) + this.IsEnabledMessage;
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            this.IsEnabledMessageCompanion = 1;
            if (SuspendAnimationKt.IsEnabledMessage(0.0f, f2 - (f * fColorUtils), this.FlutterError, new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.pager.PagerState$animateScrollToPage$3$1.3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Float f3, Float f4) {
                    ColorUtils(f3.floatValue(), f4.floatValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(float f3, float f4) {
                    floatRef.element += scrollScope.IsEnabledMessageCompanion(f3 - floatRef.element);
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
        return ((PagerState$animateScrollToPage$3$1) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PagerState$animateScrollToPage$3$1 pagerState$animateScrollToPage$3$1 = new PagerState$animateScrollToPage$3$1(this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage, this.FlutterError, continuation);
        pagerState$animateScrollToPage$3$1.ToggleMessage = obj;
        return pagerState$animateScrollToPage$3$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerState$animateScrollToPage$3$1(PagerState pagerState, int i, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i2, AnimationSpec<Float> animationSpec, Continuation<? super PagerState$animateScrollToPage$3$1> continuation) {
        super(2, continuation);
        this.WakelockPlusApiCompanion = pagerState;
        this.ColorUtilsCompanion = i;
        this.ColorUtils = lazyLayoutAnimateScrollScope;
        this.IsEnabledMessage = i2;
        this.FlutterError = animationSpec;
    }
}
