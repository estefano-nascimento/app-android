package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class SerialExecutor implements Executor {
    private volatile Runnable ColorUtils;
    private final ArrayDeque<Task> ColorUtilsCompanion = new ArrayDeque<>();
    private final Object FlutterError = new Object();
    private final Executor IsEnabledMessage;

    public SerialExecutor(Executor executor) {
        this.IsEnabledMessage = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.FlutterError) {
            this.ColorUtilsCompanion.add(new Task(this, runnable));
            if (this.ColorUtils == null) {
                ColorUtils();
            }
        }
    }

    final void ColorUtils() {
        synchronized (this.FlutterError) {
            Task taskPoll = this.ColorUtilsCompanion.poll();
            this.ColorUtils = taskPoll;
            if (taskPoll != null) {
                this.IsEnabledMessage.execute(this.ColorUtils);
            }
        }
    }

    public final boolean IsEnabledMessage() {
        boolean zIsEmpty;
        synchronized (this.FlutterError) {
            zIsEmpty = this.ColorUtilsCompanion.isEmpty();
        }
        return !zIsEmpty;
    }

    static class Task implements Runnable {
        final SerialExecutor ColorUtils;
        final Runnable IsEnabledMessageCompanion;

        Task(SerialExecutor serialExecutor, Runnable runnable) {
            this.ColorUtils = serialExecutor;
            this.IsEnabledMessageCompanion = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.IsEnabledMessageCompanion.run();
            } finally {
                this.ColorUtils.ColorUtils();
            }
        }
    }
}
