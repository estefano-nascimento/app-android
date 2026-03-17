package io.grpc.internal;

import com.google.common.base.Stopwatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
final class Rescheduler {
    private long ColorUtils;
    private final ScheduledExecutorService ColorUtilsCompanion;
    private final Runnable FlutterError;
    ScheduledFuture<?> IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private final Executor Messages_gKt;
    private final Stopwatch ToggleMessage;

    static /* synthetic */ long ColorUtils(Rescheduler rescheduler) {
        return rescheduler.ToggleMessage.elapsed(TimeUnit.NANOSECONDS);
    }

    static /* synthetic */ boolean FlutterError(Rescheduler rescheduler) {
        rescheduler.IsEnabledMessageCompanion = false;
        return false;
    }

    Rescheduler(Runnable runnable, Executor executor, ScheduledExecutorService scheduledExecutorService, Stopwatch stopwatch) {
        this.FlutterError = runnable;
        this.Messages_gKt = executor;
        this.ColorUtilsCompanion = scheduledExecutorService;
        this.ToggleMessage = stopwatch;
        stopwatch.start();
    }

    final void FlutterError(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        long jElapsed = this.ToggleMessage.elapsed(TimeUnit.NANOSECONDS) + nanos;
        this.IsEnabledMessageCompanion = true;
        if (jElapsed - this.ColorUtils < 0 || this.IsEnabledMessage == null) {
            ScheduledFuture<?> scheduledFuture = this.IsEnabledMessage;
            byte b = 0;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.IsEnabledMessage = this.ColorUtilsCompanion.schedule(new FutureRunnable(this, b), nanos, TimeUnit.NANOSECONDS);
        }
        this.ColorUtils = jElapsed;
    }

    final class FutureRunnable implements Runnable {
        private FutureRunnable() {
        }

        /* synthetic */ FutureRunnable(Rescheduler rescheduler, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            Rescheduler.this.Messages_gKt.execute(new ChannelFutureRunnable(Rescheduler.this, (byte) 0));
        }
    }

    final class ChannelFutureRunnable implements Runnable {
        private ChannelFutureRunnable() {
        }

        /* synthetic */ ChannelFutureRunnable(Rescheduler rescheduler, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!Rescheduler.this.IsEnabledMessageCompanion) {
                Rescheduler.this.IsEnabledMessage = null;
                return;
            }
            long jColorUtils = Rescheduler.ColorUtils(Rescheduler.this);
            if (Rescheduler.this.ColorUtils - jColorUtils > 0) {
                Rescheduler rescheduler = Rescheduler.this;
                rescheduler.IsEnabledMessage = rescheduler.ColorUtilsCompanion.schedule(new FutureRunnable(Rescheduler.this, (byte) 0), Rescheduler.this.ColorUtils - jColorUtils, TimeUnit.NANOSECONDS);
                return;
            }
            Rescheduler.FlutterError(Rescheduler.this);
            Rescheduler.this.IsEnabledMessage = null;
            Rescheduler.this.FlutterError.run();
        }
    }
}
