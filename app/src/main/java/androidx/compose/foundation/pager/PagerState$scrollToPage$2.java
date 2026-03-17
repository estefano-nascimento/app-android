package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.ui.layout.Remeasurement;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PagerState.kt", FlutterError = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {438}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PagerState$scrollToPage$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PagerState ColorUtils;
    final /* synthetic */ float FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.IsEnabledMessage = 1;
            if (PagerState.IsEnabledMessageCompanion(this.ColorUtils, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        float f = this.FlutterError;
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            StringBuilder sb = new StringBuilder("pageOffsetFraction ");
            sb.append(f);
            sb.append(" is not within the range -0.5 to 0.5");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int iIsEnabledMessage = PagerState.IsEnabledMessage(this.ColorUtils, this.IsEnabledMessageCompanion);
        PagerState pagerState = this.ColorUtils;
        float f2 = this.FlutterError;
        PagerScrollPosition pagerScrollPosition = pagerState.Messages_gKt;
        pagerScrollPosition.ColorUtils(iIsEnabledMessage);
        pagerScrollPosition.IsEnabledMessageCompanion.IsEnabledMessage(iIsEnabledMessage);
        if (Math.abs(f2) == 0.0f) {
            f2 = 0.0f;
        }
        pagerScrollPosition.FlutterError(f2);
        pagerScrollPosition.ColorUtilsCompanion = null;
        Remeasurement remeasurementWakelockPlusApiCompanioncodec2 = pagerState.WakelockPlusApiCompanioncodec2();
        if (remeasurementWakelockPlusApiCompanioncodec2 != null) {
            remeasurementWakelockPlusApiCompanioncodec2.ToggleMessage();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(ScrollScope scrollScope, Continuation<? super Unit> continuation) {
        return ((PagerState$scrollToPage$2) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PagerState$scrollToPage$2(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerState$scrollToPage$2(PagerState pagerState, float f, int i, Continuation<? super PagerState$scrollToPage$2> continuation) {
        super(2, continuation);
        this.ColorUtils = pagerState;
        this.FlutterError = f;
        this.IsEnabledMessageCompanion = i;
    }
}
