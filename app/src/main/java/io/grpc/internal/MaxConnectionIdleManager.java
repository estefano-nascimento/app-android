package io.grpc.internal;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes10.dex */
public final class MaxConnectionIdleManager {
    private static final Ticker WakelockPlusApiCompanion = new Ticker() { // from class: io.grpc.internal.MaxConnectionIdleManager.1
        @Override // io.grpc.internal.MaxConnectionIdleManager.Ticker
        public final long ColorUtilsCompanion() {
            return System.nanoTime();
        }
    };
    public boolean ColorUtils;
    public long ColorUtilsCompanion;
    public boolean FlutterError;
    public final long IsEnabledMessage;
    public ScheduledExecutorService IsEnabledMessageCompanion;

    @CheckForNull
    public ScheduledFuture<?> Messages_gKt;
    public final Ticker ToggleMessage;
    public Runnable WakelockPlusApi;

    public interface Ticker {
        long ColorUtilsCompanion();
    }

    static /* synthetic */ boolean FlutterError(MaxConnectionIdleManager maxConnectionIdleManager) {
        maxConnectionIdleManager.ColorUtils = false;
        return false;
    }

    public MaxConnectionIdleManager(long j) {
        this(j, WakelockPlusApiCompanion);
    }

    private MaxConnectionIdleManager(long j, Ticker ticker) {
        this.IsEnabledMessage = j;
        this.ToggleMessage = ticker;
    }

    public final void FlutterError() {
        this.FlutterError = false;
        ScheduledFuture<?> scheduledFuture = this.Messages_gKt;
        if (scheduledFuture == null) {
            return;
        }
        if (scheduledFuture.isDone()) {
            this.ColorUtils = false;
            this.Messages_gKt = this.IsEnabledMessageCompanion.schedule(this.WakelockPlusApi, this.IsEnabledMessage, TimeUnit.NANOSECONDS);
        } else {
            this.ColorUtilsCompanion = this.ToggleMessage.ColorUtilsCompanion() + this.IsEnabledMessage;
        }
    }
}
