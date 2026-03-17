package androidx.media3.common.util;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public final class TimestampAdjuster {
    private final ThreadLocal<Long> ColorUtils = new ThreadLocal<>();
    private long ColorUtilsCompanion;
    private long FlutterError;
    private long IsEnabledMessage;

    public TimestampAdjuster(long j) {
        WakelockPlusApiCompanion(j);
    }

    public final void ColorUtilsCompanion(boolean z, long j, long j2) throws InterruptedException, TimeoutException {
        synchronized (this) {
            Assertions.FlutterError(this.IsEnabledMessage == com.appsamurai.storyly.exoplayer2.common.util.TimestampAdjuster.MODE_SHARED);
            if (FlutterError()) {
                return;
            }
            if (z) {
                this.ColorUtils.set(Long.valueOf(j));
            } else {
                long jElapsedRealtime = 0;
                long j3 = j2;
                while (!FlutterError()) {
                    if (j2 == 0) {
                        wait();
                    } else {
                        Assertions.FlutterError(j3 > 0);
                        long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime();
                        wait(j3);
                        jElapsedRealtime += android.os.SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime >= j2 && !FlutterError()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("TimestampAdjuster failed to initialize in ");
                            sb.append(j2);
                            sb.append(" milliseconds");
                            throw new TimeoutException(sb.toString());
                        }
                        j3 = j2 - jElapsedRealtime;
                    }
                }
            }
        }
    }

    public final long IsEnabledMessage() {
        long j;
        synchronized (this) {
            j = this.IsEnabledMessage;
            if (j == Long.MAX_VALUE || j == com.appsamurai.storyly.exoplayer2.common.util.TimestampAdjuster.MODE_SHARED) {
                j = C.TIME_UNSET;
            }
        }
        return j;
    }

    public final long IsEnabledMessageCompanion() {
        long jIsEnabledMessage;
        synchronized (this) {
            long j = this.FlutterError;
            jIsEnabledMessage = j != C.TIME_UNSET ? j + this.ColorUtilsCompanion : IsEnabledMessage();
        }
        return jIsEnabledMessage;
    }

    public final long ColorUtils() {
        long j;
        synchronized (this) {
            j = this.ColorUtilsCompanion;
        }
        return j;
    }

    public final void WakelockPlusApiCompanion(long j) {
        synchronized (this) {
            this.IsEnabledMessage = j;
            this.ColorUtilsCompanion = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
            this.FlutterError = C.TIME_UNSET;
        }
    }

    public final long FlutterError(long j) {
        synchronized (this) {
            if (j == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            long j2 = this.FlutterError;
            if (j2 != C.TIME_UNSET) {
                long j3 = (j2 * 90000) / 1000000;
                long j4 = (4294967296L + j3) / 8589934592L;
                long j5 = ((j4 - 1) * 8589934592L) + j;
                j += j4 * 8589934592L;
                if (Math.abs(j5 - j3) < Math.abs(j - j3)) {
                    j = j5;
                }
            }
            return IsEnabledMessage((j * 1000000) / 90000);
        }
    }

    public final long ColorUtils(long j) {
        long j2;
        synchronized (this) {
            if (j == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            long j3 = this.FlutterError;
            if (j3 != C.TIME_UNSET) {
                long j4 = (j3 * 90000) / 1000000;
                long j5 = j4 / 8589934592L;
                Long.signum(j5);
                long j6 = (j5 * 8589934592L) + j;
                j2 = j + ((j5 + 1) * 8589934592L);
                if (j6 >= j4) {
                    j2 = j6;
                }
            } else {
                j2 = j;
            }
            return IsEnabledMessage((j2 * 1000000) / 90000);
        }
    }

    public final long IsEnabledMessage(long j) {
        synchronized (this) {
            if (j == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            if (!FlutterError()) {
                long jLongValue = this.IsEnabledMessage;
                if (jLongValue == com.appsamurai.storyly.exoplayer2.common.util.TimestampAdjuster.MODE_SHARED) {
                    jLongValue = ((Long) Assertions.FlutterError(this.ColorUtils.get())).longValue();
                }
                this.ColorUtilsCompanion = jLongValue - j;
                notifyAll();
            }
            this.FlutterError = j;
            return j + this.ColorUtilsCompanion;
        }
    }

    public final boolean FlutterError() {
        boolean z;
        synchronized (this) {
            z = this.ColorUtilsCompanion != C.TIME_UNSET;
        }
        return z;
    }

    public static long IsEnabledMessageCompanion(long j) {
        return (j * 1000000) / 90000;
    }

    public static long ColorUtilsCompanion(long j) {
        return ((j * 90000) / 1000000) % 8589934592L;
    }
}
