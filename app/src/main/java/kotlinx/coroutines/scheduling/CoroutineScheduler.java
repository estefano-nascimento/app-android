package kotlinx.coroutines.scheduling;

import android.support.v4.media.session.PlaybackStateCompat;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.util.date.GMTDateParser;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractTimeSourceKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueue;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.ResizableAtomicArray;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\b\u0000\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0003IJKB)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0011\u0010\r\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0007H\u0086\bJ\u0011\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0007H\u0082\bJ\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0004H\u0002J\u001a\u0010&\u001a\u00020 2\n\u0010'\u001a\u00060(j\u0002`)2\u0006\u0010*\u001a\u00020+J\u0011\u0010\u0012\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0007H\u0082\bJ\u000e\u0010,\u001a\b\u0018\u00010\u001dR\u00020\u0000H\u0002J\t\u0010-\u001a\u00020$H\u0082\bJ\t\u0010.\u001a\u00020\u0004H\u0082\bJ&\u0010/\u001a\u00020$2\n\u0010'\u001a\u00060(j\u0002`)2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u00100\u001a\u00020\u0018J\u0014\u00101\u001a\u00020$2\n\u00102\u001a\u00060(j\u0002`)H\u0016J\t\u00103\u001a\u00020\u0007H\u0082\bJ\t\u00104\u001a\u00020\u0004H\u0082\bJ\u0014\u00105\u001a\u00020\u00042\n\u00106\u001a\u00060\u001dR\u00020\u0000H\u0002J\u000e\u00107\u001a\b\u0018\u00010\u001dR\u00020\u0000H\u0002J\u0012\u00108\u001a\u00020\u00182\n\u00106\u001a\u00060\u001dR\u00020\u0000J\"\u00109\u001a\u00020$2\n\u00106\u001a\u00060\u001dR\u00020\u00002\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0004J\t\u0010<\u001a\u00020\u0007H\u0082\bJ\u000e\u0010=\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020\u0007J\u0018\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u0018H\u0002J\u0006\u0010C\u001a\u00020$J\b\u0010D\u001a\u00020\tH\u0016J\t\u0010E\u001a\u00020\u0018H\u0082\bJ\u0012\u0010F\u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u0007H\u0002J\b\u0010G\u001a\u00020\u0018H\u0002J$\u0010H\u001a\u0004\u0018\u00010 *\b\u0018\u00010\u001dR\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u00100\u001a\u00020\u0018H\u0002R\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\u0015\u0010\r\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\t\u0010\u0010\u001a\u00020\u0011X\u0082\u0004R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0012\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0010\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\t\u0010\u001a\u001a\u00020\u0011X\u0082\u0004R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\f\u0012\b\u0012\u00060\u001dR\u00020\u00000\u001c8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "corePoolSize", "", "maxPoolSize", "idleWorkerKeepAliveNs", "", "schedulerName", "", "(IIJLjava/lang/String;)V", "_isTerminated", "Lkotlinx/atomicfu/AtomicBoolean;", "availableCpuPermits", "getAvailableCpuPermits", "()I", "controlState", "Lkotlinx/atomicfu/AtomicLong;", "createdWorkers", "getCreatedWorkers", "globalBlockingQueue", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalCpuQueue", "isTerminated", "", "()Z", "parkedWorkersStack", "workers", "Lkotlinx/coroutines/internal/ResizableAtomicArray;", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "addToGlobalQueue", "task", "Lkotlinx/coroutines/scheduling/Task;", "state", "blockingTasks", "close", "", "createNewWorker", "createTask", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "taskContext", "Lkotlinx/coroutines/scheduling/TaskContext;", "currentWorker", "decrementBlockingTasks", "decrementCreatedWorkers", "dispatch", "tailDispatch", "execute", "command", "incrementBlockingTasks", "incrementCreatedWorkers", "parkedWorkersStackNextIndex", "worker", "parkedWorkersStackPop", "parkedWorkersStackPush", "parkedWorkersStackTopUpdate", "oldIndex", "newIndex", "releaseCpuPermit", "runSafely", "shutdown", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "signalBlockingWork", "stateSnapshot", "skipUnpark", "signalCpuWork", "toString", "tryAcquireCpuPermit", "tryCreateWorker", "tryUnpark", "submitToLocalQueue", "Companion", "Worker", "WorkerState", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CoroutineScheduler implements Executor, Closeable {
    public final ResizableAtomicArray<Worker> ArtificialStackFrames;
    public final long Messages_gKt;
    public final GlobalQueue ToggleMessage;
    public final GlobalQueue ToggleMessageCompanion;
    public final int WakelockPlusApi;
    public final int WakelockPlusApiCompanion;
    public final String WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Volatile
    private volatile int _isTerminated;

    @Volatile
    private volatile long controlState;

    @Volatile
    private volatile long parkedWorkersStack;
    public static final Companion ColorUtils = new Companion(null);
    static final AtomicLongFieldUpdater IsEnabledMessage = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
    static final AtomicLongFieldUpdater FlutterError = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
    static final AtomicIntegerFieldUpdater IsEnabledMessageCompanion = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");
    public static final Symbol ColorUtilsCompanion = new Symbol("NOT_IN_STACK");

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessage", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public CoroutineScheduler(int i, int i2, long j, String str) {
        this.WakelockPlusApiCompanion = i;
        this.WakelockPlusApi = i2;
        this.Messages_gKt = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = str;
        if (i <= 0) {
            StringBuilder sb = new StringBuilder("Core pool size ");
            sb.append(i);
            sb.append(" should be at least 1");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder("Max pool size ");
            sb2.append(i2);
            sb2.append(" should be greater than or equals to core pool size ");
            sb2.append(i);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        if (i2 > 2097150) {
            StringBuilder sb3 = new StringBuilder("Max pool size ");
            sb3.append(i2);
            sb3.append(" should not exceed maximal supported number of threads 2097150");
            throw new IllegalArgumentException(sb3.toString().toString());
        }
        if (j <= 0) {
            StringBuilder sb4 = new StringBuilder("Idle worker keep alive time ");
            sb4.append(j);
            sb4.append(" must be positive");
            throw new IllegalArgumentException(sb4.toString().toString());
        }
        this.ToggleMessageCompanion = new GlobalQueue();
        this.ToggleMessage = new GlobalQueue();
        this.ArtificialStackFrames = new ResizableAtomicArray<>((i + 1) * 2);
        this.controlState = ((long) i) << 42;
        this._isTerminated = 0;
    }

    public final void FlutterError(Worker worker, int i, int i2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessage;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            int iFlutterError = (int) (2097151 & j);
            if (iFlutterError == i) {
                iFlutterError = i2 == 0 ? FlutterError(worker) : i2;
            }
            if (iFlutterError >= 0 && IsEnabledMessage.compareAndSet(this, j, ((long) iFlutterError) | ((PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152)))) {
                return;
            }
        }
    }

    final Worker FlutterError() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = IsEnabledMessage;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (2097151 & j);
            AtomicReferenceArray<Worker> atomicReferenceArray = this.ArtificialStackFrames.array;
            Worker worker = i < atomicReferenceArray.length() ? atomicReferenceArray.get(i) : null;
            if (worker == null) {
                return null;
            }
            int iFlutterError = FlutterError(worker);
            if (iFlutterError >= 0 && IsEnabledMessage.compareAndSet(this, j, ((long) iFlutterError) | ((PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152)))) {
                worker.nextParkedWorker = ColorUtilsCompanion;
                return worker;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Companion;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Symbol;", "ColorUtilsCompanion", "Lkotlinx/coroutines/internal/Symbol;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.close():void");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(CoroutineScheduler coroutineScheduler, Runnable runnable, TaskContext taskContext, boolean z, int i) {
        if ((i & 2) != 0) {
            taskContext = TasksKt.Messages_gKt;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        coroutineScheduler.ColorUtilsCompanion(runnable, taskContext, z);
    }

    public final void ColorUtilsCompanion(Runnable runnable, TaskContext taskContext, boolean z) {
        Worker workerFlutterError;
        Worker workerFlutterError2;
        AbstractTimeSourceKt.ColorUtils();
        Task taskIsEnabledMessage = IsEnabledMessage(runnable, taskContext);
        boolean z2 = taskIsEnabledMessage.IsEnabledMessage.getToggleMessage() == 1;
        long jAddAndGet = z2 ? FlutterError.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) : 0L;
        Worker workerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        Task taskColorUtils = ColorUtils(workerIsEnabledMessageCompanion, taskIsEnabledMessage, z);
        if (taskColorUtils != null && !ColorUtils(taskColorUtils)) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            sb.append(" was terminated");
            throw new RejectedExecutionException(sb.toString());
        }
        boolean z3 = z && workerIsEnabledMessageCompanion != null;
        if (z2) {
            IsEnabledMessageCompanion(jAddAndGet, z3);
            return;
        }
        if (z3) {
            return;
        }
        do {
            workerFlutterError = FlutterError();
            if (workerFlutterError == null) {
                if (ColorUtilsCompanion(FlutterError.get(this))) {
                    return;
                }
                do {
                    workerFlutterError2 = FlutterError();
                    if (workerFlutterError2 == null) {
                        return;
                    }
                } while (!Worker.ColorUtils().compareAndSet(workerFlutterError2, -1, 0));
                LockSupport.unpark(workerFlutterError2);
                return;
            }
        } while (!Worker.ColorUtils().compareAndSet(workerFlutterError, -1, 0));
        LockSupport.unpark(workerFlutterError);
    }

    public static Task IsEnabledMessage(Runnable runnable, TaskContext taskContext) {
        long jIsEnabledMessageCompanion = TasksKt.WakelockPlusApi.IsEnabledMessageCompanion();
        if (runnable instanceof Task) {
            Task task = (Task) runnable;
            task.ColorUtils = jIsEnabledMessageCompanion;
            task.IsEnabledMessage = taskContext;
            return task;
        }
        return new TaskImpl(runnable, jIsEnabledMessageCompanion, taskContext);
    }

    final boolean ColorUtilsCompanion(long j) {
        if (RangesKt.coerceAtLeast(((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21)), 0) < this.WakelockPlusApiCompanion) {
            int iColorUtilsCompanion = ColorUtilsCompanion();
            if (iColorUtilsCompanion == 1 && this.WakelockPlusApiCompanion > 1) {
                ColorUtilsCompanion();
            }
            if (iColorUtilsCompanion > 0) {
                return true;
            }
        }
        return false;
    }

    private static Task ColorUtils(Worker worker, Task task, boolean z) {
        if (worker == null || worker.FlutterError == WorkerState.TERMINATED) {
            return task;
        }
        if (task.IsEnabledMessage.getToggleMessage() == 0 && worker.FlutterError == WorkerState.BLOCKING) {
            return task;
        }
        worker.ColorUtilsCompanion = true;
        WorkQueue workQueue = worker.ColorUtils;
        if (!z && (task = (Task) WorkQueue.ColorUtilsCompanion.getAndSet(workQueue, task)) == null) {
            return null;
        }
        if (WorkQueue.IsEnabledMessage.get(workQueue) - WorkQueue.FlutterError.get(workQueue) == 127) {
            return task;
        }
        if (task.IsEnabledMessage.getToggleMessage() == 1) {
            WorkQueue.IsEnabledMessageCompanion.incrementAndGet(workQueue);
        }
        int i = WorkQueue.IsEnabledMessage.get(workQueue) & 127;
        while (workQueue.ColorUtils.get(i) != null) {
            Thread.yield();
        }
        workQueue.ColorUtils.lazySet(i, task);
        WorkQueue.IsEnabledMessage.incrementAndGet(workQueue);
        return null;
    }

    private final Worker IsEnabledMessageCompanion() {
        Thread threadCurrentThread = Thread.currentThread();
        Worker worker = threadCurrentThread instanceof Worker ? (Worker) threadCurrentThread : null;
        if (worker == null || !Intrinsics.areEqual(CoroutineScheduler.this, this)) {
            return null;
        }
        return worker;
    }

    public final String toString() {
        int i;
        ArrayList arrayList = new ArrayList();
        int length = this.ArtificialStackFrames.array.length();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1;
        while (i7 < length) {
            AtomicReferenceArray<Worker> atomicReferenceArray = this.ArtificialStackFrames.array;
            Worker worker = i7 < atomicReferenceArray.length() ? atomicReferenceArray.get(i7) : null;
            if (worker != null) {
                WorkQueue workQueue = worker.ColorUtils;
                if (WorkQueue.ColorUtilsCompanion.get(workQueue) != null) {
                    i = (WorkQueue.IsEnabledMessage.get(workQueue) - WorkQueue.FlutterError.get(workQueue)) + 1;
                } else {
                    i = WorkQueue.IsEnabledMessage.get(workQueue) - WorkQueue.FlutterError.get(workQueue);
                }
                int i8 = WhenMappings.$EnumSwitchMapping$0[worker.FlutterError.ordinal()];
                if (i8 == 1) {
                    i4++;
                } else if (i8 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i8 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i8 == 4) {
                    i5++;
                    if (i > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i);
                        sb3.append(GMTDateParser.DAY_OF_MONTH);
                        arrayList.add(sb3.toString());
                    }
                } else if (i8 == 5) {
                    i6++;
                }
            }
            i7++;
        }
        long j = FlutterError.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb4.append('@');
        sb4.append(DebugStringsKt.IsEnabledMessage(this));
        sb4.append("[Pool Size {core = ");
        sb4.append(this.WakelockPlusApiCompanion);
        sb4.append(", max = ");
        sb4.append(this.WakelockPlusApi);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i2);
        sb4.append(", blocking = ");
        sb4.append(i3);
        sb4.append(", parked = ");
        sb4.append(i4);
        sb4.append(", dormant = ");
        sb4.append(i5);
        sb4.append(", terminated = ");
        sb4.append(i6);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        long j2 = LockFreeTaskQueueCore.IsEnabledMessage.get((LockFreeTaskQueueCore) LockFreeTaskQueue.ColorUtils.get(this.ToggleMessageCompanion));
        sb4.append((((int) ((j2 & 1152921503533105152L) >> 30)) - ((int) (j2 & 1073741823))) & 1073741823);
        sb4.append(", global blocking queue size = ");
        long j3 = LockFreeTaskQueueCore.IsEnabledMessage.get((LockFreeTaskQueueCore) LockFreeTaskQueue.ColorUtils.get(this.ToggleMessage));
        sb4.append(1073741823 & (((int) ((j3 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j3))));
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(this.WakelockPlusApiCompanion - ((int) ((9223367638808264704L & j) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public static void IsEnabledMessage(Task task) {
        try {
            task.run();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                AbstractTimeSourceKt.ColorUtils();
            }
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003H\u0002J\u0010\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003H\u0002J\u0010\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020 H\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010 2\u0006\u0010+\u001a\u00020\u000eH\u0002J\n\u0010,\u001a\u0004\u0018\u00010 H\u0002J\n\u0010-\u001a\u0004\u0018\u00010 H\u0002J\u0010\u0010.\u001a\u0004\u0018\u00010 2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020\u0003H\u0002J\b\u00101\u001a\u00020\u000eH\u0002J\u0006\u00102\u001a\u00020\u000eJ\u000e\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u0003J\b\u00105\u001a\u00020%H\u0002J\n\u00106\u001a\u0004\u0018\u00010 H\u0002J\b\u00107\u001a\u00020%H\u0016J\u0006\u00108\u001a\u00020\u0010J\b\u00109\u001a\u00020%H\u0002J\b\u0010:\u001a\u00020\u000eH\u0002J\b\u0010;\u001a\u00020%H\u0002J\u000e\u0010<\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u001dJ\u0016\u0010>\u001a\u0004\u0018\u00010 2\n\u0010?\u001a\u00060\u0003j\u0002`@H\u0002J\b\u0010A\u001a\u00020%H\u0002R$\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00198Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0006\u0010\"\u001a\u00020#¨\u0006B"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Ljava/lang/Thread;", FirebaseAnalytics.Param.INDEX, "", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;I)V", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;)V", "indexInArray", "getIndexInArray", "()I", "setIndexInArray", "(I)V", "localQueue", "Lkotlinx/coroutines/scheduling/WorkQueue;", "mayHaveLocalTasks", "", "minDelayUntilStealableTaskNs", "", "nextParkedWorker", "", "getNextParkedWorker", "()Ljava/lang/Object;", "setNextParkedWorker", "(Ljava/lang/Object;)V", "rngState", "scheduler", "Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "getScheduler", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "state", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "stolenTask", "Lkotlin/jvm/internal/Ref$ObjectRef;", "Lkotlinx/coroutines/scheduling/Task;", "terminationDeadline", "workerCtl", "Lkotlinx/atomicfu/AtomicInt;", "afterTask", "", "taskMode", "beforeTask", "executeTask", "task", "findAnyTask", "scanLocalQueue", "findBlockingTask", "findCpuTask", "findTask", "idleReset", "mode", "inStack", "isIo", "nextInt", "upperBound", "park", "pollGlobalQueues", "run", "runSingleTask", "runWorker", "tryAcquireCpuPermit", "tryPark", "tryReleaseCpu", "newState", "trySteal", "stealingMode", "Lkotlinx/coroutines/scheduling/StealingMode;", "tryTerminateWorker", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class Worker extends Thread {
        private static final AtomicIntegerFieldUpdater IsEnabledMessage = AtomicIntegerFieldUpdater.newUpdater(Worker.class, "workerCtl");
        public final WorkQueue ColorUtils;
        public boolean ColorUtilsCompanion;
        public WorkerState FlutterError;
        private long ToggleMessage;
        private long ToggleMessageCompanion;
        private final Ref.ObjectRef<Task> WakelockPlusApi;
        private int WakelockPlusApiCompanion;
        volatile int indexInArray;
        volatile Object nextParkedWorker;

        @Volatile
        private volatile int workerCtl;

        private Worker() {
            setDaemon(true);
            this.ColorUtils = new WorkQueue();
            this.WakelockPlusApi = new Ref.ObjectRef<>();
            this.FlutterError = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.ColorUtilsCompanion;
            this.WakelockPlusApiCompanion = Random.INSTANCE.nextInt();
        }

        private void FlutterError(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public Worker(CoroutineScheduler coroutineScheduler, int i) {
            this();
            FlutterError(i);
        }

        final boolean FlutterError() {
            long j;
            if (this.FlutterError != WorkerState.CPU_ACQUIRED) {
                CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.FlutterError;
                do {
                    j = atomicLongFieldUpdater.get(coroutineScheduler);
                    if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                        return false;
                    }
                } while (!CoroutineScheduler.FlutterError.compareAndSet(coroutineScheduler, j, j - 4398046511104L));
                this.FlutterError = WorkerState.CPU_ACQUIRED;
            }
            return true;
        }

        public final boolean FlutterError(WorkerState workerState) {
            WorkerState workerState2 = this.FlutterError;
            boolean z = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z) {
                CoroutineScheduler.FlutterError.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.FlutterError = workerState;
            }
            return z;
        }

        /* JADX WARN: Code restructure failed: missing block: B:117:0x01ed, code lost:
        
            FlutterError(kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.IsEnabledMessageCompanion);
         */
        /* JADX WARN: Code restructure failed: missing block: B:118:0x01f2, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:144:0x0004, code lost:
        
            continue;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instruction units count: 499
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.run():void");
        }

        private int IsEnabledMessageCompanion(int i) {
            int i2 = this.WakelockPlusApiCompanion;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.WakelockPlusApiCompanion = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        final Task ColorUtils(boolean z) {
            Task taskIsEnabledMessage;
            Task taskIsEnabledMessage2;
            if (z) {
                boolean z2 = IsEnabledMessageCompanion(CoroutineScheduler.this.WakelockPlusApiCompanion * 2) == 0;
                if (z2 && (taskIsEnabledMessage2 = IsEnabledMessage()) != null) {
                    return taskIsEnabledMessage2;
                }
                WorkQueue workQueue = this.ColorUtils;
                Task taskFlutterError = (Task) WorkQueue.ColorUtilsCompanion.getAndSet(workQueue, null);
                if (taskFlutterError == null) {
                    taskFlutterError = workQueue.FlutterError();
                }
                if (taskFlutterError != null) {
                    return taskFlutterError;
                }
                if (!z2 && (taskIsEnabledMessage = IsEnabledMessage()) != null) {
                    return taskIsEnabledMessage;
                }
            } else {
                Task taskIsEnabledMessage3 = IsEnabledMessage();
                if (taskIsEnabledMessage3 != null) {
                    return taskIsEnabledMessage3;
                }
            }
            return IsEnabledMessage(3);
        }

        private final Task IsEnabledMessage() {
            if (IsEnabledMessageCompanion(2) == 0) {
                Task taskIsEnabledMessageCompanion = CoroutineScheduler.this.ToggleMessageCompanion.IsEnabledMessageCompanion();
                return taskIsEnabledMessageCompanion != null ? taskIsEnabledMessageCompanion : CoroutineScheduler.this.ToggleMessage.IsEnabledMessageCompanion();
            }
            Task taskIsEnabledMessageCompanion2 = CoroutineScheduler.this.ToggleMessage.IsEnabledMessageCompanion();
            return taskIsEnabledMessageCompanion2 != null ? taskIsEnabledMessageCompanion2 : CoroutineScheduler.this.ToggleMessageCompanion.IsEnabledMessageCompanion();
        }

        private final Task IsEnabledMessage(int i) {
            int i2 = (int) (CoroutineScheduler.FlutterError.get(CoroutineScheduler.this) & 2097151);
            if (i2 < 2) {
                return null;
            }
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i3 = 0; i3 < i2; i3++) {
                iIsEnabledMessageCompanion++;
                if (iIsEnabledMessageCompanion > i2) {
                    iIsEnabledMessageCompanion = 1;
                }
                AtomicReferenceArray<Worker> atomicReferenceArray = coroutineScheduler.ArtificialStackFrames.array;
                Worker worker = iIsEnabledMessageCompanion < atomicReferenceArray.length() ? atomicReferenceArray.get(iIsEnabledMessageCompanion) : null;
                if (worker != null && worker != this) {
                    long jColorUtils = worker.ColorUtils.ColorUtils(i, this.WakelockPlusApi);
                    if (jColorUtils == -1) {
                        Task task = this.WakelockPlusApi.element;
                        this.WakelockPlusApi.element = null;
                        return task;
                    }
                    if (jColorUtils > 0) {
                        jMin = Math.min(jMin, jColorUtils);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.ToggleMessage = jMin;
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final kotlinx.coroutines.scheduling.Task IsEnabledMessageCompanion() {
            /*
                r6 = this;
                kotlinx.coroutines.scheduling.WorkQueue r0 = r6.ColorUtils
            L2:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.scheduling.WorkQueue.ColorUtilsCompanion
                java.lang.Object r2 = r1.get(r0)
                kotlinx.coroutines.scheduling.Task r2 = (kotlinx.coroutines.scheduling.Task) r2
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L1e
                kotlinx.coroutines.scheduling.TaskContext r5 = r2.IsEnabledMessage
                int r5 = r5.getToggleMessage()
                if (r5 == r4) goto L17
                goto L1e
            L17:
                boolean r1 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r1, r0, r2, r3)
                if (r1 == 0) goto L2
                goto L3f
            L1e:
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.scheduling.WorkQueue.FlutterError
                int r1 = r1.get(r0)
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.scheduling.WorkQueue.IsEnabledMessage
                int r2 = r2.get(r0)
            L2a:
                if (r1 == r2) goto L3e
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = kotlinx.coroutines.scheduling.WorkQueue.IsEnabledMessageCompanion
                int r5 = r5.get(r0)
                if (r5 == 0) goto L3e
                int r2 = r2 + (-1)
                kotlinx.coroutines.scheduling.Task r5 = r0.ColorUtilsCompanion(r2, r4)
                if (r5 == 0) goto L2a
                r2 = r5
                goto L3f
            L3e:
                r2 = r3
            L3f:
                if (r2 != 0) goto L52
                kotlinx.coroutines.scheduling.CoroutineScheduler r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.this
                kotlinx.coroutines.scheduling.GlobalQueue r0 = r0.ToggleMessage
                java.lang.Object r0 = r0.IsEnabledMessageCompanion()
                r2 = r0
                kotlinx.coroutines.scheduling.Task r2 = (kotlinx.coroutines.scheduling.Task) r2
                if (r2 != 0) goto L52
                kotlinx.coroutines.scheduling.Task r2 = r6.IsEnabledMessage(r4)
            L52:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.Worker.IsEnabledMessageCompanion():kotlinx.coroutines.scheduling.Task");
        }

        public static final AtomicIntegerFieldUpdater ColorUtils() {
            return IsEnabledMessage;
        }
    }

    private final boolean ColorUtils(Task task) {
        if (task.IsEnabledMessage.getToggleMessage() == 1) {
            return this.ToggleMessage.ColorUtils(task);
        }
        return this.ToggleMessageCompanion.ColorUtils(task);
    }

    private final int ColorUtilsCompanion() {
        synchronized (this.ArtificialStackFrames) {
            if (IsEnabledMessageCompanion.get(this) != 0) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = FlutterError;
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (j & 2097151);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(i - ((int) ((j & 4398044413952L) >> 21)), 0);
            if (iCoerceAtLeast >= this.WakelockPlusApiCompanion) {
                return 0;
            }
            if (i >= this.WakelockPlusApi) {
                return 0;
            }
            int i2 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i2 > 0) {
                AtomicReferenceArray<Worker> atomicReferenceArray = this.ArtificialStackFrames.array;
                if ((i2 < atomicReferenceArray.length() ? atomicReferenceArray.get(i2) : null) == null) {
                    Worker worker = new Worker(this, i2);
                    this.ArtificialStackFrames.IsEnabledMessage(i2, worker);
                    if (i2 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    worker.start();
                    return iCoerceAtLeast + 1;
                }
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    private static int FlutterError(Worker worker) {
        Object obj = worker.nextParkedWorker;
        while (obj != ColorUtilsCompanion) {
            if (obj == null) {
                return 0;
            }
            Worker worker2 = (Worker) obj;
            int i = worker2.indexInArray;
            if (i != 0) {
                return i;
            }
            obj = worker2.nextParkedWorker;
        }
        return -1;
    }

    private final void IsEnabledMessageCompanion(long j, boolean z) {
        Worker workerFlutterError;
        Worker workerFlutterError2;
        if (z) {
            return;
        }
        do {
            workerFlutterError = FlutterError();
            if (workerFlutterError == null) {
                if (ColorUtilsCompanion(j)) {
                    return;
                }
                do {
                    workerFlutterError2 = FlutterError();
                    if (workerFlutterError2 == null) {
                        return;
                    }
                } while (!Worker.ColorUtils().compareAndSet(workerFlutterError2, -1, 0));
                LockSupport.unpark(workerFlutterError2);
                return;
            }
        } while (!Worker.ColorUtils().compareAndSet(workerFlutterError, -1, 0));
        LockSupport.unpark(workerFlutterError);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        ColorUtilsCompanion(command, TasksKt.Messages_gKt, false);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
