package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class YieldKt {
    public static final Object IsEnabledMessageCompanion(Continuation<? super Unit> continuation) {
        Object coroutine_suspended;
        CoroutineContext flutterError = continuation.get$context();
        JobKt.FlutterError(flutterError);
        Continuation continuationIntercepted = IntrinsicsKt.intercepted(continuation);
        DispatchedContinuation dispatchedContinuation = continuationIntercepted instanceof DispatchedContinuation ? (DispatchedContinuation) continuationIntercepted : null;
        if (dispatchedContinuation == null) {
            coroutine_suspended = Unit.INSTANCE;
        } else {
            if (dispatchedContinuation.WakelockPlusApi.isDispatchNeeded(flutterError)) {
                dispatchedContinuation.IsEnabledMessage = Unit.INSTANCE;
                dispatchedContinuation.IsEnabledMessageCompanion = 1;
                dispatchedContinuation.WakelockPlusApi.dispatchYield(flutterError, dispatchedContinuation);
            } else {
                YieldContext yieldContext = new YieldContext();
                CoroutineContext coroutineContextPlus = flutterError.plus(yieldContext);
                dispatchedContinuation.IsEnabledMessage = Unit.INSTANCE;
                dispatchedContinuation.IsEnabledMessageCompanion = 1;
                dispatchedContinuation.WakelockPlusApi.dispatchYield(coroutineContextPlus, dispatchedContinuation);
                if (yieldContext.ColorUtilsCompanion && !DispatchedContinuationKt.IsEnabledMessageCompanion(dispatchedContinuation)) {
                    coroutine_suspended = Unit.INSTANCE;
                }
            }
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }
}
