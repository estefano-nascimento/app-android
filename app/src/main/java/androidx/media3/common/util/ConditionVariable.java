package androidx.media3.common.util;

/* JADX INFO: loaded from: classes6.dex */
public class ConditionVariable {
    public boolean ColorUtilsCompanion;
    private final Clock IsEnabledMessageCompanion;

    public ConditionVariable() {
        this(Clock.ColorUtilsCompanion);
    }

    public ConditionVariable(Clock clock) {
        this.IsEnabledMessageCompanion = clock;
    }

    public final boolean IsEnabledMessageCompanion() {
        synchronized (this) {
            if (this.ColorUtilsCompanion) {
                return false;
            }
            this.ColorUtilsCompanion = true;
            notifyAll();
            return true;
        }
    }

    public final boolean IsEnabledMessage() {
        boolean z;
        synchronized (this) {
            z = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = false;
        }
        return z;
    }

    public final boolean IsEnabledMessage(long j) throws InterruptedException {
        synchronized (this) {
            if (j <= 0) {
                return this.ColorUtilsCompanion;
            }
            long jFlutterError = this.IsEnabledMessageCompanion.FlutterError();
            long j2 = j + jFlutterError;
            if (j2 < jFlutterError) {
                synchronized (this) {
                    while (!this.ColorUtilsCompanion) {
                        wait();
                    }
                }
            } else {
                while (!this.ColorUtilsCompanion && jFlutterError < j2) {
                    wait(j2 - jFlutterError);
                    jFlutterError = this.IsEnabledMessageCompanion.FlutterError();
                }
            }
            return this.ColorUtilsCompanion;
        }
    }

    public final void FlutterError() {
        synchronized (this) {
            boolean z = false;
            while (!this.ColorUtilsCompanion) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final boolean ColorUtils() {
        boolean z;
        synchronized (this) {
            z = this.ColorUtilsCompanion;
        }
        return z;
    }
}
