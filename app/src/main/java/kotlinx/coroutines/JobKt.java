package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"kotlinx/coroutines/JobKt__FutureKt", "kotlinx/coroutines/JobKt__JobKt"}, k = 4, mv = {1, 8, 0}, xi = 48)
public final class JobKt {
    public static final void ColorUtils(CancellableContinuation<?> cancellableContinuation, Future<?> future) {
        JobKt__FutureKt.ColorUtils(cancellableContinuation, future);
    }

    public static final void ColorUtils(Job job) {
        JobKt__JobKt.ColorUtils(job);
    }

    public static final Job ColorUtilsCompanion(CoroutineContext coroutineContext) {
        return JobKt__JobKt.ColorUtilsCompanion(coroutineContext);
    }

    public static final DisposableHandle FlutterError(Job job, DisposableHandle disposableHandle) {
        return JobKt__JobKt.FlutterError(job, disposableHandle);
    }

    public static final void FlutterError(CoroutineContext coroutineContext) {
        JobKt__JobKt.FlutterError(coroutineContext);
    }

    public static final void FlutterError(CoroutineContext coroutineContext, CancellationException cancellationException) {
        JobKt__JobKt.FlutterError(coroutineContext, cancellationException);
    }

    public static final CompletableJob IsEnabledMessage(Job job) {
        return JobKt__JobKt.IsEnabledMessage(job);
    }

    public static final void IsEnabledMessage(CoroutineContext coroutineContext, CancellationException cancellationException) {
        JobKt__JobKt.IsEnabledMessage(coroutineContext, cancellationException);
    }

    public static final void IsEnabledMessage(Job job, String str, Throwable th) {
        JobKt__JobKt.IsEnabledMessage(job, str, th);
    }

    public static final boolean IsEnabledMessage(CoroutineContext coroutineContext) {
        return JobKt__JobKt.IsEnabledMessage(coroutineContext);
    }

    public static final Object IsEnabledMessageCompanion(Job job, Continuation<? super Unit> continuation) {
        return JobKt__JobKt.IsEnabledMessageCompanion(job, continuation);
    }
}
