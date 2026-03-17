package io.grpc;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class Deadline implements Comparable<Deadline> {
    private static final long ColorUtils;
    private static final long IsEnabledMessage;
    private static final long IsEnabledMessageCompanion;
    private static final SystemTicker Messages_gKt = new SystemTicker(0);
    final Ticker ColorUtilsCompanion;
    public final long FlutterError;
    private volatile boolean WakelockPlusApi;

    public static abstract class Ticker {
        public abstract long IsEnabledMessage();
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Deadline deadline) {
        Deadline deadline2 = deadline;
        IsEnabledMessage(deadline2);
        long j = this.FlutterError - deadline2.FlutterError;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        IsEnabledMessage = nanos;
        ColorUtils = -nanos;
        IsEnabledMessageCompanion = TimeUnit.SECONDS.toNanos(1L);
    }

    public static Deadline IsEnabledMessageCompanion(long j, TimeUnit timeUnit, Ticker ticker) {
        if (timeUnit != null) {
            return new Deadline(ticker, timeUnit.toNanos(j));
        }
        throw new NullPointerException("units");
    }

    private Deadline(Ticker ticker, long j) {
        this(ticker, ticker.IsEnabledMessage(), j, true);
    }

    private Deadline(Ticker ticker, long j, long j2, boolean z) {
        this.ColorUtilsCompanion = ticker;
        long jMin = Math.min(IsEnabledMessage, Math.max(ColorUtils, j2));
        this.FlutterError = j + jMin;
        this.WakelockPlusApi = jMin <= 0;
    }

    public final boolean ColorUtilsCompanion() {
        if (!this.WakelockPlusApi) {
            if (this.FlutterError - this.ColorUtilsCompanion.IsEnabledMessage() > 0) {
                return false;
            }
            this.WakelockPlusApi = true;
        }
        return true;
    }

    public final long FlutterError(TimeUnit timeUnit) {
        long jIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        if (!this.WakelockPlusApi && this.FlutterError - jIsEnabledMessage <= 0) {
            this.WakelockPlusApi = true;
        }
        return timeUnit.convert(this.FlutterError - jIsEnabledMessage, TimeUnit.NANOSECONDS);
    }

    public final String toString() {
        long jFlutterError = FlutterError(TimeUnit.NANOSECONDS);
        long jAbs = Math.abs(jFlutterError);
        long j = IsEnabledMessageCompanion;
        long j2 = jAbs / j;
        long jAbs2 = Math.abs(jFlutterError) % j;
        StringBuilder sb = new StringBuilder();
        if (jFlutterError < 0) {
            sb.append('-');
        }
        sb.append(j2);
        if (jAbs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb.append("s from now");
        if (this.ColorUtilsCompanion != Messages_gKt) {
            StringBuilder sb2 = new StringBuilder(" (ticker=");
            sb2.append(this.ColorUtilsCompanion);
            sb2.append(")");
            sb.append(sb2.toString());
        }
        return sb.toString();
    }

    public final int hashCode() {
        return Arrays.asList(this.ColorUtilsCompanion, Long.valueOf(this.FlutterError)).hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Deadline)) {
            return false;
        }
        Deadline deadline = (Deadline) obj;
        Ticker ticker = this.ColorUtilsCompanion;
        if (ticker != null ? ticker == deadline.ColorUtilsCompanion : deadline.ColorUtilsCompanion == null) {
            return this.FlutterError == deadline.FlutterError;
        }
        return false;
    }

    static class SystemTicker extends Ticker {
        private SystemTicker() {
        }

        /* synthetic */ SystemTicker(byte b) {
            this();
        }

        @Override // io.grpc.Deadline.Ticker
        public final long IsEnabledMessage() {
            return System.nanoTime();
        }
    }

    static <T> T ColorUtils(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public final void IsEnabledMessage(Deadline deadline) {
        if (this.ColorUtilsCompanion == deadline.ColorUtilsCompanion) {
            return;
        }
        StringBuilder sb = new StringBuilder("Tickers (");
        sb.append(this.ColorUtilsCompanion);
        sb.append(" and ");
        sb.append(deadline.ColorUtilsCompanion);
        sb.append(") don't match. Custom Ticker should only be used in tests!");
        throw new AssertionError(sb.toString());
    }

    public static Deadline IsEnabledMessageCompanion(long j, TimeUnit timeUnit) {
        SystemTicker systemTicker = Messages_gKt;
        if (timeUnit != null) {
            return new Deadline(systemTicker, timeUnit.toNanos(j));
        }
        throw new NullPointerException("units");
    }
}
