package io.grpc.internal;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class LogExceptionRunnable implements Runnable {
    private static final Logger ColorUtils = Logger.getLogger(LogExceptionRunnable.class.getName());
    private final Runnable FlutterError;

    public LogExceptionRunnable(Runnable runnable) {
        this.FlutterError = (Runnable) Preconditions.checkNotNull(runnable, "task");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.FlutterError.run();
        } catch (Throwable th) {
            Logger logger = ColorUtils;
            Level level = Level.SEVERE;
            StringBuilder sb = new StringBuilder("Exception while executing runnable ");
            sb.append(this.FlutterError);
            logger.log(level, sb.toString(), th);
            Throwables.throwIfUnchecked(th);
            throw new AssertionError(th);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogExceptionRunnable(");
        sb.append(this.FlutterError);
        sb.append(")");
        return sb.toString();
    }
}
