package androidx.camera.core.impl.utils.executor;

import androidx.core.util.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes6.dex */
final class SequentialExecutor implements Executor {
    private final Executor ColorUtilsCompanion;
    final Deque<Runnable> ColorUtils = new ArrayDeque();
    private final QueueWorker IsEnabledMessageCompanion = new QueueWorker();
    WorkerRunningState FlutterError = WorkerRunningState.IDLE;
    long IsEnabledMessage = 0;

    enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    SequentialExecutor(Executor executor) {
        this.ColorUtilsCompanion = (Executor) Preconditions.IsEnabledMessage(executor);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Preconditions.IsEnabledMessage(runnable);
        synchronized (this.ColorUtils) {
            if (this.FlutterError != WorkerRunningState.RUNNING && this.FlutterError != WorkerRunningState.QUEUED) {
                long j = this.IsEnabledMessage;
                Runnable runnable2 = new Runnable() { // from class: androidx.camera.core.impl.utils.executor.SequentialExecutor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        runnable.run();
                    }
                };
                this.ColorUtils.add(runnable2);
                this.FlutterError = WorkerRunningState.QUEUING;
                try {
                    this.ColorUtilsCompanion.execute(this.IsEnabledMessageCompanion);
                    if (this.FlutterError != WorkerRunningState.QUEUING) {
                        return;
                    }
                    synchronized (this.ColorUtils) {
                        if (this.IsEnabledMessage == j && this.FlutterError == WorkerRunningState.QUEUING) {
                            this.FlutterError = WorkerRunningState.QUEUED;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.ColorUtils) {
                        boolean z = (this.FlutterError == WorkerRunningState.IDLE || this.FlutterError == WorkerRunningState.QUEUING) && this.ColorUtils.removeLastOccurrence(runnable2);
                        if (!(e instanceof RejectedExecutionException) || z) {
                            throw e;
                        }
                    }
                    return;
                }
            }
            this.ColorUtils.add(runnable);
        }
    }

    final class QueueWorker implements Runnable {
        QueueWorker() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ColorUtilsCompanion();
            } catch (Error e) {
                synchronized (SequentialExecutor.this.ColorUtils) {
                    SequentialExecutor.this.FlutterError = WorkerRunningState.IDLE;
                    throw e;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
        
            r7.IsEnabledMessageCompanion.FlutterError = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.IsEnabledMessageCompanion;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
        
            r0 = r0 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
        
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
        
            androidx.camera.core.Logger.IsEnabledMessage("SequentialExecutor");
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x005f A[FINALLY_INSNS] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0038 A[EDGE_INSN: B:41:0x0038->B:15:0x0038 BREAK  A[LOOP:0: B:38:0x0002->B:42:0x0002], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void ColorUtilsCompanion() {
            /*
                r7 = this;
                r0 = 0
                r1 = r0
            L2:
                androidx.camera.core.impl.utils.executor.SequentialExecutor r2 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: java.lang.Throwable -> L5c
                java.util.Deque<java.lang.Runnable> r2 = r2.ColorUtils     // Catch: java.lang.Throwable -> L5c
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L5c
                if (r1 != 0) goto L2c
                androidx.camera.core.impl.utils.executor.SequentialExecutor r1 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: java.lang.Throwable -> L59
                androidx.camera.core.impl.utils.executor.SequentialExecutor$WorkerRunningState r1 = r1.FlutterError     // Catch: java.lang.Throwable -> L59
                androidx.camera.core.impl.utils.executor.SequentialExecutor$WorkerRunningState r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.RUNNING     // Catch: java.lang.Throwable -> L59
                if (r1 != r3) goto L1c
                monitor-exit(r2)
                if (r0 == 0) goto L1b
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L1b:
                return
            L1c:
                androidx.camera.core.impl.utils.executor.SequentialExecutor r1 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: java.lang.Throwable -> L59
                long r3 = r1.IsEnabledMessage     // Catch: java.lang.Throwable -> L59
                r5 = 1
                long r3 = r3 + r5
                r1.IsEnabledMessage = r3     // Catch: java.lang.Throwable -> L59
                androidx.camera.core.impl.utils.executor.SequentialExecutor r1 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: java.lang.Throwable -> L59
                androidx.camera.core.impl.utils.executor.SequentialExecutor$WorkerRunningState r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.RUNNING     // Catch: java.lang.Throwable -> L59
                r1.FlutterError = r3     // Catch: java.lang.Throwable -> L59
                r1 = 1
            L2c:
                androidx.camera.core.impl.utils.executor.SequentialExecutor r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: java.lang.Throwable -> L59
                java.util.Deque<java.lang.Runnable> r3 = r3.ColorUtils     // Catch: java.lang.Throwable -> L59
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L59
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L59
                if (r3 != 0) goto L49
                androidx.camera.core.impl.utils.executor.SequentialExecutor r1 = androidx.camera.core.impl.utils.executor.SequentialExecutor.this     // Catch: java.lang.Throwable -> L59
                androidx.camera.core.impl.utils.executor.SequentialExecutor$WorkerRunningState r3 = androidx.camera.core.impl.utils.executor.SequentialExecutor.WorkerRunningState.IDLE     // Catch: java.lang.Throwable -> L59
                r1.FlutterError = r3     // Catch: java.lang.Throwable -> L59
                monitor-exit(r2)
                if (r0 == 0) goto L48
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L48:
                return
            L49:
                monitor-exit(r2)
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L5c
                r0 = r0 | r2
                r3.run()     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L5c
                goto L2
            L53:
                java.lang.String r2 = "SequentialExecutor"
                androidx.camera.core.Logger.IsEnabledMessage(r2)     // Catch: java.lang.Throwable -> L5c
                goto L2
            L59:
                r1 = move-exception
                monitor-exit(r2)
                throw r1     // Catch: java.lang.Throwable -> L5c
            L5c:
                r1 = move-exception
                if (r0 == 0) goto L66
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L66:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.executor.SequentialExecutor.QueueWorker.ColorUtilsCompanion():void");
        }
    }
}
