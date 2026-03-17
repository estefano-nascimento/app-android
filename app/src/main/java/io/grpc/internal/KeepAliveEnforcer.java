package io.grpc.internal;

import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public final class KeepAliveEnforcer {
    public static final long IsEnabledMessageCompanion = TimeUnit.HOURS.toNanos(2);
    public long ColorUtils;
    public final long ColorUtilsCompanion;
    public final long FlutterError;
    public boolean IsEnabledMessage;
    public int Messages_gKt;
    public final Ticker ToggleMessageCompanion;
    public final boolean WakelockPlusApi;

    public interface Ticker {
        long IsEnabledMessage();
    }

    public static long ColorUtilsCompanion(long j, long j2) {
        return j - j2;
    }

    public KeepAliveEnforcer(boolean z, long j, TimeUnit timeUnit) {
        this(z, j, timeUnit, SystemTicker.ColorUtils);
    }

    private KeepAliveEnforcer(boolean z, long j, TimeUnit timeUnit, Ticker ticker) {
        Preconditions.checkArgument(j >= 0, "minTime must be non-negative: %s", j);
        this.WakelockPlusApi = z;
        this.FlutterError = Math.min(timeUnit.toNanos(j), IsEnabledMessageCompanion);
        this.ToggleMessageCompanion = ticker;
        long jIsEnabledMessage = ticker.IsEnabledMessage();
        this.ColorUtilsCompanion = jIsEnabledMessage;
        this.ColorUtils = jIsEnabledMessage;
    }

    static class SystemTicker implements Ticker {
        public static final SystemTicker ColorUtils = new SystemTicker();

        SystemTicker() {
        }

        @Override // io.grpc.internal.KeepAliveEnforcer.Ticker
        public final long IsEnabledMessage() {
            return System.nanoTime();
        }
    }
}
