package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u000f\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lokio/InflaterSource;", "Lokio/Source;", "Lokio/BufferedSource;", "p0", "Ljava/util/zip/Inflater;", "p1", "<init>", "(Lokio/BufferedSource;Ljava/util/zip/Inflater;)V", "", "close", "()V", "Lokio/Buffer;", "", "read", "(Lokio/Buffer;J)J", "FlutterError", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "", "IsEnabledMessage", "I", "ColorUtilsCompanion", "", "Z", "Ljava/util/zip/Inflater;", "IsEnabledMessageCompanion", "Lokio/BufferedSource;"}, k = 1, mv = {1, 4, 1})
public final class InflaterSource implements Source {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Inflater IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtilsCompanion;
    private final BufferedSource IsEnabledMessageCompanion;

    public InflaterSource(BufferedSource bufferedSource, Inflater inflater) {
        Intrinsics.checkNotNullParameter(bufferedSource, "");
        Intrinsics.checkNotNullParameter(inflater, "");
        this.IsEnabledMessageCompanion = bufferedSource;
        this.IsEnabledMessage = inflater;
    }

    @Override // okio.Source
    public final long read(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        do {
            long jFlutterError = FlutterError(p0, p1);
            if (jFlutterError > 0) {
                return jFlutterError;
            }
            if (this.IsEnabledMessage.finished() || this.IsEnabledMessage.needsDictionary()) {
                return -1L;
            }
        } while (!this.IsEnabledMessageCompanion.WakelockPlusApiCompanion());
        throw new EOFException("source exhausted prematurely");
    }

    private long FlutterError(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("closed".toString());
        }
        if (p1 == 0) {
            return 0L;
        }
        try {
            Segment segmentColorUtilsCompanion = p0.ColorUtilsCompanion(1);
            int iMin = (int) Math.min(p1, 8192 - segmentColorUtilsCompanion.limit);
            if (this.IsEnabledMessage.needsInput() && !this.IsEnabledMessageCompanion.WakelockPlusApiCompanion()) {
                Segment segment = this.IsEnabledMessageCompanion.getIsEnabledMessage().head;
                Intrinsics.checkNotNull(segment);
                this.ColorUtilsCompanion = segment.limit - segment.pos;
                this.IsEnabledMessage.setInput(segment.data, segment.pos, this.ColorUtilsCompanion);
            }
            int iInflate = this.IsEnabledMessage.inflate(segmentColorUtilsCompanion.data, segmentColorUtilsCompanion.limit, iMin);
            int i = this.ColorUtilsCompanion;
            if (i != 0) {
                int remaining = i - this.IsEnabledMessage.getRemaining();
                this.ColorUtilsCompanion -= remaining;
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanion(remaining);
            }
            if (iInflate > 0) {
                segmentColorUtilsCompanion.limit += iInflate;
                long j = iInflate;
                p0.size += j;
                return j;
            }
            if (segmentColorUtilsCompanion.pos == segmentColorUtilsCompanion.limit) {
                p0.head = segmentColorUtilsCompanion.IsEnabledMessage();
                SegmentPool.ColorUtilsCompanion(segmentColorUtilsCompanion);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public final Timeout getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion.getIsEnabledMessageCompanion();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.FlutterError) {
            return;
        }
        this.IsEnabledMessage.end();
        this.FlutterError = true;
        this.IsEnabledMessageCompanion.close();
    }
}
