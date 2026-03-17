package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\"J\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010 \u001a\u00020#H\u0016¢\u0006\u0004\b\u001b\u0010$J\u0017\u0010\f\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020%H\u0016¢\u0006\u0004\b\f\u0010&J\u0017\u0010\u000e\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020'H\u0016¢\u0006\u0004\b\u000e\u0010(J\u0017\u0010)\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u001aH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020#H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020#H\u0016¢\u0006\u0004\b-\u0010,J\u0017\u0010+\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u001aH\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0007\u0010*J\u0017\u0010.\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u001aH\u0016¢\u0006\u0004\b.\u0010*J\u0017\u0010\f\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\f\u0010/J'\u0010)\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001aH\u0016¢\u0006\u0004\b)\u00100R\u0015\u0010\u0007\u001a\u00020\u00068×\u0002X\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u00102R\u0016\u0010\u001e\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001e\u00103R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u00104"}, d2 = {"Lokio/RealBufferedSink;", "Lokio/BufferedSink;", "Lokio/Sink;", "p0", "<init>", "(Lokio/Sink;)V", "Lokio/Buffer;", "IsEnabledMessage", "()Lokio/Buffer;", "", "close", "()V", "ColorUtilsCompanion", "()Lokio/BufferedSink;", "IsEnabledMessageCompanion", "flush", "", "isOpen", "()Z", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "", "toString", "()Ljava/lang/String;", "Ljava/nio/ByteBuffer;", "", "write", "(Ljava/nio/ByteBuffer;)I", "", "ColorUtils", "([B)Lokio/BufferedSink;", "p1", "p2", "([BII)Lokio/BufferedSink;", "", "(Lokio/Buffer;J)V", "Lokio/ByteString;", "(Lokio/ByteString;)Lokio/BufferedSink;", "Lokio/Source;", "(Lokio/Source;)J", "FlutterError", "(I)Lokio/BufferedSink;", "ToggleMessageCompanion", "(J)Lokio/BufferedSink;", "ArtificialStackFrames", "WakelockPlusApiCompanion", "(Ljava/lang/String;)Lokio/BufferedSink;", "(Ljava/lang/String;II)Lokio/BufferedSink;", "WakelockPlusApi", "Lokio/Buffer;", "Z", "Lokio/Sink;"}, k = 1, mv = {1, 4, 1})
public final class RealBufferedSink implements BufferedSink {
    public boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Buffer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final Sink ColorUtilsCompanion;

    public RealBufferedSink(Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "");
        this.ColorUtilsCompanion = sink;
        this.IsEnabledMessageCompanion = new Buffer();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.IsEnabledMessageCompanion.write(p0);
        IsEnabledMessageCompanion();
        return iWrite;
    }

    @Override // okio.Sink
    public final void write(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        this.IsEnabledMessageCompanion.write(p0, p1);
        IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink ColorUtilsCompanion(ByteString p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        Buffer buffer = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils(buffer, 0, p0.ColorUtilsCompanion());
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink ColorUtilsCompanion(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        Buffer buffer = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        buffer.FlutterError(p0, 0, p0.length());
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink FlutterError(String p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        this.IsEnabledMessageCompanion.FlutterError(p0, p1, p2);
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink ColorUtils(byte[] p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        Buffer buffer = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        buffer.ColorUtils(p0, 0, p0.length);
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink ColorUtils(byte[] p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        this.IsEnabledMessageCompanion.ColorUtils(p0, p1, p2);
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final long IsEnabledMessageCompanion(Source p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        long j = 0;
        while (true) {
            long j2 = p0.read(this.IsEnabledMessageCompanion, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            IsEnabledMessageCompanion();
        }
    }

    @Override // okio.BufferedSink
    public final BufferedSink FlutterError(int p0) {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        this.IsEnabledMessageCompanion.FlutterError(p0);
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink WakelockPlusApiCompanion(int p0) {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion(p0);
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink ToggleMessageCompanion(int p0) {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        this.IsEnabledMessageCompanion.ToggleMessageCompanion(p0);
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink ToggleMessageCompanion(long p0) {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        this.IsEnabledMessageCompanion.ToggleMessageCompanion(p0);
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink ArtificialStackFrames(long p0) {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        this.IsEnabledMessageCompanion.ArtificialStackFrames(p0);
        return IsEnabledMessageCompanion();
    }

    @Override // okio.BufferedSink
    public final BufferedSink IsEnabledMessageCompanion() throws IOException {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        long jFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        if (jFlutterError > 0) {
            this.ColorUtilsCompanion.write(this.IsEnabledMessageCompanion, jFlutterError);
        }
        return this;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Throwable th;
        if (this.ColorUtils) {
            return;
        }
        try {
            th = null;
            if (this.IsEnabledMessageCompanion.size > 0) {
                Sink sink = this.ColorUtilsCompanion;
                Buffer buffer = this.IsEnabledMessageCompanion;
                sink.write(buffer, buffer.size);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.ColorUtilsCompanion.close();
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
        return this.ColorUtilsCompanion.getFlutterError();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("buffer(");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // okio.BufferedSink
    public final BufferedSink ColorUtilsCompanion() throws IOException {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        long j = this.IsEnabledMessageCompanion.size;
        if (j > 0) {
            this.ColorUtilsCompanion.write(this.IsEnabledMessageCompanion, j);
        }
        return this;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.IsEnabledMessageCompanion.size > 0) {
            Sink sink = this.ColorUtilsCompanion;
            Buffer buffer = this.IsEnabledMessageCompanion;
            sink.write(buffer, buffer.size);
        }
        this.ColorUtilsCompanion.flush();
    }

    public final BufferedSink IsEnabledMessage(int p0) {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("closed".toString());
        }
        this.IsEnabledMessageCompanion.ToggleMessageCompanion(Util.ColorUtilsCompanion(p0));
        return IsEnabledMessageCompanion();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.ColorUtils;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: WakelockPlusApi */
    public final Buffer getIsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final Buffer getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
