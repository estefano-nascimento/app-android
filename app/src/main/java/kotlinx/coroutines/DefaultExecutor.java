package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.EventLoopImplBase;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00062\n\u0010\u000b\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0013\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005R\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\f\u001a\u00020\b8UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n"}, d2 = {"Lkotlinx/coroutines/DefaultExecutor;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "<init>", "()V", "", "ToggleMessageCompanion", "Ljava/lang/Thread;", "WakelockPlusApiCompanion", "()Ljava/lang/Thread;", "p0", "ColorUtilsCompanion", "(Ljava/lang/Runnable;)V", "", "p1", "Lkotlin/coroutines/CoroutineContext;", "p2", "Lkotlinx/coroutines/DisposableHandle;", "IsEnabledMessageCompanion", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/DisposableHandle;", "", "WakelockPlusApi", "()Z", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "run", "ColorUtils", "J", "FlutterError", "_thread", "Ljava/lang/Thread;", "", "debugStatus", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultExecutor extends EventLoopImplBase implements Runnable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final long FlutterError;
    public static final DefaultExecutor INSTANCE;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    private DefaultExecutor() {
    }

    static {
        Long l;
        DefaultExecutor defaultExecutor = new DefaultExecutor();
        INSTANCE = defaultExecutor;
        DefaultExecutor defaultExecutor2 = defaultExecutor;
        defaultExecutor2.IsEnabledMessage++;
        defaultExecutor2.IsEnabledMessageCompanion = true;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        FlutterError = timeUnit.toNanos(l.longValue());
    }

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    protected final Thread getColorUtils() {
        Thread thread = _thread;
        return thread == null ? WakelockPlusApiCompanion() : thread;
    }

    @Override // kotlinx.coroutines.EventLoopImplBase, kotlinx.coroutines.EventLoop
    public final void ColorUtils() {
        debugStatus = 4;
        super.ColorUtils();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zFlutterError;
        Thread thread;
        ThreadLocalEventLoop threadLocalEventLoop = ThreadLocalEventLoop.INSTANCE;
        ThreadLocalEventLoop.IsEnabledMessage(this);
        AbstractTimeSourceKt.ColorUtils();
        try {
            if (!WakelockPlusApi()) {
                if (zFlutterError) {
                    return;
                }
                if (thread == null) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                if (jIsEnabledMessageCompanion == Long.MAX_VALUE) {
                    AbstractTimeSource abstractTimeSourceColorUtils = AbstractTimeSourceKt.ColorUtils();
                    long jIsEnabledMessage = abstractTimeSourceColorUtils != null ? abstractTimeSourceColorUtils.IsEnabledMessage() : System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = FlutterError + jIsEnabledMessage;
                    }
                    long j2 = j - jIsEnabledMessage;
                    if (j2 <= 0) {
                        _thread = null;
                        ToggleMessageCompanion();
                        AbstractTimeSourceKt.ColorUtils();
                        if (FlutterError() || _thread != null) {
                            return;
                        }
                        WakelockPlusApiCompanion();
                        return;
                    }
                    jIsEnabledMessageCompanion = RangesKt.coerceAtMost(jIsEnabledMessageCompanion, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jIsEnabledMessageCompanion > 0) {
                    int i = debugStatus;
                    if (i == 2 || i == 3) {
                        break;
                    }
                    if ((AbstractTimeSourceKt.ColorUtils() != null ? Unit.INSTANCE : null) == null) {
                        LockSupport.parkNanos(this, jIsEnabledMessageCompanion);
                    }
                }
            }
            _thread = null;
            ToggleMessageCompanion();
            AbstractTimeSourceKt.ColorUtils();
            if (FlutterError() || _thread != null) {
                return;
            }
            WakelockPlusApiCompanion();
        } finally {
            _thread = null;
            ToggleMessageCompanion();
            AbstractTimeSourceKt.ColorUtils();
            if (!FlutterError() && _thread == null) {
                WakelockPlusApiCompanion();
            }
        }
    }

    private final Thread WakelockPlusApiCompanion() {
        Thread thread;
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    private final void ToggleMessageCompanion() {
        synchronized (this) {
            int i = debugStatus;
            if (i == 2 || i == 3) {
                debugStatus = 3;
                ToggleMessage();
                Intrinsics.checkNotNull(this, "");
                notifyAll();
            }
        }
    }

    private final boolean WakelockPlusApi() {
        synchronized (this) {
            int i = debugStatus;
            if (i == 2 || i == 3) {
                return false;
            }
            debugStatus = 1;
            Intrinsics.checkNotNull(this, "");
            notifyAll();
            return true;
        }
    }

    @Override // kotlinx.coroutines.EventLoopImplBase
    public final void ColorUtilsCompanion(Runnable p0) {
        if (debugStatus != 4) {
            super.ColorUtilsCompanion(p0);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.EventLoopImplBase, kotlinx.coroutines.Delay
    public final DisposableHandle IsEnabledMessageCompanion(long p0, Runnable p1, CoroutineContext p2) {
        long jFlutterError = EventLoop_commonKt.FlutterError(p0);
        if (jFlutterError < DurationKt.MAX_MILLIS) {
            AbstractTimeSource abstractTimeSourceColorUtils = AbstractTimeSourceKt.ColorUtils();
            long jIsEnabledMessage = abstractTimeSourceColorUtils != null ? abstractTimeSourceColorUtils.IsEnabledMessage() : System.nanoTime();
            EventLoopImplBase.DelayedRunnableTask delayedRunnableTask = new EventLoopImplBase.DelayedRunnableTask(jFlutterError + jIsEnabledMessage, p1);
            IsEnabledMessage(jIsEnabledMessage, delayedRunnableTask);
            return delayedRunnableTask;
        }
        return NonDisposableHandle.INSTANCE;
    }

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    protected final void IsEnabledMessageCompanion(long p0, EventLoopImplBase.DelayedTask p1) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }
}
