package androidx.work.impl.utils;

import androidx.work.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class WorkTimer {
    private static final String FlutterError = Logger.ColorUtilsCompanion("WorkTimer");
    final Object ColorUtils;
    public final ScheduledExecutorService ColorUtilsCompanion;
    final Map<String, TimeLimitExceededListener> IsEnabledMessage;
    final Map<String, WorkTimerRunnable> IsEnabledMessageCompanion;
    private final ThreadFactory Messages_gKt;

    public interface TimeLimitExceededListener {
        void IsEnabledMessage(String str);
    }

    public WorkTimer() {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: androidx.work.impl.utils.WorkTimer.1
            private int FlutterError = 0;

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                StringBuilder sb = new StringBuilder("WorkManager-WorkTimer-thread-");
                sb.append(this.FlutterError);
                threadNewThread.setName(sb.toString());
                this.FlutterError++;
                return threadNewThread;
            }
        };
        this.Messages_gKt = threadFactory;
        this.IsEnabledMessageCompanion = new HashMap();
        this.IsEnabledMessage = new HashMap();
        this.ColorUtils = new Object();
        this.ColorUtilsCompanion = Executors.newSingleThreadScheduledExecutor(threadFactory);
    }

    public final void FlutterError(String str, TimeLimitExceededListener timeLimitExceededListener) {
        synchronized (this.ColorUtils) {
            Logger.FlutterError();
            ColorUtils(str);
            WorkTimerRunnable workTimerRunnable = new WorkTimerRunnable(this, str);
            this.IsEnabledMessageCompanion.put(str, workTimerRunnable);
            this.IsEnabledMessage.put(str, timeLimitExceededListener);
            this.ColorUtilsCompanion.schedule(workTimerRunnable, 600000L, TimeUnit.MILLISECONDS);
        }
    }

    public final void ColorUtils(String str) {
        synchronized (this.ColorUtils) {
            if (this.IsEnabledMessageCompanion.remove(str) != null) {
                Logger.FlutterError();
                this.IsEnabledMessage.remove(str);
            }
        }
    }

    public static class WorkTimerRunnable implements Runnable {
        private final WorkTimer ColorUtilsCompanion;
        private final String FlutterError;

        WorkTimerRunnable(WorkTimer workTimer, String str) {
            this.ColorUtilsCompanion = workTimer;
            this.FlutterError = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.ColorUtilsCompanion.ColorUtils) {
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion.remove(this.FlutterError) != null) {
                    TimeLimitExceededListener timeLimitExceededListenerRemove = this.ColorUtilsCompanion.IsEnabledMessage.remove(this.FlutterError);
                    if (timeLimitExceededListenerRemove != null) {
                        timeLimitExceededListenerRemove.IsEnabledMessage(this.FlutterError);
                    }
                } else {
                    Logger.FlutterError();
                }
            }
        }
    }
}
