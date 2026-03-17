package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00020\u00012\u00020\u0002:\u00043456B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001aH\u0002J\u001a\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\n\u0010\u001e\u001a\u00060\u0019j\u0002`\u001aJ\u0014\u0010\u001f\u001a\u00020\u00172\n\u0010 \u001a\u00060\u0019j\u0002`\u001aH\u0016J\u0014\u0010!\u001a\u00020\f2\n\u0010 \u001a\u00060\u0019j\u0002`\u001aH\u0002J\b\u0010\"\u001a\u00020\u0013H\u0016J\b\u0010#\u001a\u00020\u0017H\u0002J\b\u0010$\u001a\u00020\u0017H\u0004J\u0016\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(J\u0018\u0010)\u001a\u00020*2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(H\u0002J\u001c\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00132\n\u0010\u001e\u001a\u00060\u0019j\u0002`\u001aH\u0004J\u001e\u0010.\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u00132\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001700H\u0016J\u0010\u00101\u001a\u00020\f2\u0006\u0010 \u001a\u00020(H\u0002J\b\u00102\u001a\u00020\u0017H\u0016R\u0011\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004R\t\u0010\u0007\u001a\u00020\bX\u0082\u0004R\u0011\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005X\u0082\u0004R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u00067"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase;", "Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/Delay;", "()V", "_delayed", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "_isCompleted", "Lkotlinx/atomicfu/AtomicBoolean;", "_queue", "", "value", "", "isCompleted", "()Z", "setCompleted", "(Z)V", "isEmpty", "nextTime", "", "getNextTime", "()J", "closeQueue", "", "dequeue", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dispatch", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "enqueue", "task", "enqueueImpl", "processNextEvent", "rescheduleAllDelayed", "resetAll", "schedule", "now", "delayedTask", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "scheduleImpl", "", "scheduleInvokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "shouldUnpark", "shutdown", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTask", "DelayedTaskQueue", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class EventLoopImplBase extends EventLoopImplPlatform implements Delay {

    @Volatile
    private volatile Object _delayed;

    @Volatile
    private volatile int _isCompleted = 0;

    @Volatile
    private volatile Object _queue;
    private static final AtomicReferenceFieldUpdater WakelockPlusApi = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_queue");
    private static final AtomicReferenceFieldUpdater ColorUtils = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_delayed");
    private static final AtomicIntegerFieldUpdater FlutterError = AtomicIntegerFieldUpdater.newUpdater(EventLoopImplBase.class, "_isCompleted");

    public static final /* synthetic */ boolean IsEnabledMessageCompanion(EventLoopImplBase eventLoopImplBase) {
        return FlutterError.get(eventLoopImplBase) != 0;
    }

    public DisposableHandle IsEnabledMessageCompanion(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return Delay.DefaultImpls.ColorUtilsCompanion(j, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.EventLoop
    protected final boolean FlutterError() {
        ArrayDeque<DispatchedTask<?>> arrayDeque = this.ColorUtilsCompanion;
        if (!(arrayDeque != null ? arrayDeque.isEmpty() : true)) {
            return false;
        }
        DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) ColorUtils.get(this);
        if (delayedTaskQueue != null && ThreadSafeHeap.ColorUtils.get(delayedTaskQueue) != 0) {
            return false;
        }
        Object obj = WakelockPlusApi.get(this);
        if (obj == null) {
            return true;
        }
        return obj instanceof LockFreeTaskQueueCore ? ((LockFreeTaskQueueCore) obj).IsEnabledMessageCompanion() : obj == EventLoop_commonKt.ColorUtilsCompanion;
    }

    @Override // kotlinx.coroutines.EventLoop
    protected final long IsEnabledMessage() {
        DelayedTask delayedTaskIsEnabledMessage;
        if (super.IsEnabledMessage() == 0) {
            return 0L;
        }
        Object obj = WakelockPlusApi.get(this);
        if (obj != null) {
            if (!(obj instanceof LockFreeTaskQueueCore)) {
                return obj == EventLoop_commonKt.ColorUtilsCompanion ? Long.MAX_VALUE : 0L;
            }
            if (!((LockFreeTaskQueueCore) obj).IsEnabledMessageCompanion()) {
                return 0L;
            }
        }
        DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) ColorUtils.get(this);
        if (delayedTaskQueue == null || (delayedTaskIsEnabledMessage = delayedTaskQueue.IsEnabledMessage()) == null) {
            return Long.MAX_VALUE;
        }
        long j = delayedTaskIsEnabledMessage.IsEnabledMessageCompanion;
        AbstractTimeSource abstractTimeSourceColorUtils = AbstractTimeSourceKt.ColorUtils();
        return RangesKt.coerceAtLeast(j - (abstractTimeSourceColorUtils != null ? abstractTimeSourceColorUtils.IsEnabledMessage() : System.nanoTime()), 0L);
    }

    @Override // kotlinx.coroutines.EventLoop
    public void ColorUtils() {
        DelayedTask delayedTaskFlutterError;
        ThreadLocalEventLoop threadLocalEventLoop = ThreadLocalEventLoop.INSTANCE;
        ThreadLocalEventLoop.IsEnabledMessageCompanion();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = FlutterError;
        atomicIntegerFieldUpdater.set(this, 1);
        if (DebugKt.IsEnabledMessage() && atomicIntegerFieldUpdater.get(this) == 0) {
            throw new AssertionError();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = WakelockPlusApi;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (obj instanceof LockFreeTaskQueueCore) {
                    ((LockFreeTaskQueueCore) obj).ColorUtilsCompanion();
                    break;
                } else {
                    if (obj == EventLoop_commonKt.ColorUtilsCompanion) {
                        break;
                    }
                    LockFreeTaskQueueCore lockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
                    Intrinsics.checkNotNull(obj, "");
                    lockFreeTaskQueueCore.IsEnabledMessageCompanion((Runnable) obj);
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(WakelockPlusApi, this, obj, lockFreeTaskQueueCore)) {
                        break;
                    }
                }
            } else if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(WakelockPlusApi, this, null, EventLoop_commonKt.ColorUtilsCompanion)) {
                break;
            }
        }
        while (IsEnabledMessageCompanion() <= 0) {
        }
        AbstractTimeSource abstractTimeSourceColorUtils = AbstractTimeSourceKt.ColorUtils();
        long jIsEnabledMessage = abstractTimeSourceColorUtils != null ? abstractTimeSourceColorUtils.IsEnabledMessage() : System.nanoTime();
        while (true) {
            DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) ColorUtils.get(this);
            if (delayedTaskQueue == null || (delayedTaskFlutterError = delayedTaskQueue.FlutterError()) == null) {
                return;
            } else {
                IsEnabledMessageCompanion(jIsEnabledMessage, delayedTaskFlutterError);
            }
        }
    }

    @Override // kotlinx.coroutines.Delay
    public final void FlutterError(long j, CancellableContinuation<? super Unit> cancellableContinuation) {
        long jFlutterError = EventLoop_commonKt.FlutterError(j);
        if (jFlutterError < DurationKt.MAX_MILLIS) {
            AbstractTimeSource abstractTimeSourceColorUtils = AbstractTimeSourceKt.ColorUtils();
            long jIsEnabledMessage = abstractTimeSourceColorUtils != null ? abstractTimeSourceColorUtils.IsEnabledMessage() : System.nanoTime();
            DelayedResumeTask delayedResumeTask = new DelayedResumeTask(jFlutterError + jIsEnabledMessage, cancellableContinuation);
            IsEnabledMessage(jIsEnabledMessage, delayedResumeTask);
            CancellableContinuationKt.FlutterError(cancellableContinuation, delayedResumeTask);
        }
    }

    @Override // kotlinx.coroutines.EventLoop
    public final long IsEnabledMessageCompanion() {
        DelayedTask delayedTaskIsEnabledMessage;
        DispatchedTask<?> dispatchedTaskRemoveFirstOrNull;
        ArrayDeque<DispatchedTask<?>> arrayDeque = this.ColorUtilsCompanion;
        if (arrayDeque == null || (dispatchedTaskRemoveFirstOrNull = arrayDeque.removeFirstOrNull()) == null) {
            DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) ColorUtils.get(this);
            Runnable runnable = null;
            if (delayedTaskQueue != null && ThreadSafeHeap.ColorUtils.get(delayedTaskQueue) != 0) {
                AbstractTimeSource abstractTimeSourceColorUtils = AbstractTimeSourceKt.ColorUtils();
                long jIsEnabledMessage = abstractTimeSourceColorUtils != null ? abstractTimeSourceColorUtils.IsEnabledMessage() : System.nanoTime();
                do {
                    DelayedTaskQueue delayedTaskQueue2 = delayedTaskQueue;
                    synchronized (delayedTaskQueue2) {
                        Object[] objArr = delayedTaskQueue2.IsEnabledMessageCompanion;
                        Object obj = objArr != null ? objArr[0] : null;
                        if (obj == null) {
                            delayedTaskIsEnabledMessage = null;
                        } else {
                            DelayedTask delayedTask = (DelayedTask) obj;
                            delayedTaskIsEnabledMessage = (jIsEnabledMessage - delayedTask.IsEnabledMessageCompanion < 0 || !FlutterError(delayedTask)) ? null : delayedTaskQueue2.IsEnabledMessage(0);
                        }
                    }
                } while (delayedTaskIsEnabledMessage != null);
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = WakelockPlusApi;
            while (true) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 == null) {
                    break;
                }
                if (obj2 instanceof LockFreeTaskQueueCore) {
                    Intrinsics.checkNotNull(obj2, "");
                    LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) obj2;
                    Object objFlutterError = lockFreeTaskQueueCore.FlutterError();
                    if (objFlutterError != LockFreeTaskQueueCore.IsEnabledMessageCompanion) {
                        runnable = (Runnable) objFlutterError;
                        break;
                    }
                    AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(WakelockPlusApi, this, obj2, lockFreeTaskQueueCore.IsEnabledMessageCompanion(lockFreeTaskQueueCore.ColorUtils()));
                } else {
                    if (obj2 == EventLoop_commonKt.ColorUtilsCompanion) {
                        break;
                    }
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(WakelockPlusApi, this, obj2, null)) {
                        Intrinsics.checkNotNull(obj2, "");
                        runnable = (Runnable) obj2;
                        break;
                    }
                }
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            return IsEnabledMessage();
        }
        dispatchedTaskRemoveFirstOrNull.run();
        return 0L;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext context, Runnable block) {
        ColorUtilsCompanion(block);
    }

    public void ColorUtilsCompanion(Runnable runnable) {
        if (FlutterError(runnable)) {
            Messages_gKt();
        } else {
            DefaultExecutor.INSTANCE.ColorUtilsCompanion(runnable);
        }
    }

    private final boolean FlutterError(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = WakelockPlusApi;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (FlutterError.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(WakelockPlusApi, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof LockFreeTaskQueueCore) {
                Intrinsics.checkNotNull(obj, "");
                LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) obj;
                int iIsEnabledMessageCompanion = lockFreeTaskQueueCore.IsEnabledMessageCompanion(runnable);
                if (iIsEnabledMessageCompanion == 0) {
                    return true;
                }
                if (iIsEnabledMessageCompanion == 1) {
                    AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(WakelockPlusApi, this, obj, lockFreeTaskQueueCore.IsEnabledMessageCompanion(lockFreeTaskQueueCore.ColorUtils()));
                } else if (iIsEnabledMessageCompanion == 2) {
                    return false;
                }
            } else {
                if (obj == EventLoop_commonKt.ColorUtilsCompanion) {
                    return false;
                }
                LockFreeTaskQueueCore lockFreeTaskQueueCore2 = new LockFreeTaskQueueCore(8, true);
                Intrinsics.checkNotNull(obj, "");
                lockFreeTaskQueueCore2.IsEnabledMessageCompanion((Runnable) obj);
                lockFreeTaskQueueCore2.IsEnabledMessageCompanion(runnable);
                if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(WakelockPlusApi, this, obj, lockFreeTaskQueueCore2)) {
                    return true;
                }
            }
        }
    }

    protected final void ToggleMessage() {
        WakelockPlusApi.set(this, null);
        ColorUtils.set(this, null);
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR0\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u0014\u0010\u001eR\"\u0010\u001c\u001a\u00020\u00138\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b \u0010\"R\u0016\u0010%\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "p0", "<init>", "(J)V", "", "dispose", "()V", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "p1", "Lkotlinx/coroutines/EventLoopImplBase;", "p2", "", "ColorUtilsCompanion", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;Lkotlinx/coroutines/EventLoopImplBase;)I", "", "toString", "()Ljava/lang/String;", "_heap", "Ljava/lang/Object;", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "ColorUtils", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", "I", "FlutterError", "()I", "(I)V", "IsEnabledMessage", "J", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class DelayedTask implements Runnable, Comparable<DelayedTask>, DisposableHandle, ThreadSafeHeapNode {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private int ColorUtils = -1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public long IsEnabledMessageCompanion;
        private volatile Object _heap;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(DelayedTask delayedTask) {
            long j = this.IsEnabledMessageCompanion - delayedTask.IsEnabledMessageCompanion;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public DelayedTask(long j) {
            this.IsEnabledMessageCompanion = j;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        public final ThreadSafeHeap<?> ColorUtils() {
            Object obj = this._heap;
            if (obj instanceof ThreadSafeHeap) {
                return (ThreadSafeHeap) obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        public final void ColorUtilsCompanion(ThreadSafeHeap<?> threadSafeHeap) {
            if (this._heap == EventLoop_commonKt.IsEnabledMessageCompanion) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = threadSafeHeap;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Delayed[nanos=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(']');
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v3, types: [T extends kotlinx.coroutines.internal.ThreadSafeHeapNode & java.lang.Comparable<? super T>[], kotlinx.coroutines.internal.ThreadSafeHeapNode[]] */
        /* JADX WARN: Type inference failed for: r12v6, types: [T extends kotlinx.coroutines.internal.ThreadSafeHeapNode & java.lang.Comparable<? super T>[], kotlinx.coroutines.internal.ThreadSafeHeapNode[]] */
        public final int ColorUtilsCompanion(long p0, DelayedTaskQueue p1, EventLoopImplBase p2) {
            Object[] objArr;
            synchronized (this) {
                if (this._heap == EventLoop_commonKt.IsEnabledMessageCompanion) {
                    return 2;
                }
                DelayedTaskQueue delayedTaskQueue = p1;
                synchronized (delayedTaskQueue) {
                    Object[] objArr2 = delayedTaskQueue.IsEnabledMessageCompanion;
                    DelayedTask delayedTask = (DelayedTask) (objArr2 != null ? objArr2[0] : null);
                    if (EventLoopImplBase.IsEnabledMessageCompanion(p2)) {
                        return 1;
                    }
                    if (delayedTask == null) {
                        p1.ColorUtilsCompanion = p0;
                    } else {
                        long j = delayedTask.IsEnabledMessageCompanion;
                        if (j - p0 < 0) {
                            p0 = j;
                        }
                        if (p0 - p1.ColorUtilsCompanion > 0) {
                            p1.ColorUtilsCompanion = p0;
                        }
                    }
                    if (this.IsEnabledMessageCompanion - p1.ColorUtilsCompanion < 0) {
                        this.IsEnabledMessageCompanion = p1.ColorUtilsCompanion;
                    }
                    DelayedTask delayedTask2 = this;
                    if (DebugKt.IsEnabledMessage() && delayedTask2.ColorUtils() != null) {
                        throw new AssertionError();
                    }
                    delayedTask2.ColorUtilsCompanion(delayedTaskQueue);
                    T[] tArr = delayedTaskQueue.IsEnabledMessageCompanion;
                    if (tArr == 0) {
                        ?? r12 = new ThreadSafeHeapNode[4];
                        delayedTaskQueue.IsEnabledMessageCompanion = r12;
                        objArr = r12;
                    } else {
                        int i = ThreadSafeHeap.ColorUtils.get(delayedTaskQueue);
                        int length = tArr.length;
                        objArr = tArr;
                        if (i >= length) {
                            Object[] objArrCopyOf = Arrays.copyOf(tArr, ThreadSafeHeap.ColorUtils.get(delayedTaskQueue) * 2);
                            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
                            ?? r122 = (ThreadSafeHeapNode[]) objArrCopyOf;
                            delayedTaskQueue.IsEnabledMessageCompanion = r122;
                            objArr = r122;
                        }
                    }
                    int i2 = ThreadSafeHeap.ColorUtils.get(delayedTaskQueue);
                    ThreadSafeHeap.ColorUtils.set(delayedTaskQueue, i2 + 1);
                    objArr[i2] = delayedTask2;
                    delayedTask2.FlutterError(i2);
                    delayedTaskQueue.ColorUtilsCompanion(i2);
                    return 0;
                }
            }
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            synchronized (this) {
                Object obj = this._heap;
                if (obj == EventLoop_commonKt.IsEnabledMessageCompanion) {
                    return;
                }
                DelayedTaskQueue delayedTaskQueue = obj instanceof DelayedTaskQueue ? (DelayedTaskQueue) obj : null;
                if (delayedTaskQueue != null) {
                    delayedTaskQueue.FlutterError(this);
                }
                this._heap = EventLoop_commonKt.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        public final void FlutterError(int i) {
            this.ColorUtils = i;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "", "p0", "Lkotlinx/coroutines/CancellableContinuation;", "", "p1", "<init>", "(Lkotlinx/coroutines/EventLoopImplBase;JLkotlinx/coroutines/CancellableContinuation;)V", "run", "()V", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lkotlinx/coroutines/CancellableContinuation;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class DelayedResumeTask extends DelayedTask {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final CancellableContinuation<Unit> IsEnabledMessageCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        public DelayedResumeTask(long j, CancellableContinuation<? super Unit> cancellableContinuation) {
            super(j);
            this.IsEnabledMessageCompanion = cancellableContinuation;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessageCompanion.IsEnabledMessage(EventLoopImplBase.this, Unit.INSTANCE);
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.DelayedTask
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(this.IsEnabledMessageCompanion);
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedRunnableTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "", "p0", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "p1", "<init>", "(JLjava/lang/Runnable;)V", "", "run", "()V", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/Runnable;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class DelayedRunnableTask extends DelayedTask {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Runnable FlutterError;

        public DelayedRunnableTask(long j, Runnable runnable) {
            super(j);
            this.FlutterError = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.FlutterError.run();
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.DelayedTask
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(this.FlutterError);
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "", "p0", "<init>", "(J)V", "IsEnabledMessage", "J", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DelayedTaskQueue extends ThreadSafeHeap<DelayedTask> {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public long ColorUtilsCompanion;

        public DelayedTaskQueue(long j) {
            this.ColorUtilsCompanion = j;
        }
    }

    public final void IsEnabledMessage(long j, DelayedTask delayedTask) {
        int iColorUtilsCompanion;
        if (FlutterError.get(this) != 0) {
            iColorUtilsCompanion = 1;
        } else {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) atomicReferenceFieldUpdater.get(this);
            if (delayedTaskQueue == null) {
                AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, null, new DelayedTaskQueue(j));
                Object obj = atomicReferenceFieldUpdater.get(this);
                Intrinsics.checkNotNull(obj);
                delayedTaskQueue = (DelayedTaskQueue) obj;
            }
            iColorUtilsCompanion = delayedTask.ColorUtilsCompanion(j, delayedTaskQueue, this);
        }
        if (iColorUtilsCompanion == 0) {
            DelayedTaskQueue delayedTaskQueue2 = (DelayedTaskQueue) ColorUtils.get(this);
            if ((delayedTaskQueue2 != null ? delayedTaskQueue2.IsEnabledMessage() : null) == delayedTask) {
                Messages_gKt();
                return;
            }
            return;
        }
        if (iColorUtilsCompanion == 1) {
            IsEnabledMessageCompanion(j, delayedTask);
        } else if (iColorUtilsCompanion != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }
}
