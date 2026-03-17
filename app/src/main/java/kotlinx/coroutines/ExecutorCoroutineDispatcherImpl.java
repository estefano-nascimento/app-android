package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ConcurrentKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\n2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00172\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00172\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J5\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010#*\u00020\"2\n\u0010\u0004\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u001a\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\u0006\n\u0004\b&\u0010'"}, d2 = {"Lkotlinx/coroutines/ExecutorCoroutineDispatcherImpl;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Delay;", "Ljava/util/concurrent/Executor;", "p0", "<init>", "(Ljava/util/concurrent/Executor;)V", "", "close", "()V", "Lkotlin/coroutines/CoroutineContext;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "p1", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "p2", "Lkotlinx/coroutines/DisposableHandle;", "IsEnabledMessageCompanion", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/CancellableContinuation;", "FlutterError", "(JLkotlinx/coroutines/CancellableContinuation;)V", "", "toString", "()Ljava/lang/String;", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/ScheduledFuture;", "IsEnabledMessage", "(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;J)Ljava/util/concurrent/ScheduledFuture;", "ColorUtilsCompanion", "Ljava/util/concurrent/Executor;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ExecutorCoroutineDispatcherImpl extends ExecutorCoroutineDispatcher implements Delay {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Executor IsEnabledMessageCompanion;

    public ExecutorCoroutineDispatcherImpl(Executor executor) {
        this.IsEnabledMessageCompanion = executor;
        ConcurrentKt.ColorUtilsCompanion(executor);
    }

    private static ScheduledFuture<?> IsEnabledMessage(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            JobKt.FlutterError(coroutineContext, ExceptionsKt.IsEnabledMessage("The task was rejected", e));
            return null;
        }
    }

    public final boolean equals(Object p0) {
        return (p0 instanceof ExecutorCoroutineDispatcherImpl) && ((ExecutorCoroutineDispatcherImpl) p0).IsEnabledMessageCompanion == this.IsEnabledMessageCompanion;
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.IsEnabledMessageCompanion;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext p0, Runnable p1) {
        Runnable runnableIsEnabledMessageCompanion;
        try {
            Executor executor = this.IsEnabledMessageCompanion;
            AbstractTimeSource abstractTimeSourceColorUtils = AbstractTimeSourceKt.ColorUtils();
            if (abstractTimeSourceColorUtils == null || (runnableIsEnabledMessageCompanion = abstractTimeSourceColorUtils.IsEnabledMessageCompanion()) == null) {
                runnableIsEnabledMessageCompanion = p1;
            }
            executor.execute(runnableIsEnabledMessageCompanion);
        } catch (RejectedExecutionException e) {
            AbstractTimeSourceKt.ColorUtils();
            JobKt.FlutterError(p0, ExceptionsKt.IsEnabledMessage("The task was rejected", e));
            Dispatchers.IsEnabledMessageCompanion().dispatch(p0, p1);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.IsEnabledMessageCompanion);
    }

    @Override // kotlinx.coroutines.Delay
    public final DisposableHandle IsEnabledMessageCompanion(long p0, Runnable p1, CoroutineContext p2) {
        Executor executor = this.IsEnabledMessageCompanion;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        ScheduledFuture<?> scheduledFutureIsEnabledMessage = scheduledExecutorService != null ? IsEnabledMessage(scheduledExecutorService, p1, p2, p0) : null;
        if (scheduledFutureIsEnabledMessage != null) {
            return new DisposableFutureHandle(scheduledFutureIsEnabledMessage);
        }
        return DefaultExecutor.INSTANCE.IsEnabledMessageCompanion(p0, p1, p2);
    }

    @Override // kotlinx.coroutines.Delay
    public final void FlutterError(long p0, CancellableContinuation<? super Unit> p1) {
        Executor executor = this.IsEnabledMessageCompanion;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        ScheduledFuture<?> scheduledFutureIsEnabledMessage = scheduledExecutorService != null ? IsEnabledMessage(scheduledExecutorService, new ResumeUndispatchedRunnable(this, p1), p1.getColorUtilsCompanion(), p0) : null;
        if (scheduledFutureIsEnabledMessage != null) {
            JobKt.ColorUtils(p1, scheduledFutureIsEnabledMessage);
        } else {
            DefaultExecutor.INSTANCE.FlutterError(p0, p1);
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final String toString() {
        return this.IsEnabledMessageCompanion.toString();
    }
}
