package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lokio/OutputStreamSink;", "Lokio/Sink;", "Ljava/io/OutputStream;", "p0", "Lokio/Timeout;", "p1", "<init>", "(Ljava/io/OutputStream;Lokio/Timeout;)V", "", "close", "()V", "flush", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "", "toString", "()Ljava/lang/String;", "Lokio/Buffer;", "", "write", "(Lokio/Buffer;J)V", "ColorUtils", "Ljava/io/OutputStream;", "IsEnabledMessageCompanion", "FlutterError", "Lokio/Timeout;"}, k = 1, mv = {1, 4, 1})
final class OutputStreamSink implements Sink {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final OutputStream IsEnabledMessageCompanion;
    private final Timeout FlutterError;

    public OutputStreamSink(OutputStream outputStream, Timeout timeout) {
        Intrinsics.checkNotNullParameter(outputStream, "");
        Intrinsics.checkNotNullParameter(timeout, "");
        this.IsEnabledMessageCompanion = outputStream;
        this.FlutterError = timeout;
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        this.IsEnabledMessageCompanion.flush();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.IsEnabledMessageCompanion.close();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("sink(");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // okio.Sink
    public final void write(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        Util.IsEnabledMessageCompanion(p0.size, 0L, p1);
        while (p1 > 0) {
            this.FlutterError.throwIfReached();
            Segment segment = p0.head;
            Intrinsics.checkNotNull(segment);
            int iMin = (int) Math.min(p1, segment.limit - segment.pos);
            this.IsEnabledMessageCompanion.write(segment.data, segment.pos, iMin);
            segment.pos += iMin;
            long j = iMin;
            p1 -= j;
            p0.size -= j;
            if (segment.pos == segment.limit) {
                p0.head = segment.IsEnabledMessage();
                SegmentPool.ColorUtilsCompanion(segment);
            }
        }
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout, reason: from getter */
    public final Timeout getFlutterError() {
        return this.FlutterError;
    }
}
