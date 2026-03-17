package io.grpc;

import android.os.SystemClock;
import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import com.google.common.base.Preconditions;
import java.lang.Thread;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SynchronizationContext implements Executor {
    private final Thread.UncaughtExceptionHandler ColorUtils;
    public final Queue<Runnable> IsEnabledMessageCompanion = new ConcurrentLinkedQueue();
    public final AtomicReference<Thread> ColorUtilsCompanion = new AtomicReference<>();

    public SynchronizationContext(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.ColorUtils = (Thread.UncaughtExceptionHandler) Preconditions.checkNotNull(uncaughtExceptionHandler, "uncaughtExceptionHandler");
    }

    public final void IsEnabledMessage() {
        while (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, null, Thread.currentThread())) {
            while (true) {
                try {
                    Runnable runnablePoll = this.IsEnabledMessageCompanion.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    try {
                        runnablePoll.run();
                    } catch (Throwable th) {
                        this.ColorUtils.uncaughtException(Thread.currentThread(), th);
                    }
                } catch (Throwable th2) {
                    this.ColorUtilsCompanion.set(null);
                    throw th2;
                }
            }
            this.ColorUtilsCompanion.set(null);
            if (this.IsEnabledMessageCompanion.isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(runnable, "runnable is null"));
        IsEnabledMessage();
    }

    public final ScheduledHandle ColorUtils(final Runnable runnable, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        final ManagedRunnable managedRunnable = new ManagedRunnable(runnable);
        return new ScheduledHandle(managedRunnable, scheduledExecutorService.schedule(new Runnable() { // from class: io.grpc.SynchronizationContext.1
            @Override // java.lang.Runnable
            public void run() {
                SynchronizationContext.this.execute(managedRunnable);
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(runnable.toString());
                sb.append("(scheduled in SynchronizationContext)");
                return sb.toString();
            }
        }, j, timeUnit), (byte) 0);
    }

    /* JADX INFO: renamed from: io.grpc.SynchronizationContext$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public static int IsEnabledMessage;
        public static int ToggleMessageCompanion;
        final /* synthetic */ long ColorUtils;
        final /* synthetic */ ManagedRunnable ColorUtilsCompanion;
        final /* synthetic */ Runnable IsEnabledMessageCompanion;

        public AnonymousClass2(ManagedRunnable managedRunnable, Runnable runnable, long j) {
            this.ColorUtilsCompanion = managedRunnable;
            this.IsEnabledMessageCompanion = runnable;
            this.ColorUtils = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            SynchronizationContext.this.execute(this.ColorUtilsCompanion);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.IsEnabledMessageCompanion.toString());
            sb.append("(scheduled in SynchronizationContext with delay of ");
            sb.append(this.ColorUtils);
            sb.append(")");
            return sb.toString();
        }

        public static int FlutterError() {
            int i = IsEnabledMessage;
            int i2 = i % 9768542;
            IsEnabledMessage = i + 1;
            if (i2 != 0) {
                return ToggleMessageCompanion;
            }
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            ToggleMessageCompanion = iElapsedRealtime;
            return iElapsedRealtime;
        }
    }

    public static class ManagedRunnable implements Runnable {
        public boolean ColorUtils;
        public boolean FlutterError;
        final Runnable IsEnabledMessage;

        public ManagedRunnable(Runnable runnable) {
            this.IsEnabledMessage = (Runnable) Preconditions.checkNotNull(runnable, "task");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ColorUtils) {
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessage.run();
        }
    }

    public static final class ScheduledHandle {
        public final ScheduledFuture<?> ColorUtils;
        public final ManagedRunnable IsEnabledMessage;

        public /* synthetic */ ScheduledHandle(ManagedRunnable managedRunnable, ScheduledFuture scheduledFuture, byte b) {
            this(managedRunnable, scheduledFuture);
        }

        private ScheduledHandle(ManagedRunnable managedRunnable, ScheduledFuture<?> scheduledFuture) {
            this.IsEnabledMessage = (ManagedRunnable) Preconditions.checkNotNull(managedRunnable, "runnable");
            this.ColorUtils = (ScheduledFuture) Preconditions.checkNotNull(scheduledFuture, "future");
        }
    }
}
