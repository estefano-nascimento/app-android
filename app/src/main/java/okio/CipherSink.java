package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Lokio/CipherSink;", "Lokio/Sink;", "", "close", "()V", "", "ColorUtilsCompanion", "()Ljava/lang/Throwable;", "flush", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "Lokio/Buffer;", "p0", "", "p1", "write", "(Lokio/Buffer;J)V", "", "IsEnabledMessage", "I", "Ljavax/crypto/Cipher;", "IsEnabledMessageCompanion", "Ljavax/crypto/Cipher;", "FlutterError", "", "Z", "Lokio/BufferedSink;", "ColorUtils", "Lokio/BufferedSink;"}, k = 1, mv = {1, 4, 1})
public final class CipherSink implements Sink {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BufferedSink ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Cipher FlutterError;

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        this.ColorUtilsCompanion.flush();
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout */
    public final Timeout getFlutterError() {
        return this.ColorUtilsCompanion.getFlutterError();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.IsEnabledMessageCompanion = true;
        Throwable thColorUtilsCompanion = ColorUtilsCompanion();
        try {
            this.ColorUtilsCompanion.close();
        } catch (Throwable th) {
            if (thColorUtilsCompanion == null) {
                thColorUtilsCompanion = th;
            }
        }
        if (thColorUtilsCompanion != null) {
            throw thColorUtilsCompanion;
        }
    }

    private final Throwable ColorUtilsCompanion() {
        int outputSize = this.FlutterError.getOutputSize(0);
        Throwable th = null;
        if (outputSize == 0) {
            return null;
        }
        Buffer isEnabledMessage = this.ColorUtilsCompanion.getIsEnabledMessage();
        Segment segmentColorUtilsCompanion = isEnabledMessage.ColorUtilsCompanion(outputSize);
        try {
            int iDoFinal = this.FlutterError.doFinal(segmentColorUtilsCompanion.data, segmentColorUtilsCompanion.limit);
            segmentColorUtilsCompanion.limit += iDoFinal;
            isEnabledMessage.size += (long) iDoFinal;
        } catch (Throwable th2) {
            th = th2;
        }
        if (segmentColorUtilsCompanion.pos == segmentColorUtilsCompanion.limit) {
            isEnabledMessage.head = segmentColorUtilsCompanion.IsEnabledMessage();
            SegmentPool.ColorUtilsCompanion(segmentColorUtilsCompanion);
        }
        return th;
    }

    @Override // okio.Sink
    public final void write(Buffer p0, long p1) throws IOException, ShortBufferException {
        Intrinsics.checkNotNullParameter(p0, "");
        Util.IsEnabledMessageCompanion(p0.size, 0L, p1);
        if (!(!this.IsEnabledMessageCompanion)) {
            throw new IllegalStateException("closed".toString());
        }
        while (p1 > 0) {
            Segment segment = p0.head;
            Intrinsics.checkNotNull(segment);
            int iMin = (int) Math.min(p1, segment.limit - segment.pos);
            Buffer isEnabledMessage = this.ColorUtilsCompanion.getIsEnabledMessage();
            int outputSize = this.FlutterError.getOutputSize(iMin);
            while (outputSize > 8192) {
                int i = this.IsEnabledMessage;
                if (iMin <= i) {
                    StringBuilder sb = new StringBuilder("Unexpected output size ");
                    sb.append(outputSize);
                    sb.append(" for input size ");
                    sb.append(iMin);
                    throw new IllegalStateException(sb.toString().toString());
                }
                iMin -= i;
                outputSize = this.FlutterError.getOutputSize(iMin);
            }
            Segment segmentColorUtilsCompanion = isEnabledMessage.ColorUtilsCompanion(outputSize);
            int iUpdate = this.FlutterError.update(segment.data, segment.pos, iMin, segmentColorUtilsCompanion.data, segmentColorUtilsCompanion.limit);
            segmentColorUtilsCompanion.limit += iUpdate;
            isEnabledMessage.size += (long) iUpdate;
            if (segmentColorUtilsCompanion.pos == segmentColorUtilsCompanion.limit) {
                isEnabledMessage.head = segmentColorUtilsCompanion.IsEnabledMessage();
                SegmentPool.ColorUtilsCompanion(segmentColorUtilsCompanion);
            }
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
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
