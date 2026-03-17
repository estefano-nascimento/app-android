package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import okio.internal.BufferKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ\u000f\u0010\u001a\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010 \u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010#J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020$H\u0016¢\u0006\u0004\b\u0013\u0010%J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010\u0015\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010+J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020(H\u0016¢\u0006\u0004\b\u0015\u00100J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u00101J\u000f\u00102\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010/J\u000f\u00103\u001a\u00020\u001fH\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\rH\u0016¢\u0006\u0004\b5\u0010/J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010\u0015\u001a\u00020:2\u0006\u0010\u0003\u001a\u000209H\u0016¢\u0006\u0004\b\u0015\u0010;J\u0017\u0010\u0010\u001a\u00020:2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010<J\u000f\u0010=\u001a\u00020:H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010\u0013\u001a\u00020:2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010<J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010?J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010@J\u0017\u0010\u0015\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020AH\u0016¢\u0006\u0004\b\u0015\u0010BJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\n\u0010@J\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020:H\u0016¢\u0006\u0004\bF\u0010>R\u0015\u0010,\u001a\u00020\"8×\u0002X\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010\u0015\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010IR\u0016\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010JR\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010K"}, d2 = {"Lokio/RealBufferedSource;", "Lokio/BufferedSource;", "Lokio/Source;", "p0", "<init>", "(Lokio/Source;)V", "", "close", "()V", "", "WakelockPlusApiCompanion", "()Z", "", "", "p1", "p2", "ColorUtilsCompanion", "(BJJ)J", "Lokio/ByteString;", "FlutterError", "(Lokio/ByteString;)J", "IsEnabledMessage", "Ljava/io/InputStream;", "ToggleMessage", "()Ljava/io/InputStream;", "isOpen", "ToggleMessageCompanion", "()Lokio/BufferedSource;", "IsEnabledMessageCompanion", "(JLokio/ByteString;)Z", "Ljava/nio/ByteBuffer;", "", "read", "(Ljava/nio/ByteBuffer;)I", "Lokio/Buffer;", "(Lokio/Buffer;J)J", "Lokio/Sink;", "(Lokio/Sink;)J", "Messages_gKt", "()B", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()[B", "(J)[B", "ColorUtils", "(J)Lokio/ByteString;", "WakelockPlusApiCompanioncodec2", "()J", "([B)V", "(Lokio/Buffer;J)V", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()I", "ArtificialStackFrames", "", "CoroutineDebuggingKt", "()S", "Ljava/nio/charset/Charset;", "", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "(J)Ljava/lang/String;", "ICustomTabsCallbackDefault", "()Ljava/lang/String;", "(J)Z", "(J)V", "Lokio/Options;", "(Lokio/Options;)I", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "toString", "WakelockPlusApi", "()Lokio/Buffer;", "Lokio/Buffer;", "Z", "Lokio/Source;"}, k = 1, mv = {1, 4, 1})
public final class RealBufferedSource implements BufferedSource {
    public final Source ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Buffer IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean FlutterError;

    public RealBufferedSource(Source source) {
        Intrinsics.checkNotNullParameter(source, "");
        this.ColorUtilsCompanion = source;
        this.IsEnabledMessage = new Buffer();
    }

    @Override // okio.BufferedSource
    public final String IsEnabledMessage(Charset p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        Buffer buffer = this.IsEnabledMessage;
        Intrinsics.checkNotNullParameter(p0, "");
        return buffer.IsEnabledMessageCompanion(buffer.size, p0);
    }

    @Override // okio.BufferedSource
    public final String ICustomTabsCallbackDefault() {
        return FlutterError(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public final long FlutterError(ByteString p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("closed".toString());
        }
        long jMax = 0;
        while (true) {
            long jFlutterError = this.IsEnabledMessage.FlutterError(p0, jMax);
            if (jFlutterError != -1) {
                return jFlutterError;
            }
            long j = this.IsEnabledMessage.size;
            if (this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, (j - ((long) p0.ColorUtilsCompanion())) + 1);
        }
    }

    @Override // okio.BufferedSource
    public final long IsEnabledMessage(ByteString p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("closed".toString());
        }
        long jMax = 0;
        while (true) {
            long jIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(p0, jMax);
            if (jIsEnabledMessage != -1) {
                return jIsEnabledMessage;
            }
            long j = this.IsEnabledMessage.size;
            if (this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    @Override // okio.BufferedSource
    public final InputStream ToggleMessage() {
        return new InputStream() { // from class: okio.RealBufferedSource$inputStream$1
            @Override // java.io.InputStream
            public final int read() throws IOException {
                if (this.IsEnabledMessageCompanion.FlutterError) {
                    throw new IOException("closed");
                }
                if (this.IsEnabledMessageCompanion.IsEnabledMessage.size == 0 && this.IsEnabledMessageCompanion.ColorUtilsCompanion.read(this.IsEnabledMessageCompanion.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return this.IsEnabledMessageCompanion.IsEnabledMessage.Messages_gKt() & 255;
            }

            @Override // java.io.InputStream
            public final int read(byte[] p0, int p1, int p2) throws IOException {
                Intrinsics.checkNotNullParameter(p0, "");
                if (this.IsEnabledMessageCompanion.FlutterError) {
                    throw new IOException("closed");
                }
                Util.IsEnabledMessageCompanion(p0.length, p1, p2);
                if (this.IsEnabledMessageCompanion.IsEnabledMessage.size == 0 && this.IsEnabledMessageCompanion.ColorUtilsCompanion.read(this.IsEnabledMessageCompanion.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return this.IsEnabledMessageCompanion.IsEnabledMessage.FlutterError(p0, p1, p2);
            }

            @Override // java.io.InputStream
            public final int available() throws IOException {
                if (this.IsEnabledMessageCompanion.FlutterError) {
                    throw new IOException("closed");
                }
                return (int) Math.min(this.IsEnabledMessageCompanion.IsEnabledMessage.size, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                this.IsEnabledMessageCompanion.close();
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.IsEnabledMessageCompanion);
                sb.append(".inputStream()");
                return sb.toString();
            }
        };
    }

    @Override // okio.BufferedSource
    public final void Messages_gKt(long p0) throws EOFException {
        if (!ToggleMessage(p0)) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public final int IsEnabledMessage(Options p0) throws EOFException {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            int iIsEnabledMessageCompanion = BufferKt.IsEnabledMessageCompanion(this.IsEnabledMessage, p0, true);
            if (iIsEnabledMessageCompanion != -2) {
                if (iIsEnabledMessageCompanion != -1) {
                    this.IsEnabledMessage.WakelockPlusApiCompanion(p0.IsEnabledMessage[iIsEnabledMessageCompanion].ColorUtilsCompanion());
                    return iIsEnabledMessageCompanion;
                }
            } else if (this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // okio.BufferedSource
    public final byte[] WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException {
        this.IsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        Buffer buffer = this.IsEnabledMessage;
        return buffer.IsEnabledMessage(buffer.size);
    }

    @Override // okio.BufferedSource
    public final void IsEnabledMessage(byte[] p0) throws EOFException {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            if (ToggleMessage(p0.length)) {
                this.IsEnabledMessage.IsEnabledMessage(p0);
                return;
            }
            throw new EOFException();
        } catch (EOFException e) {
            int i = 0;
            while (this.IsEnabledMessage.size > 0) {
                Buffer buffer = this.IsEnabledMessage;
                int iFlutterError = buffer.FlutterError(p0, i, (int) buffer.size);
                if (iFlutterError == -1) {
                    throw new AssertionError();
                }
                i += iFlutterError;
            }
            throw e;
        }
    }

    @Override // okio.BufferedSource
    public final long FlutterError(Sink p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        long j = 0;
        while (this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long jFlutterError = this.IsEnabledMessage.FlutterError();
            if (jFlutterError > 0) {
                j += jFlutterError;
                p0.write(this.IsEnabledMessage, jFlutterError);
            }
        }
        if (this.IsEnabledMessage.size <= 0) {
            return j;
        }
        long j2 = j + this.IsEnabledMessage.size;
        Buffer buffer = this.IsEnabledMessage;
        p0.write(buffer, buffer.size);
        return j2;
    }

    @Override // okio.BufferedSource
    public final String FlutterError(long p0) throws EOFException {
        if (p0 < 0) {
            StringBuilder sb = new StringBuilder("limit < 0: ");
            sb.append(p0);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j = p0 == Long.MAX_VALUE ? Long.MAX_VALUE : p0 + 1;
        long jColorUtilsCompanion = ColorUtilsCompanion((byte) 10, 0L, j);
        if (jColorUtilsCompanion != -1) {
            return BufferKt.IsEnabledMessageCompanion(this.IsEnabledMessage, jColorUtilsCompanion);
        }
        if (j < Long.MAX_VALUE && ToggleMessage(j) && this.IsEnabledMessage.IsEnabledMessageCompanion(j - 1) == 13 && ToggleMessage(1 + j) && this.IsEnabledMessage.IsEnabledMessageCompanion(j) == 10) {
            return BufferKt.IsEnabledMessageCompanion(this.IsEnabledMessage, j);
        }
        Buffer buffer = new Buffer();
        Buffer buffer2 = this.IsEnabledMessage;
        buffer2.ColorUtilsCompanion(buffer, 0L, Math.min(32L, buffer2.size));
        StringBuilder sb2 = new StringBuilder("\\n not found: limit=");
        sb2.append(Math.min(this.IsEnabledMessage.size, p0));
        sb2.append(" content=");
        sb2.append(buffer.ColorUtils(buffer.size).FlutterError());
        sb2.append("…");
        throw new EOFException(sb2.toString());
    }

    public final long ColorUtilsCompanion(byte p0, long p1, long p2) {
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("closed".toString());
        }
        if (p2 < 0) {
            StringBuilder sb = new StringBuilder("fromIndex=");
            sb.append(0L);
            sb.append(" toIndex=");
            sb.append(p2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        while (p1 < p2) {
            long jFlutterError = this.IsEnabledMessage.FlutterError(p0, p1, p2);
            if (jFlutterError != -1) {
                return jFlutterError;
            }
            long j = this.IsEnabledMessage.size;
            if (j >= p2 || this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            p1 = Math.max(p1, j);
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public final BufferedSource ToggleMessageCompanion() {
        return Okio.IsEnabledMessage(new PeekSource(this));
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.FlutterError) {
            return;
        }
        this.FlutterError = true;
        this.ColorUtilsCompanion.close();
        Buffer buffer = this.IsEnabledMessage;
        buffer.WakelockPlusApiCompanion(buffer.size);
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public final Timeout getIsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.getIsEnabledMessageCompanion();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("buffer(");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // okio.BufferedSource
    public final boolean WakelockPlusApiCompanion() {
        if (!this.FlutterError) {
            return this.IsEnabledMessage.size == 0 && this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.BufferedSource
    public final boolean IsEnabledMessageCompanion(long p0, ByteString p1) {
        Intrinsics.checkNotNullParameter(p1, "");
        int iColorUtilsCompanion = p1.ColorUtilsCompanion();
        Intrinsics.checkNotNullParameter(p1, "");
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("closed".toString());
        }
        if (p0 >= 0 && iColorUtilsCompanion >= 0 && p1.ColorUtilsCompanion() >= iColorUtilsCompanion) {
            for (int i = 0; i < iColorUtilsCompanion; i++) {
                long j = ((long) i) + p0;
                if (ToggleMessage(1 + j) && this.IsEnabledMessage.IsEnabledMessageCompanion(j) == p1.ColorUtils(i)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessage.size == 0 && this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.IsEnabledMessage.read(p0);
    }

    @Override // okio.Source
    public final long read(Buffer p0, long p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.IsEnabledMessage.size == 0 && this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.IsEnabledMessage.read(p0, Math.min(p1, this.IsEnabledMessage.size));
    }

    @Override // okio.BufferedSource
    public final byte Messages_gKt() throws EOFException {
        if (ToggleMessage(1L)) {
            return this.IsEnabledMessage.Messages_gKt();
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final byte[] IsEnabledMessage(long p0) throws EOFException {
        if (ToggleMessage(p0)) {
            return this.IsEnabledMessage.IsEnabledMessage(p0);
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final ByteString ColorUtils(long p0) throws EOFException {
        if (ToggleMessage(p0)) {
            return this.IsEnabledMessage.ColorUtils(p0);
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final long WakelockPlusApiCompanioncodec2() throws EOFException {
        byte bIsEnabledMessageCompanion;
        if (ToggleMessage(1L)) {
            long j = 0;
            while (true) {
                long j2 = j + 1;
                if (!ToggleMessage(j2)) {
                    break;
                }
                bIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(j);
                if ((bIsEnabledMessageCompanion < 48 || bIsEnabledMessageCompanion > 57) && !(j == 0 && bIsEnabledMessageCompanion == 45)) {
                    break;
                }
                j = j2;
            }
            if (j == 0) {
                StringBuilder sb = new StringBuilder("Expected leading [0-9] or '-' character but was 0x");
                String string = Integer.toString(bIsEnabledMessageCompanion, CharsKt.checkRadix(CharsKt.checkRadix(16)));
                Intrinsics.checkNotNullExpressionValue(string, "");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            return this.IsEnabledMessage.WakelockPlusApiCompanioncodec2();
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final void IsEnabledMessage(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            if (ToggleMessage(p1)) {
                this.IsEnabledMessage.IsEnabledMessage(p0, p1);
                return;
            }
            throw new EOFException();
        } catch (EOFException e) {
            p0.IsEnabledMessageCompanion(this.IsEnabledMessage);
            throw e;
        }
    }

    @Override // okio.BufferedSource
    public final long WakelockPlusApiCodec() throws EOFException {
        byte bIsEnabledMessageCompanion;
        if (ToggleMessage(1L)) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (!ToggleMessage(i2)) {
                    break;
                }
                bIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(i);
                if ((bIsEnabledMessageCompanion < 48 || bIsEnabledMessageCompanion > 57) && ((bIsEnabledMessageCompanion < 97 || bIsEnabledMessageCompanion > 102) && (bIsEnabledMessageCompanion < 65 || bIsEnabledMessageCompanion > 70))) {
                    break;
                }
                i = i2;
            }
            if (i == 0) {
                StringBuilder sb = new StringBuilder("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bIsEnabledMessageCompanion, CharsKt.checkRadix(CharsKt.checkRadix(16)));
                Intrinsics.checkNotNullExpressionValue(string, "");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            return this.IsEnabledMessage.WakelockPlusApiCodec();
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final int WakelockPlusApiCompanionExternalSyntheticLambda0() throws EOFException {
        if (ToggleMessage(4L)) {
            return this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final long ArtificialStackFrames() throws EOFException {
        if (ToggleMessage(8L)) {
            return this.IsEnabledMessage.ArtificialStackFrames();
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final short CoroutineDebuggingKt() throws EOFException {
        if (ToggleMessage(2L)) {
            return this.IsEnabledMessage.CoroutineDebuggingKt();
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final String ColorUtilsCompanion(long p0) throws EOFException {
        if (!ToggleMessage(p0)) {
            throw new EOFException();
        }
        return this.IsEnabledMessage.IsEnabledMessageCompanion(p0, Charsets.UTF_8);
    }

    @Override // okio.BufferedSource
    public final boolean ToggleMessage(long p0) {
        if (p0 < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(p0);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("closed".toString());
        }
        while (this.IsEnabledMessage.size < p0) {
            if (this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.BufferedSource
    public final void WakelockPlusApiCompanion(long p0) {
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("closed".toString());
        }
        while (p0 > 0) {
            if (this.IsEnabledMessage.size == 0 && this.ColorUtilsCompanion.read(this.IsEnabledMessage, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(p0, this.IsEnabledMessage.size);
            this.IsEnabledMessage.WakelockPlusApiCompanion(jMin);
            p0 -= jMin;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.FlutterError;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final Buffer getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
