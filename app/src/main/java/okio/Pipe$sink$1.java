package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import okio.Timeout;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lokio/Pipe$sink$1;", "Lokio/Sink;", "", "close", "()V", "flush", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "Lokio/Buffer;", "p0", "", "p1", "write", "(Lokio/Buffer;J)V", "FlutterError", "Lokio/Timeout;"}, k = 1, mv = {1, 4, 1})
public final class Pipe$sink$1 implements Sink {
    final /* synthetic */ Pipe ColorUtils;
    private final Timeout FlutterError;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
    
        r1 = kotlin.Unit.INSTANCE;
     */
    @Override // okio.Sink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void write(okio.Buffer r13, long r14) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Pipe$sink$1.write(okio.Buffer, long):void");
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() {
        Sink sink;
        boolean hasDeadline;
        synchronized (this.ColorUtils.ColorUtils) {
            if (!(!this.ColorUtils.ToggleMessageCompanion)) {
                throw new IllegalStateException("closed".toString());
            }
            if (this.ColorUtils.FlutterError) {
                throw new IOException("canceled");
            }
            sink = this.ColorUtils.IsEnabledMessageCompanion;
            if (sink == null) {
                if (this.ColorUtils.ToggleMessage && this.ColorUtils.ColorUtils.size > 0) {
                    throw new IOException("source is closed");
                }
                sink = null;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (sink != null) {
            Pipe pipe = this.ColorUtils;
            Timeout flutterError = sink.getFlutterError();
            Timeout flutterError2 = pipe.ColorUtilsCompanion.getFlutterError();
            long timeoutNanos = flutterError.getTimeoutNanos();
            Timeout.Companion companion = Timeout.INSTANCE;
            flutterError.timeout(Timeout.Companion.ColorUtils(flutterError2.getTimeoutNanos(), flutterError.getTimeoutNanos()), TimeUnit.NANOSECONDS);
            if (flutterError.getHasDeadline()) {
                long jDeadlineNanoTime = flutterError.deadlineNanoTime();
                if (flutterError2.getHasDeadline()) {
                    flutterError.deadlineNanoTime(Math.min(flutterError.deadlineNanoTime(), flutterError2.deadlineNanoTime()));
                }
                try {
                    sink.flush();
                    if (hasDeadline) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    flutterError.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                    if (flutterError2.getHasDeadline()) {
                        flutterError.deadlineNanoTime(jDeadlineNanoTime);
                    }
                }
            }
            if (flutterError2.getHasDeadline()) {
                flutterError.deadlineNanoTime(flutterError2.deadlineNanoTime());
            }
            try {
                sink.flush();
            } finally {
                flutterError.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                if (flutterError2.getHasDeadline()) {
                    flutterError.clearDeadline();
                }
            }
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean hasDeadline;
        synchronized (this.ColorUtils.ColorUtils) {
            if (this.ColorUtils.ToggleMessageCompanion) {
                return;
            }
            Sink sink = this.ColorUtils.IsEnabledMessageCompanion;
            if (sink == null) {
                if (this.ColorUtils.ToggleMessage && this.ColorUtils.ColorUtils.size > 0) {
                    throw new IOException("source is closed");
                }
                this.ColorUtils.ToggleMessageCompanion = true;
                Buffer buffer = this.ColorUtils.ColorUtils;
                if (buffer != null) {
                    buffer.notifyAll();
                    sink = null;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
            }
            Unit unit = Unit.INSTANCE;
            if (sink != null) {
                Pipe pipe = this.ColorUtils;
                Timeout flutterError = sink.getFlutterError();
                Timeout flutterError2 = pipe.ColorUtilsCompanion.getFlutterError();
                long timeoutNanos = flutterError.getTimeoutNanos();
                Timeout.Companion companion = Timeout.INSTANCE;
                flutterError.timeout(Timeout.Companion.ColorUtils(flutterError2.getTimeoutNanos(), flutterError.getTimeoutNanos()), TimeUnit.NANOSECONDS);
                if (flutterError.getHasDeadline()) {
                    long jDeadlineNanoTime = flutterError.deadlineNanoTime();
                    if (flutterError2.getHasDeadline()) {
                        flutterError.deadlineNanoTime(Math.min(flutterError.deadlineNanoTime(), flutterError2.deadlineNanoTime()));
                    }
                    try {
                        sink.close();
                        if (hasDeadline) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        flutterError.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                        if (flutterError2.getHasDeadline()) {
                            flutterError.deadlineNanoTime(jDeadlineNanoTime);
                        }
                    }
                }
                if (flutterError2.getHasDeadline()) {
                    flutterError.deadlineNanoTime(flutterError2.deadlineNanoTime());
                }
                try {
                    sink.close();
                } finally {
                    flutterError.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                    if (flutterError2.getHasDeadline()) {
                        flutterError.clearDeadline();
                    }
                }
            }
        }
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout, reason: from getter */
    public final Timeout getFlutterError() {
        return this.FlutterError;
    }
}
