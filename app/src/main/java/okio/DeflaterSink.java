package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b"}, d2 = {"Lokio/DeflaterSink;", "Lokio/Sink;", "", "close", "()V", "", "p0", "ColorUtils", "(Z)V", "flush", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "", "toString", "()Ljava/lang/String;", "Lokio/Buffer;", "", "p1", "write", "(Lokio/Buffer;J)V", "IsEnabledMessageCompanion", "Z", "Ljava/util/zip/Deflater;", "ColorUtilsCompanion", "Ljava/util/zip/Deflater;", "Lokio/BufferedSink;", "Lokio/BufferedSink;", "IsEnabledMessage"}, k = 1, mv = {1, 4, 1})
public final class DeflaterSink implements Sink {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BufferedSink IsEnabledMessage;
    final Deflater ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;

    final void ColorUtils(boolean p0) throws IOException {
        Segment segmentColorUtilsCompanion;
        int iDeflate;
        Buffer isEnabledMessage = this.IsEnabledMessage.getIsEnabledMessage();
        while (true) {
            segmentColorUtilsCompanion = isEnabledMessage.ColorUtilsCompanion(1);
            if (p0) {
                iDeflate = this.ColorUtilsCompanion.deflate(segmentColorUtilsCompanion.data, segmentColorUtilsCompanion.limit, 8192 - segmentColorUtilsCompanion.limit, 2);
            } else {
                iDeflate = this.ColorUtilsCompanion.deflate(segmentColorUtilsCompanion.data, segmentColorUtilsCompanion.limit, 8192 - segmentColorUtilsCompanion.limit);
            }
            if (iDeflate > 0) {
                segmentColorUtilsCompanion.limit += iDeflate;
                isEnabledMessage.size += (long) iDeflate;
                this.IsEnabledMessage.IsEnabledMessageCompanion();
            } else if (this.ColorUtilsCompanion.needsInput()) {
                break;
            }
        }
        if (segmentColorUtilsCompanion.pos == segmentColorUtilsCompanion.limit) {
            isEnabledMessage.head = segmentColorUtilsCompanion.IsEnabledMessage();
            SegmentPool.ColorUtilsCompanion(segmentColorUtilsCompanion);
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        ColorUtils(true);
        this.IsEnabledMessage.flush();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.ColorUtils) {
            return;
        }
        try {
            this.ColorUtilsCompanion.finish();
            ColorUtils(false);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.ColorUtilsCompanion.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.IsEnabledMessage.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.ColorUtils = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout */
    public final Timeout getFlutterError() {
        return this.IsEnabledMessage.getFlutterError();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeflaterSink(");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    @Override // okio.Sink
    public final void write(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        Util.IsEnabledMessageCompanion(p0.size, 0L, p1);
        while (p1 > 0) {
            Segment segment = p0.head;
            Intrinsics.checkNotNull(segment);
            int iMin = (int) Math.min(p1, segment.limit - segment.pos);
            this.ColorUtilsCompanion.setInput(segment.data, segment.pos, iMin);
            ColorUtils(false);
            long j = iMin;
            p0.size -= j;
            segment.pos += iMin;
            if (segment.pos == segment.limit) {
                p0.head = segment.IsEnabledMessage();
                SegmentPool.ColorUtilsCompanion(segment);
            }
            p1 -= j;
        }
    }
}
