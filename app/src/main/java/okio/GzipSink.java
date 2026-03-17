package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00168G¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u0014\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001d"}, d2 = {"Lokio/GzipSink;", "Lokio/Sink;", "", "close", "()V", "flush", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "Lokio/Buffer;", "p0", "", "p1", "write", "(Lokio/Buffer;J)V", "", "FlutterError", "Z", "ColorUtilsCompanion", "Ljava/util/zip/CRC32;", "IsEnabledMessage", "Ljava/util/zip/CRC32;", "Ljava/util/zip/Deflater;", "ColorUtils", "Ljava/util/zip/Deflater;", "Lokio/DeflaterSink;", "Lokio/DeflaterSink;", "IsEnabledMessageCompanion", "Lokio/RealBufferedSink;", "Lokio/RealBufferedSink;"}, k = 1, mv = {1, 4, 1})
public final class GzipSink implements Sink {
    private final Deflater ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DeflaterSink IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CRC32 FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RealBufferedSink IsEnabledMessage;

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        this.IsEnabledMessageCompanion.flush();
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout */
    public final Timeout getFlutterError() {
        return this.IsEnabledMessage.getFlutterError();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.ColorUtilsCompanion) {
            return;
        }
        try {
            DeflaterSink deflaterSink = this.IsEnabledMessageCompanion;
            deflaterSink.ColorUtilsCompanion.finish();
            deflaterSink.ColorUtils(false);
            this.IsEnabledMessage.IsEnabledMessage((int) this.FlutterError.getValue());
            this.IsEnabledMessage.IsEnabledMessage((int) this.ColorUtils.getBytesRead());
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.ColorUtils.end();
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
        this.ColorUtilsCompanion = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.Sink
    public final void write(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (p1 == 0) {
            return;
        }
        Segment segment = p0.head;
        Intrinsics.checkNotNull(segment);
        long j = p1;
        while (j > 0) {
            int iMin = (int) Math.min(j, segment.limit - segment.pos);
            this.FlutterError.update(segment.data, segment.pos, iMin);
            j -= (long) iMin;
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
        }
        this.IsEnabledMessageCompanion.write(p0, p1);
    }
}
