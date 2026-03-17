package androidx.compose.runtime;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0017\u0010\u0004\u001a\u0013\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0017\u0010\u0004\u001a\u0013\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0007\u0010\u0006\"\u0015\u0010\u000b\u001a\u00020\t*\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\n"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "p0", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessage", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/compose/runtime/MonotonicFrameClock;", "(Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/runtime/MonotonicFrameClock;", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MonotonicFrameClockKt {
    public static final <R> Object IsEnabledMessage(Function1<? super Long, ? extends R> function1, Continuation<? super R> continuation) {
        return IsEnabledMessageCompanion(continuation.getFlutterError()).FlutterError(function1, continuation);
    }

    public static final <R> Object IsEnabledMessageCompanion(final Function1<? super Long, ? extends R> function1, Continuation<? super R> continuation) {
        return IsEnabledMessageCompanion(continuation.getFlutterError()).FlutterError(new Function1<Long, R>() { // from class: androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2
            public final R IsEnabledMessageCompanion(long j) {
                return function1.invoke(Long.valueOf(j / 1000000));
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Long l) {
                return IsEnabledMessageCompanion(l.longValue());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        }, continuation);
    }

    public static final MonotonicFrameClock IsEnabledMessageCompanion(CoroutineContext coroutineContext) {
        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) coroutineContext.get(MonotonicFrameClock.INSTANCE);
        if (monotonicFrameClock != null) {
            return monotonicFrameClock;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }
}
