package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lokio/InputStreamSource;", "Lokio/Source;", "Ljava/io/InputStream;", "p0", "Lokio/Timeout;", "p1", "<init>", "(Ljava/io/InputStream;Lokio/Timeout;)V", "", "close", "()V", "Lokio/Buffer;", "", "read", "(Lokio/Buffer;J)J", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/io/InputStream;", "IsEnabledMessageCompanion", "FlutterError", "Lokio/Timeout;", "IsEnabledMessage"}, k = 1, mv = {1, 4, 1})
final class InputStreamSource implements Source {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final InputStream IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Timeout IsEnabledMessage;

    public InputStreamSource(InputStream inputStream, Timeout timeout) {
        Intrinsics.checkNotNullParameter(inputStream, "");
        Intrinsics.checkNotNullParameter(timeout, "");
        this.IsEnabledMessageCompanion = inputStream;
        this.IsEnabledMessage = timeout;
    }

    @Override // okio.Source
    public final long read(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == 0) {
            return 0L;
        }
        if (p1 < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        try {
            this.IsEnabledMessage.throwIfReached();
            Segment segmentColorUtilsCompanion = p0.ColorUtilsCompanion(1);
            int i = this.IsEnabledMessageCompanion.read(segmentColorUtilsCompanion.data, segmentColorUtilsCompanion.limit, (int) Math.min(p1, 8192 - segmentColorUtilsCompanion.limit));
            if (i == -1) {
                if (segmentColorUtilsCompanion.pos != segmentColorUtilsCompanion.limit) {
                    return -1L;
                }
                p0.head = segmentColorUtilsCompanion.IsEnabledMessage();
                SegmentPool.ColorUtilsCompanion(segmentColorUtilsCompanion);
                return -1L;
            }
            segmentColorUtilsCompanion.limit += i;
            long j = i;
            p0.size += j;
            return j;
        } catch (AssertionError e) {
            if (Okio.IsEnabledMessage(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.IsEnabledMessageCompanion.close();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source(");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout, reason: from getter */
    public final Timeout getIsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
