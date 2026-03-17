package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lokio/BlackholeSink;", "Lokio/Sink;", "<init>", "()V", "", "close", "flush", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "Lokio/Buffer;", "p0", "", "p1", "write", "(Lokio/Buffer;J)V"}, k = 1, mv = {1, 4, 1})
final class BlackholeSink implements Sink {
    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.Sink
    public final void write(Buffer p0, long p1) throws EOFException {
        Intrinsics.checkNotNullParameter(p0, "");
        p0.WakelockPlusApiCompanion(p1);
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout */
    public final Timeout getFlutterError() {
        return Timeout.NONE;
    }
}
