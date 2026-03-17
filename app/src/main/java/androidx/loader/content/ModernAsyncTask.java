package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
abstract class ModernAsyncTask<Params, Progress, Result> {
    private static InternalHandler ColorUtils;
    public static final Executor IsEnabledMessage;
    private static volatile Executor IsEnabledMessageCompanion;
    private static final BlockingQueue<Runnable> ToggleMessageCompanion;
    private static final ThreadFactory WakelockPlusApiCompanion;
    final FutureTask<Result> FlutterError;
    private final WorkerRunnable<Params, Result> WakelockPlusApi;
    private volatile Status Messages_gKt = Status.PENDING;
    final AtomicBoolean ColorUtilsCompanion = new AtomicBoolean();
    final AtomicBoolean ToggleMessage = new AtomicBoolean();

    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    protected abstract Result ColorUtils(Params... paramsArr);

    protected void ColorUtils(Result result) {
    }

    protected void FlutterError(Result result) {
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: androidx.loader.content.ModernAsyncTask.1
            private final AtomicInteger IsEnabledMessage = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                StringBuilder sb = new StringBuilder("ModernAsyncTask #");
                sb.append(this.IsEnabledMessage.getAndIncrement());
                return new Thread(runnable, sb.toString());
            }
        };
        WakelockPlusApiCompanion = threadFactory;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        ToggleMessageCompanion = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, threadFactory);
        IsEnabledMessage = threadPoolExecutor;
        IsEnabledMessageCompanion = threadPoolExecutor;
    }

    static Handler ColorUtils() {
        InternalHandler internalHandler;
        synchronized (ModernAsyncTask.class) {
            if (ColorUtils == null) {
                ColorUtils = new InternalHandler();
            }
            internalHandler = ColorUtils;
        }
        return internalHandler;
    }

    ModernAsyncTask() {
        WorkerRunnable<Params, Result> workerRunnable = new WorkerRunnable<Params, Result>() { // from class: androidx.loader.content.ModernAsyncTask.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public Result call() throws Exception {
                ModernAsyncTask.this.ToggleMessage.set(true);
                Result result = null;
                try {
                    Process.setThreadPriority(10);
                    result = (Result) ModernAsyncTask.this.ColorUtils((Object[]) this.ColorUtils);
                    Binder.flushPendingCommands();
                    ModernAsyncTask.ColorUtils().obtainMessage(1, new AsyncTaskResult(ModernAsyncTask.this, result)).sendToTarget();
                    return result;
                } finally {
                }
            }
        };
        this.WakelockPlusApi = workerRunnable;
        this.FlutterError = new FutureTask<Result>(workerRunnable) { // from class: androidx.loader.content.ModernAsyncTask.3
            @Override // java.util.concurrent.FutureTask
            protected void done() {
                try {
                    Result result = get();
                    ModernAsyncTask modernAsyncTask = ModernAsyncTask.this;
                    if (modernAsyncTask.ToggleMessage.get()) {
                        return;
                    }
                    ModernAsyncTask.ColorUtils().obtainMessage(1, new AsyncTaskResult(modernAsyncTask, result)).sendToTarget();
                } catch (InterruptedException unused) {
                } catch (CancellationException unused2) {
                    ModernAsyncTask modernAsyncTask2 = ModernAsyncTask.this;
                    if (modernAsyncTask2.ToggleMessage.get()) {
                        return;
                    }
                    ModernAsyncTask.ColorUtils().obtainMessage(1, new AsyncTaskResult(modernAsyncTask2, null)).sendToTarget();
                } catch (ExecutionException e) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", e.getCause());
                } catch (Throwable th) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", th);
                }
            }
        };
    }

    /* JADX INFO: renamed from: androidx.loader.content.ModernAsyncTask$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[Status.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final ModernAsyncTask<Params, Progress, Result> IsEnabledMessage(Executor executor) {
        if (this.Messages_gKt != Status.PENDING) {
            int i = AnonymousClass4.ColorUtilsCompanion[this.Messages_gKt.ordinal()];
            if (i == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
            throw new IllegalStateException("We should never reach this state");
        }
        this.Messages_gKt = Status.RUNNING;
        this.WakelockPlusApi.ColorUtils = null;
        executor.execute(this.FlutterError);
        return this;
    }

    final void ColorUtilsCompanion(Result result) {
        if (this.ColorUtilsCompanion.get()) {
            FlutterError(result);
        } else {
            ColorUtils(result);
        }
        this.Messages_gKt = Status.FINISHED;
    }

    static class InternalHandler extends Handler {
        InternalHandler() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AsyncTaskResult asyncTaskResult = (AsyncTaskResult) message.obj;
            int i = message.what;
            if (i == 1) {
                asyncTaskResult.ColorUtils.ColorUtilsCompanion(asyncTaskResult.ColorUtilsCompanion[0]);
            } else if (i == 2) {
                ModernAsyncTask modernAsyncTask = asyncTaskResult.ColorUtils;
                Data[] dataArr = asyncTaskResult.ColorUtilsCompanion;
            }
        }
    }

    static abstract class WorkerRunnable<Params, Result> implements Callable<Result> {
        Params[] ColorUtils;

        WorkerRunnable() {
        }
    }

    static class AsyncTaskResult<Data> {
        final ModernAsyncTask ColorUtils;
        final Data[] ColorUtilsCompanion;

        AsyncTaskResult(ModernAsyncTask modernAsyncTask, Data... dataArr) {
            this.ColorUtils = modernAsyncTask;
            this.ColorUtilsCompanion = dataArr;
        }
    }
}
