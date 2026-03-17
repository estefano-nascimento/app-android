package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.Volatile;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.DefaultExecutorKt;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001(B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0097Aø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\n\u0010\u0018\u001a\u00060\tj\u0002`\nH\u0016J-\u0010\u0019\u001a\u00020\u00112\n\u0010\u0018\u001a\u00060\tj\u0002`\n2\u0016\u0010\u001a\u001a\u0012\u0012\b\u0012\u00060\u001cR\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u001bH\u0082\bJ\u001c\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\n\u0010\u0018\u001a\u00060\tj\u0002`\nH\u0017J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00132\n\u0010\u0018\u001a\u00060\tj\u0002`\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096\u0001J\u0010\u0010!\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\"\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0002J\u001f\u0010#\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00132\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110%H\u0096\u0001J\b\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\u0012\u0010\r\u001a\u00060\u000ej\u0002`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lkotlinx/coroutines/internal/LimitedDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/Delay;", "dispatcher", "parallelism", "", "(Lkotlinx/coroutines/CoroutineDispatcher;I)V", "queue", "Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "runningWorkers", "Lkotlinx/atomicfu/AtomicInt;", "workerAllocationLock", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "delay", "", "time", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "dispatchInternal", "startWorker", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/LimitedDispatcher$Worker;", "dispatchYield", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "limitedParallelism", "obtainTaskOrDeallocateWorker", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "tryAllocateWorker", "", "Worker", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LimitedDispatcher extends CoroutineDispatcher implements Delay {
    private static final AtomicIntegerFieldUpdater ColorUtilsCompanion = AtomicIntegerFieldUpdater.newUpdater(LimitedDispatcher.class, "runningWorkers");
    private final int ColorUtils;
    private final LockFreeTaskQueue<Runnable> FlutterError;
    private final /* synthetic */ Delay IsEnabledMessage;
    private final CoroutineDispatcher IsEnabledMessageCompanion;
    private final Object WakelockPlusApi;

    @Volatile
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public LimitedDispatcher(CoroutineDispatcher coroutineDispatcher, int i) {
        this.IsEnabledMessageCompanion = coroutineDispatcher;
        this.ColorUtils = i;
        Delay delay = coroutineDispatcher instanceof Delay ? (Delay) coroutineDispatcher : null;
        this.IsEnabledMessage = delay == null ? DefaultExecutorKt.FlutterError() : delay;
        this.FlutterError = new LockFreeTaskQueue<>();
        this.WakelockPlusApi = new Object();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final CoroutineDispatcher limitedParallelism(int parallelism) {
        LimitedDispatcherKt.IsEnabledMessageCompanion(parallelism);
        if (parallelism >= this.ColorUtils) {
            return this;
        }
        return super.limitedParallelism(parallelism);
    }

    public final Runnable IsEnabledMessageCompanion() {
        while (true) {
            Runnable runnableIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
            if (runnableIsEnabledMessageCompanion != null) {
                return runnableIsEnabledMessageCompanion;
            }
            synchronized (this.WakelockPlusApi) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ColorUtilsCompanion;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                long j = LockFreeTaskQueueCore.IsEnabledMessage.get((LockFreeTaskQueueCore) LockFreeTaskQueue.ColorUtils.get(this.FlutterError));
                if (((((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823) == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lkotlinx/coroutines/internal/LimitedDispatcher$Worker;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "p0", "<init>", "(Lkotlinx/coroutines/internal/LimitedDispatcher;Ljava/lang/Runnable;)V", "", "run", "()V", "IsEnabledMessageCompanion", "Ljava/lang/Runnable;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class Worker implements Runnable {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private Runnable ColorUtils;

        public Worker(Runnable runnable) {
            this.ColorUtils = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = 0;
            while (true) {
                try {
                    this.ColorUtils.run();
                } catch (Throwable th) {
                    CoroutineExceptionHandlerKt.ColorUtils(EmptyCoroutineContext.INSTANCE, th);
                }
                Runnable runnableIsEnabledMessageCompanion = LimitedDispatcher.this.IsEnabledMessageCompanion();
                if (runnableIsEnabledMessageCompanion == null) {
                    return;
                }
                this.ColorUtils = runnableIsEnabledMessageCompanion;
                i++;
                if (i >= 16 && LimitedDispatcher.this.IsEnabledMessageCompanion.isDispatchNeeded(LimitedDispatcher.this)) {
                    LimitedDispatcher.this.IsEnabledMessageCompanion.dispatch(LimitedDispatcher.this, this);
                    return;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext context, Runnable block) {
        Runnable runnableIsEnabledMessageCompanion;
        this.FlutterError.ColorUtils(block);
        if (ColorUtilsCompanion.get(this) >= this.ColorUtils || !ColorUtilsCompanion() || (runnableIsEnabledMessageCompanion = IsEnabledMessageCompanion()) == null) {
            return;
        }
        this.IsEnabledMessageCompanion.dispatch(this, new Worker(runnableIsEnabledMessageCompanion));
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatchYield(CoroutineContext context, Runnable block) {
        Runnable runnableIsEnabledMessageCompanion;
        this.FlutterError.ColorUtils(block);
        if (ColorUtilsCompanion.get(this) >= this.ColorUtils || !ColorUtilsCompanion() || (runnableIsEnabledMessageCompanion = IsEnabledMessageCompanion()) == null) {
            return;
        }
        this.IsEnabledMessageCompanion.dispatchYield(this, new Worker(runnableIsEnabledMessageCompanion));
    }

    private final boolean ColorUtilsCompanion() {
        synchronized (this.WakelockPlusApi) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ColorUtilsCompanion;
            if (atomicIntegerFieldUpdater.get(this) >= this.ColorUtils) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.Delay
    public final void FlutterError(long j, CancellableContinuation<? super Unit> cancellableContinuation) {
        this.IsEnabledMessage.FlutterError(j, cancellableContinuation);
    }

    @Override // kotlinx.coroutines.Delay
    public final DisposableHandle IsEnabledMessageCompanion(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return this.IsEnabledMessage.IsEnabledMessageCompanion(j, runnable, coroutineContext);
    }
}
