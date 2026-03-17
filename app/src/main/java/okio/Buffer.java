package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.MediaPeriodQueue;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.events.eventsapi.EnrichmentAttributesGenerator;
import com.google.android.recaptcha.RecaptchaDefinitions;
import io.flutter.embedding.android.KeyboardMap;
import io.ktor.http.ContentDisposition;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Typography;
import okio.internal.BufferKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001eB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0006J\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\bJ%\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010!J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\"H\u0016¢\u0006\u0004\b\f\u0010#J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010$J\u0017\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\"H\u0016¢\u0006\u0004\b\u0007\u0010#J\u001f\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0007\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0015H\u0016¢\u0006\u0004\b(\u0010\u0019J\u000f\u0010)\u001a\u00020\u0001H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\"H\u0016¢\u0006\u0004\b\u001c\u0010+J\u0017\u0010-\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J'\u0010\f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020/2\u0006\u0010\u0010\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\f\u00100J\u001f\u0010-\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u00101J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u000202H\u0016¢\u0006\u0004\b\f\u00103J\u000f\u00104\u001a\u00020\u001bH\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020/H\u0016¢\u0006\u0004\b6\u00107J\u0017\u0010\u0007\u001a\u00020/2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0007\u00108J\u0017\u0010\u000e\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u00109J\u000f\u0010:\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010\rJ\u0017\u0010\u0007\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020/H\u0016¢\u0006\u0004\b\u0007\u0010;J\u001f\u0010\u0007\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0007\u0010<J\u000f\u0010=\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010\rJ\u000f\u0010>\u001a\u00020\u001eH\u0016¢\u0006\u0004\b>\u0010 J\u000f\u0010?\u001a\u00020\u000bH\u0016¢\u0006\u0004\b?\u0010\rJ\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010\u0007\u001a\u00020D2\u0006\u0010\u000f\u001a\u00020CH\u0016¢\u0006\u0004\b\u0007\u0010EJ\u001f\u0010\u001c\u001a\u00020D2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020CH\u0016¢\u0006\u0004\b\u001c\u0010FJ\u0017\u0010\u0012\u001a\u00020D2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010GJ\u000f\u0010H\u001a\u00020DH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010\f\u001a\u00020D2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010GJ\u0017\u0010&\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010JJ\u0017\u00104\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010KJ\u0017\u0010\u0007\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020LH\u0016¢\u0006\u0004\b\u0007\u0010MJ\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010KJ\r\u0010N\u001a\u00020\"¢\u0006\u0004\bN\u0010OJ\u0015\u0010\u0007\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u001e¢\u0006\u0004\b\u0007\u0010PJ\u000f\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020DH\u0016¢\u0006\u0004\bT\u0010IJ\u0017\u0010\u0012\u001a\u00020U2\u0006\u0010\u000f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\u0012\u0010VJ\u0017\u0010W\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020,H\u0016¢\u0006\u0004\bW\u0010.J'\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020/2\u0006\u0010\u0010\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001c\u0010XJ\u001f\u0010W\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\bW\u0010<J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020YH\u0016¢\u0006\u0004\b\u001c\u0010ZJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u000e\u0010[J\u0017\u0010\\\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010:\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010]J\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001c\u0010[J\u0017\u0010=\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010]J\u0017\u00104\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b4\u0010[J/\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020D2\u0006\u0010\u0010\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u001e2\u0006\u0010^\u001a\u00020CH\u0016¢\u0006\u0004\b\u001c\u0010_J'\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020D2\u0006\u0010\u0010\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u0012\u0010`J\u0017\u0010&\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b&\u0010[R\u0014\u0010\u0012\u001a\u00020\u00008WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010\bR\u0018\u0010a\u001a\u0004\u0018\u00010U8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u000b8G@AX\u0087\f¢\u0006\u0006\n\u0004\bc\u0010d"}, d2 = {"Lokio/Buffer;", "Lokio/BufferedSource;", "Lokio/BufferedSink;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "IsEnabledMessage", "()Lokio/Buffer;", "", "close", "", "FlutterError", "()J", "ColorUtils", "p0", "p1", "p2", "ColorUtilsCompanion", "(Lokio/Buffer;JJ)Lokio/Buffer;", "", "", "equals", "(Ljava/lang/Object;)Z", "WakelockPlusApiCompanion", "()Z", "flush", "", "IsEnabledMessageCompanion", "(J)B", "", "hashCode", "()I", "(BJJ)J", "Lokio/ByteString;", "(Lokio/ByteString;)J", "(Lokio/ByteString;J)J", "Ljava/io/InputStream;", "ToggleMessage", "()Ljava/io/InputStream;", "isOpen", "ToggleMessageCompanion", "()Lokio/BufferedSource;", "(JLokio/ByteString;)Z", "Ljava/nio/ByteBuffer;", "read", "(Ljava/nio/ByteBuffer;)I", "", "([BII)I", "(Lokio/Buffer;J)J", "Lokio/Sink;", "(Lokio/Sink;)J", "Messages_gKt", "()B", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()[B", "(J)[B", "(J)Lokio/ByteString;", "WakelockPlusApiCompanioncodec2", "([B)V", "(Lokio/Buffer;J)V", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "", "CoroutineDebuggingKt", "()S", "Ljava/nio/charset/Charset;", "", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "(J)Ljava/lang/String;", "ICustomTabsCallbackDefault", "()Ljava/lang/String;", "(J)Z", "(J)V", "Lokio/Options;", "(Lokio/Options;)I", "ICustomTabsCallback", "()Lokio/ByteString;", "(I)Lokio/ByteString;", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "toString", "Lokio/Segment;", "(I)Lokio/Segment;", "write", "([BII)Lokio/Buffer;", "Lokio/Source;", "(Lokio/Source;)J", "(I)Lokio/Buffer;", "WakelockPlusApi", "(J)Lokio/Buffer;", "p3", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/Buffer;", "(Ljava/lang/String;II)Lokio/Buffer;", TtmlNode.TAG_HEAD, "Lokio/Segment;", ContentDisposition.Parameters.Size, "J", "UnsafeCursor"}, k = 1, mv = {1, 4, 1})
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    public Segment head;
    public long size;

    @Override // okio.BufferedSink
    public final Buffer IsEnabledMessage() {
        return this;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public final Buffer WakelockPlusApi() {
        return this;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // okio.BufferedSink
    public final /* synthetic */ BufferedSink ColorUtils(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        return ColorUtils(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink ColorUtilsCompanion() {
        return this;
    }

    @Override // okio.BufferedSink
    public final /* synthetic */ BufferedSink ColorUtilsCompanion(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return FlutterError(str, 0, str.length());
    }

    @Override // okio.BufferedSink
    public final /* synthetic */ BufferedSink ColorUtilsCompanion(ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "");
        byteString.ColorUtils(this, 0, byteString.ColorUtilsCompanion());
        return this;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink IsEnabledMessageCompanion() {
        return this;
    }

    @Override // okio.BufferedSource
    public final void Messages_gKt(long p0) throws EOFException {
        if (this.size < p0) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public final BufferedSource ToggleMessageCompanion() {
        return Okio.IsEnabledMessage(new PeekSource(this));
    }

    @Override // okio.BufferedSource
    public final InputStream ToggleMessage() {
        return new Buffer$inputStream$1(this);
    }

    @Override // okio.BufferedSource
    public final String ColorUtilsCompanion(long p0) throws EOFException {
        return IsEnabledMessageCompanion(p0, Charsets.UTF_8);
    }

    @Override // okio.BufferedSource
    public final String IsEnabledMessage(Charset p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessageCompanion(this.size, p0);
    }

    public final String IsEnabledMessageCompanion(long p0, Charset p1) throws EOFException {
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 < 0 || p0 > 2147483647L) {
            StringBuilder sb = new StringBuilder("byteCount: ");
            sb.append(p0);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (this.size < p0) {
            throw new EOFException();
        }
        if (p0 == 0) {
            return "";
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        if (((long) segment.pos) + p0 > segment.limit) {
            return new String(IsEnabledMessage(p0), p1);
        }
        int i = (int) p0;
        String str = new String(segment.data, segment.pos, i, p1);
        segment.pos += i;
        this.size -= p0;
        if (segment.pos == segment.limit) {
            this.head = segment.IsEnabledMessage();
            SegmentPool.ColorUtilsCompanion(segment);
        }
        return str;
    }

    @Override // okio.BufferedSource
    public final String ICustomTabsCallbackDefault() throws EOFException {
        return FlutterError(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(p0.remaining(), segment.limit - segment.pos);
        p0.put(segment.data, segment.pos, iMin);
        segment.pos += iMin;
        this.size -= (long) iMin;
        if (segment.pos == segment.limit) {
            this.head = segment.IsEnabledMessage();
            SegmentPool.ColorUtilsCompanion(segment);
        }
        return iMin;
    }

    public final Buffer IsEnabledMessageCompanion(String p0, int p1, int p2, Charset p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p3, "");
        if (p1 < 0) {
            StringBuilder sb = new StringBuilder("beginIndex < 0: ");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (p2 < p1) {
            StringBuilder sb2 = new StringBuilder("endIndex < beginIndex: ");
            sb2.append(p2);
            sb2.append(" < ");
            sb2.append(p1);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        if (p2 > p0.length()) {
            StringBuilder sb3 = new StringBuilder("endIndex > string.length: ");
            sb3.append(p2);
            sb3.append(" > ");
            sb3.append(p0.length());
            throw new IllegalArgumentException(sb3.toString().toString());
        }
        if (Intrinsics.areEqual(p3, Charsets.UTF_8)) {
            return FlutterError(p0, p1, p2);
        }
        String strSubstring = p0.substring(p1, p2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        if (strSubstring == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strSubstring.getBytes(p3);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        return ColorUtils(bytes, 0, bytes.length);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        int iRemaining = p0.remaining();
        int i = iRemaining;
        while (i > 0) {
            Segment segmentColorUtilsCompanion = ColorUtilsCompanion(1);
            int iMin = Math.min(i, 8192 - segmentColorUtilsCompanion.limit);
            p0.get(segmentColorUtilsCompanion.data, segmentColorUtilsCompanion.limit, iMin);
            i -= iMin;
            segmentColorUtilsCompanion.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.BufferedSource
    public final long FlutterError(ByteString p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        return FlutterError(p0, 0L);
    }

    @Override // okio.BufferedSource
    public final long IsEnabledMessage(ByteString p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessage(p0, 0L);
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return Timeout.NONE;
    }

    public final String toString() {
        return ICustomTabsCallback().toString();
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0016\u0010\f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012"}, d2 = {"Lokio/Buffer$UnsafeCursor;", "Ljava/io/Closeable;", "<init>", "()V", "", "close", "", "p0", "", "ColorUtils", "(J)I", "Lokio/Buffer;", "IsEnabledMessage", "Lokio/Buffer;", "FlutterError", "", "[B", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "J", "", "Z", "Lokio/Segment;", "ToggleMessageCompanion", "Lokio/Segment;", "Messages_gKt", "WakelockPlusApiCompanion", "ToggleMessage"}, k = 1, mv = {1, 4, 1})
    public static final class UnsafeCursor implements Closeable {
        public byte[] ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public Buffer FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public boolean IsEnabledMessage;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        public Segment Messages_gKt;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public long ColorUtilsCompanion = -1;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        public int ToggleMessage = -1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public int IsEnabledMessageCompanion = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.FlutterError == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            this.FlutterError = null;
            this.Messages_gKt = null;
            this.ColorUtilsCompanion = -1L;
            this.ColorUtils = null;
            this.ToggleMessage = -1;
            this.IsEnabledMessageCompanion = -1;
        }

        public final int ColorUtils(long p0) {
            Buffer buffer = this.FlutterError;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (p0 < -1 || p0 > buffer.size) {
                StringBuilder sb = new StringBuilder("offset=");
                sb.append(p0);
                sb.append(" > size=");
                sb.append(buffer.size);
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            }
            if (p0 != -1 && p0 != buffer.size) {
                long j = buffer.size;
                Segment segmentColorUtils = buffer.head;
                Segment segment = buffer.head;
                Segment segment2 = this.Messages_gKt;
                long j2 = 0;
                if (segment2 != null) {
                    long j3 = this.ColorUtilsCompanion;
                    int i = this.ToggleMessage;
                    Intrinsics.checkNotNull(segment2);
                    long j4 = j3 - ((long) (i - segment2.pos));
                    if (j4 > p0) {
                        segment = this.Messages_gKt;
                        j = j4;
                    } else {
                        segmentColorUtils = this.Messages_gKt;
                        j2 = j4;
                    }
                }
                if (j - p0 > p0 - j2) {
                    while (true) {
                        Intrinsics.checkNotNull(segmentColorUtils);
                        if (p0 < ((long) (segmentColorUtils.limit - segmentColorUtils.pos)) + j2) {
                            break;
                        }
                        j2 += (long) (segmentColorUtils.limit - segmentColorUtils.pos);
                        segmentColorUtils = segmentColorUtils.next;
                    }
                } else {
                    while (j > p0) {
                        Intrinsics.checkNotNull(segment);
                        segment = segment.prev;
                        Intrinsics.checkNotNull(segment);
                        j -= (long) (segment.limit - segment.pos);
                    }
                    j2 = j;
                    segmentColorUtils = segment;
                }
                if (this.IsEnabledMessage) {
                    Intrinsics.checkNotNull(segmentColorUtils);
                    if (segmentColorUtils.shared) {
                        Segment segmentFlutterError = segmentColorUtils.FlutterError();
                        if (buffer.head == segmentColorUtils) {
                            buffer.head = segmentFlutterError;
                        }
                        segmentColorUtils = segmentColorUtils.ColorUtils(segmentFlutterError);
                        Segment segment3 = segmentColorUtils.prev;
                        Intrinsics.checkNotNull(segment3);
                        segment3.IsEnabledMessage();
                    }
                }
                this.Messages_gKt = segmentColorUtils;
                this.ColorUtilsCompanion = p0;
                Intrinsics.checkNotNull(segmentColorUtils);
                this.ColorUtils = segmentColorUtils.data;
                this.ToggleMessage = segmentColorUtils.pos + ((int) (p0 - j2));
                int i2 = segmentColorUtils.limit;
                this.IsEnabledMessageCompanion = i2;
                return i2 - this.ToggleMessage;
            }
            this.Messages_gKt = null;
            this.ColorUtilsCompanion = p0;
            this.ColorUtils = null;
            this.ToggleMessage = -1;
            this.IsEnabledMessageCompanion = -1;
            return -1;
        }
    }

    @Override // okio.BufferedSource
    public final int IsEnabledMessage(Options p0) throws EOFException {
        Intrinsics.checkNotNullParameter(p0, "");
        int iIsEnabledMessageCompanion = BufferKt.IsEnabledMessageCompanion(this, p0, false);
        if (iIsEnabledMessageCompanion == -1) {
            return -1;
        }
        WakelockPlusApiCompanion(p0.IsEnabledMessage[iIsEnabledMessageCompanion].ColorUtilsCompanion());
        return iIsEnabledMessageCompanion;
    }

    @Override // okio.BufferedSource
    public final String FlutterError(long p0) throws EOFException {
        if (p0 < 0) {
            StringBuilder sb = new StringBuilder("limit < 0: ");
            sb.append(p0);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j = p0 != Long.MAX_VALUE ? p0 + 1 : Long.MAX_VALUE;
        long jFlutterError = FlutterError((byte) 10, 0L, j);
        if (jFlutterError != -1) {
            return BufferKt.IsEnabledMessageCompanion(this, jFlutterError);
        }
        if (j < this.size && IsEnabledMessageCompanion(j - 1) == 13 && IsEnabledMessageCompanion(j) == 10) {
            return BufferKt.IsEnabledMessageCompanion(this, j);
        }
        Buffer buffer = new Buffer();
        ColorUtilsCompanion(buffer, 0L, Math.min(32L, this.size));
        StringBuilder sb2 = new StringBuilder("\\n not found: limit=");
        sb2.append(Math.min(this.size, p0));
        sb2.append(" content=");
        sb2.append(buffer.ColorUtils(buffer.size).FlutterError());
        sb2.append(Typography.ellipsis);
        throw new EOFException(sb2.toString());
    }

    @Override // okio.BufferedSource
    public final void IsEnabledMessage(byte[] p0) throws EOFException {
        Intrinsics.checkNotNullParameter(p0, "");
        int i = 0;
        while (i < p0.length) {
            int iFlutterError = FlutterError(p0, i, p0.length - i);
            if (iFlutterError == -1) {
                throw new EOFException();
            }
            i += iFlutterError;
        }
    }

    public final int FlutterError(byte[] p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Util.IsEnabledMessageCompanion(p0.length, p1, p2);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(p2, segment.limit - segment.pos);
        ArraysKt.copyInto(segment.data, p0, p1, segment.pos, segment.pos + iMin);
        segment.pos += iMin;
        this.size -= (long) iMin;
        if (segment.pos != segment.limit) {
            return iMin;
        }
        this.head = segment.IsEnabledMessage();
        SegmentPool.ColorUtilsCompanion(segment);
        return iMin;
    }

    @Override // okio.BufferedSource
    public final void WakelockPlusApiCompanion(long p0) throws EOFException {
        while (p0 > 0) {
            Segment segment = this.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(p0, segment.limit - segment.pos);
            long j = iMin;
            this.size -= j;
            p0 -= j;
            segment.pos += iMin;
            if (segment.pos == segment.limit) {
                this.head = segment.IsEnabledMessage();
                SegmentPool.ColorUtilsCompanion(segment);
            }
        }
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final Buffer FlutterError(String p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 < 0) {
            StringBuilder sb = new StringBuilder("beginIndex < 0: ");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (p2 < p1) {
            StringBuilder sb2 = new StringBuilder("endIndex < beginIndex: ");
            sb2.append(p2);
            sb2.append(" < ");
            sb2.append(p1);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        if (p2 > p0.length()) {
            StringBuilder sb3 = new StringBuilder("endIndex > string.length: ");
            sb3.append(p2);
            sb3.append(" > ");
            sb3.append(p0.length());
            throw new IllegalArgumentException(sb3.toString().toString());
        }
        while (p1 < p2) {
            char cCharAt = p0.charAt(p1);
            if (cCharAt < 128) {
                Segment segmentColorUtilsCompanion = ColorUtilsCompanion(1);
                byte[] bArr = segmentColorUtilsCompanion.data;
                int i = segmentColorUtilsCompanion.limit - p1;
                int iMin = Math.min(p2, 8192 - i);
                bArr[p1 + i] = (byte) cCharAt;
                p1++;
                while (p1 < iMin) {
                    char cCharAt2 = p0.charAt(p1);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[p1 + i] = (byte) cCharAt2;
                    p1++;
                }
                int i2 = (i + p1) - segmentColorUtilsCompanion.limit;
                segmentColorUtilsCompanion.limit += i2;
                this.size += (long) i2;
            } else {
                if (cCharAt < 2048) {
                    Segment segmentColorUtilsCompanion2 = ColorUtilsCompanion(2);
                    segmentColorUtilsCompanion2.data[segmentColorUtilsCompanion2.limit] = (byte) ((cCharAt >> 6) | 192);
                    segmentColorUtilsCompanion2.data[segmentColorUtilsCompanion2.limit + 1] = (byte) ((cCharAt & '?') | 128);
                    segmentColorUtilsCompanion2.limit += 2;
                    this.size += 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    Segment segmentColorUtilsCompanion3 = ColorUtilsCompanion(3);
                    segmentColorUtilsCompanion3.data[segmentColorUtilsCompanion3.limit] = (byte) ((cCharAt >> '\f') | 224);
                    segmentColorUtilsCompanion3.data[segmentColorUtilsCompanion3.limit + 1] = (byte) (((cCharAt >> 6) & 63) | 128);
                    segmentColorUtilsCompanion3.data[segmentColorUtilsCompanion3.limit + 2] = (byte) ((cCharAt & '?') | 128);
                    segmentColorUtilsCompanion3.limit += 3;
                    this.size += 3;
                } else {
                    int i3 = p1 + 1;
                    char cCharAt3 = i3 < p2 ? p0.charAt(i3) : (char) 0;
                    if (cCharAt > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        FlutterError(63);
                        p1 = i3;
                    } else {
                        int i4 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        Segment segmentColorUtilsCompanion4 = ColorUtilsCompanion(4);
                        segmentColorUtilsCompanion4.data[segmentColorUtilsCompanion4.limit] = (byte) ((i4 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        segmentColorUtilsCompanion4.data[segmentColorUtilsCompanion4.limit + 1] = (byte) (((i4 >> 12) & 63) | 128);
                        segmentColorUtilsCompanion4.data[segmentColorUtilsCompanion4.limit + 2] = (byte) (((i4 >> 6) & 63) | 128);
                        segmentColorUtilsCompanion4.data[segmentColorUtilsCompanion4.limit + 3] = (byte) ((i4 & 63) | 128);
                        segmentColorUtilsCompanion4.limit += 4;
                        this.size += 4;
                        p1 += 2;
                    }
                }
                p1++;
            }
        }
        return this;
    }

    public final Buffer ToggleMessage(int p0) {
        if (p0 < 128) {
            FlutterError(p0);
        } else if (p0 < 2048) {
            Segment segmentColorUtilsCompanion = ColorUtilsCompanion(2);
            segmentColorUtilsCompanion.data[segmentColorUtilsCompanion.limit] = (byte) ((p0 >> 6) | 192);
            segmentColorUtilsCompanion.data[segmentColorUtilsCompanion.limit + 1] = (byte) ((p0 & 63) | 128);
            segmentColorUtilsCompanion.limit += 2;
            this.size += 2;
        } else if (55296 <= p0 && 57343 >= p0) {
            FlutterError(63);
        } else if (p0 < 65536) {
            Segment segmentColorUtilsCompanion2 = ColorUtilsCompanion(3);
            segmentColorUtilsCompanion2.data[segmentColorUtilsCompanion2.limit] = (byte) ((p0 >> 12) | 224);
            segmentColorUtilsCompanion2.data[segmentColorUtilsCompanion2.limit + 1] = (byte) (((p0 >> 6) & 63) | 128);
            segmentColorUtilsCompanion2.data[segmentColorUtilsCompanion2.limit + 2] = (byte) ((p0 & 63) | 128);
            segmentColorUtilsCompanion2.limit += 3;
            this.size += 3;
        } else if (p0 <= 1114111) {
            Segment segmentColorUtilsCompanion3 = ColorUtilsCompanion(4);
            segmentColorUtilsCompanion3.data[segmentColorUtilsCompanion3.limit] = (byte) ((p0 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            segmentColorUtilsCompanion3.data[segmentColorUtilsCompanion3.limit + 1] = (byte) (((p0 >> 12) & 63) | 128);
            segmentColorUtilsCompanion3.data[segmentColorUtilsCompanion3.limit + 2] = (byte) (((p0 >> 6) & 63) | 128);
            segmentColorUtilsCompanion3.data[segmentColorUtilsCompanion3.limit + 3] = (byte) ((p0 & 63) | 128);
            segmentColorUtilsCompanion3.limit += 4;
            this.size += 4;
        } else {
            StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
            sb.append(Util.FlutterError(p0));
            throw new IllegalArgumentException(sb.toString());
        }
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final Buffer ColorUtils(byte[] p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        long j = p2;
        Util.IsEnabledMessageCompanion(p0.length, p1, j);
        int i = p2 + p1;
        while (p1 < i) {
            Segment segmentColorUtilsCompanion = ColorUtilsCompanion(1);
            int iMin = Math.min(i - p1, 8192 - segmentColorUtilsCompanion.limit);
            int i2 = p1 + iMin;
            ArraysKt.copyInto(p0, segmentColorUtilsCompanion.data, segmentColorUtilsCompanion.limit, p1, i2);
            segmentColorUtilsCompanion.limit += iMin;
            p1 = i2;
        }
        this.size += j;
        return this;
    }

    @Override // okio.BufferedSink
    public final long IsEnabledMessageCompanion(Source p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        long j = 0;
        while (true) {
            long j2 = p0.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final Buffer FlutterError(int p0) {
        Segment segmentColorUtilsCompanion = ColorUtilsCompanion(1);
        byte[] bArr = segmentColorUtilsCompanion.data;
        int i = segmentColorUtilsCompanion.limit;
        segmentColorUtilsCompanion.limit = i + 1;
        bArr[i] = (byte) p0;
        this.size++;
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: Messages_gKt, reason: merged with bridge method [inline-methods] */
    public final Buffer WakelockPlusApiCompanion(int p0) {
        Segment segmentColorUtilsCompanion = ColorUtilsCompanion(2);
        byte[] bArr = segmentColorUtilsCompanion.data;
        int i = segmentColorUtilsCompanion.limit;
        bArr[i] = (byte) ((p0 >>> 8) & 255);
        bArr[i + 1] = (byte) (p0 & 255);
        segmentColorUtilsCompanion.limit = i + 2;
        this.size += 2;
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final Buffer ToggleMessageCompanion(int p0) {
        Segment segmentColorUtilsCompanion = ColorUtilsCompanion(4);
        byte[] bArr = segmentColorUtilsCompanion.data;
        int i = segmentColorUtilsCompanion.limit;
        bArr[i] = (byte) ((p0 >>> 24) & 255);
        bArr[i + 1] = (byte) ((p0 >>> 16) & 255);
        bArr[i + 2] = (byte) ((p0 >>> 8) & 255);
        bArr[i + 3] = (byte) (p0 & 255);
        segmentColorUtilsCompanion.limit = i + 4;
        this.size += 4;
        return this;
    }

    public final Buffer WakelockPlusApiCodec(long p0) {
        Segment segmentColorUtilsCompanion = ColorUtilsCompanion(8);
        byte[] bArr = segmentColorUtilsCompanion.data;
        int i = segmentColorUtilsCompanion.limit;
        bArr[i] = (byte) ((p0 >>> 56) & 255);
        bArr[i + 1] = (byte) ((p0 >>> 48) & 255);
        bArr[i + 2] = (byte) ((p0 >>> 40) & 255);
        bArr[i + 3] = (byte) ((p0 >>> 32) & 255);
        bArr[i + 4] = (byte) ((p0 >>> 24) & 255);
        bArr[i + 5] = (byte) ((p0 >>> 16) & 255);
        bArr[i + 6] = (byte) ((p0 >>> 8) & 255);
        bArr[i + 7] = (byte) (p0 & 255);
        segmentColorUtilsCompanion.limit = i + 8;
        this.size += 8;
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: WakelockPlusApi, reason: merged with bridge method [inline-methods] */
    public final Buffer ToggleMessageCompanion(long p0) {
        if (p0 == 0) {
            return FlutterError(48);
        }
        boolean z = false;
        if (p0 < 0) {
            p0 = -p0;
            if (p0 < 0) {
                Intrinsics.checkNotNullParameter("-9223372036854775808", "");
                return FlutterError("-9223372036854775808", 0, 20);
            }
            z = true;
        }
        int i = p0 < 100000000 ? p0 < RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT ? p0 < 100 ? p0 >= 10 ? 2 : 1 : p0 < 1000 ? 3 : 4 : p0 < 1000000 ? p0 < 100000 ? 5 : 6 : p0 < 10000000 ? 7 : 8 : p0 < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? p0 < 10000000000L ? p0 < C.NANOS_PER_SECOND ? 9 : 10 : p0 < 100000000000L ? 11 : 12 : p0 < 1000000000000000L ? p0 < 10000000000000L ? 13 : p0 < 100000000000000L ? 14 : 15 : p0 < 100000000000000000L ? p0 < 10000000000000000L ? 16 : 17 : p0 < EnrichmentAttributesGenerator.SEND_NOW_PLACEHOLDER ? 18 : 19;
        if (z) {
            i++;
        }
        Segment segmentColorUtilsCompanion = ColorUtilsCompanion(i);
        byte[] bArr = segmentColorUtilsCompanion.data;
        int i2 = segmentColorUtilsCompanion.limit + i;
        while (p0 != 0) {
            i2--;
            bArr[i2] = BufferKt.FlutterError()[(int) (p0 % 10)];
            p0 /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        segmentColorUtilsCompanion.limit += i;
        this.size += (long) i;
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: merged with bridge method [inline-methods] */
    public final Buffer ArtificialStackFrames(long p0) {
        if (p0 == 0) {
            return FlutterError(48);
        }
        long j = (p0 >>> 1) | p0;
        long j2 = j | (j >>> 2);
        long j3 = j2 | (j2 >>> 4);
        long j4 = j3 | (j3 >>> 8);
        long j5 = j4 | (j4 >>> 16);
        long j6 = j5 | (j5 >>> 32);
        long j7 = j6 - ((j6 >>> 1) & 6148914691236517205L);
        long j8 = ((j7 >>> 2) & 3689348814741910323L) + (j7 & 3689348814741910323L);
        long j9 = ((j8 >>> 4) + j8) & 1085102592571150095L;
        long j10 = j9 + (j9 >>> 8);
        long j11 = j10 + (j10 >>> 16);
        int i = (int) ((((j11 & 63) + ((j11 >>> 32) & 63)) + 3) / 4);
        Segment segmentColorUtilsCompanion = ColorUtilsCompanion(i);
        byte[] bArr = segmentColorUtilsCompanion.data;
        int i2 = segmentColorUtilsCompanion.limit;
        for (int i3 = (segmentColorUtilsCompanion.limit + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = BufferKt.FlutterError()[(int) (15 & p0)];
            p0 >>>= 4;
        }
        segmentColorUtilsCompanion.limit += i;
        this.size += (long) i;
        return this;
    }

    public final Segment ColorUtilsCompanion(int p0) {
        if (p0 <= 0 || p0 > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        Segment segment = this.head;
        if (segment == null) {
            Segment segmentColorUtils = SegmentPool.ColorUtils();
            this.head = segmentColorUtils;
            segmentColorUtils.prev = segmentColorUtils;
            segmentColorUtils.next = segmentColorUtils;
            return segmentColorUtils;
        }
        Intrinsics.checkNotNull(segment);
        Segment segment2 = segment.prev;
        Intrinsics.checkNotNull(segment2);
        return (segment2.limit + p0 > 8192 || !segment2.owner) ? segment2.ColorUtils(SegmentPool.ColorUtils()) : segment2;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 instanceof Buffer) {
            long j = this.size;
            Buffer buffer = (Buffer) p0;
            if (j == buffer.size) {
                if (j == 0) {
                    return true;
                }
                Segment segment = this.head;
                Intrinsics.checkNotNull(segment);
                Segment segment2 = buffer.head;
                Intrinsics.checkNotNull(segment2);
                int i = segment.pos;
                int i2 = segment2.pos;
                long j2 = 0;
                while (j2 < this.size) {
                    long jMin = Math.min(segment.limit - i, segment2.limit - i2);
                    long j3 = 0;
                    while (j3 < jMin) {
                        if (segment.data[i] == segment2.data[i2]) {
                            j3++;
                            i++;
                            i2++;
                        }
                    }
                    if (i == segment.limit) {
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        i = segment.pos;
                    }
                    if (i2 == segment2.limit) {
                        segment2 = segment2.next;
                        Intrinsics.checkNotNull(segment2);
                        i2 = segment2.pos;
                    }
                    j2 += jMin;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Segment segment = this.head;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.limit;
            for (int i3 = segment.pos; i3 < i2; i3++) {
                i = (i * 31) + segment.data[i3];
            }
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
        } while (segment != this.head);
        return i;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final Buffer clone() {
        Buffer buffer = new Buffer();
        if (this.size != 0) {
            Segment segment = this.head;
            Intrinsics.checkNotNull(segment);
            segment.shared = true;
            Segment segment2 = new Segment(segment.data, segment.pos, segment.limit, true, false);
            buffer.head = segment2;
            segment2.prev = segment2;
            segment2.next = segment2.prev;
            for (Segment segment3 = segment.next; segment3 != segment; segment3 = segment3.next) {
                Segment segment4 = segment2.prev;
                Intrinsics.checkNotNull(segment4);
                Intrinsics.checkNotNull(segment3);
                segment3.shared = true;
                segment4.ColorUtils(new Segment(segment3.data, segment3.pos, segment3.limit, true, false));
            }
            buffer.size = this.size;
        }
        return buffer;
    }

    public final ByteString IsEnabledMessage(int p0) {
        if (p0 == 0) {
            return ByteString.EMPTY;
        }
        Util.IsEnabledMessageCompanion(this.size, 0L, p0);
        Segment segment = this.head;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < p0) {
            Intrinsics.checkNotNull(segment);
            if (segment.limit == segment.pos) {
                throw new AssertionError("s.limit == s.pos");
            }
            i2 += segment.limit - segment.pos;
            i3++;
            segment = segment.next;
        }
        byte[][] bArr = new byte[i3][];
        int[] iArr = new int[i3 * 2];
        Segment segment2 = this.head;
        int i4 = 0;
        while (i < p0) {
            Intrinsics.checkNotNull(segment2);
            bArr[i4] = segment2.data;
            i += segment2.limit - segment2.pos;
            iArr[i4] = Math.min(i, p0);
            iArr[bArr.length + i4] = segment2.pos;
            segment2.shared = true;
            i4++;
            segment2 = segment2.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    public final long FlutterError() {
        long j = this.size;
        if (j == 0) {
            return 0L;
        }
        Segment segment = this.head;
        Intrinsics.checkNotNull(segment);
        Segment segment2 = segment.prev;
        Intrinsics.checkNotNull(segment2);
        return (segment2.limit >= 8192 || !segment2.owner) ? j : j - ((long) (segment2.limit - segment2.pos));
    }

    public final Buffer ColorUtilsCompanion(Buffer p0, long p1, long p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Util.IsEnabledMessageCompanion(this.size, p1, p2);
        if (p2 != 0) {
            p0.size += p2;
            Segment segment = this.head;
            while (true) {
                Intrinsics.checkNotNull(segment);
                if (p1 < segment.limit - segment.pos) {
                    break;
                }
                p1 -= (long) (segment.limit - segment.pos);
                segment = segment.next;
            }
            while (p2 > 0) {
                Intrinsics.checkNotNull(segment);
                segment.shared = true;
                Segment segment2 = new Segment(segment.data, segment.pos, segment.limit, true, false);
                segment2.pos += (int) p1;
                segment2.limit = Math.min(segment2.pos + ((int) p2), segment2.limit);
                Segment segment3 = p0.head;
                if (segment3 == null) {
                    segment2.prev = segment2;
                    segment2.next = segment2.prev;
                    p0.head = segment2.next;
                } else {
                    Intrinsics.checkNotNull(segment3);
                    Segment segment4 = segment3.prev;
                    Intrinsics.checkNotNull(segment4);
                    segment4.ColorUtils(segment2);
                }
                p2 -= (long) (segment2.limit - segment2.pos);
                segment = segment.next;
                p1 = 0;
            }
        }
        return this;
    }

    public final byte IsEnabledMessageCompanion(long p0) {
        Util.IsEnabledMessageCompanion(this.size, p0, 1L);
        Segment segment = this.head;
        if (segment == null) {
            Segment segment2 = null;
            Intrinsics.checkNotNull(null);
            byte[] bArr = segment2.data;
            throw null;
        }
        long j = this.size;
        if (j - p0 < p0) {
            while (j > p0) {
                segment = segment.prev;
                Intrinsics.checkNotNull(segment);
                j -= (long) (segment.limit - segment.pos);
            }
            Intrinsics.checkNotNull(segment);
            return segment.data[(int) ((((long) segment.pos) + p0) - j)];
        }
        long j2 = 0;
        while (true) {
            long j3 = ((long) (segment.limit - segment.pos)) + j2;
            if (j3 > p0) {
                Intrinsics.checkNotNull(segment);
                return segment.data[(int) ((((long) segment.pos) + p0) - j2)];
            }
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            j2 = j3;
        }
    }

    public final long FlutterError(byte p0, long p1, long p2) {
        Segment segment;
        int i;
        long j = p1;
        long j2 = p2;
        long j3 = 0;
        if (0 > j || j2 < j) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.size);
            sb.append(" fromIndex=");
            sb.append(j);
            sb.append(" toIndex=");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.size;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j != j2 && (segment = this.head) != null) {
            if (j4 - j < j) {
                while (j4 > j) {
                    segment = segment.prev;
                    Intrinsics.checkNotNull(segment);
                    j4 -= (long) (segment.limit - segment.pos);
                }
                if (segment != null) {
                    while (j4 < j2) {
                        byte[] bArr = segment.data;
                        int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j2) - j4);
                        i = (int) ((((long) segment.pos) + j) - j4);
                        while (i < iMin) {
                            if (bArr[i] == p0) {
                                return ((long) (i - segment.pos)) + j4;
                            }
                            i++;
                        }
                        j4 += (long) (segment.limit - segment.pos);
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        j = j4;
                    }
                }
            } else {
                while (true) {
                    long j5 = ((long) (segment.limit - segment.pos)) + j3;
                    if (j5 > j) {
                        break;
                    }
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    j3 = j5;
                }
                if (segment != null) {
                    j4 = j3;
                    while (j4 < j2) {
                        byte[] bArr2 = segment.data;
                        int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j2) - j4);
                        i = (int) ((((long) segment.pos) + j) - j4);
                        while (i < iMin2) {
                            if (bArr2[i] == p0) {
                                return ((long) (i - segment.pos)) + j4;
                            }
                            i++;
                        }
                        j4 += (long) (segment.limit - segment.pos);
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        j = j4;
                    }
                }
            }
        }
        return -1L;
    }

    public final long FlutterError(ByteString p0, long p1) throws IOException {
        byte[] bArr;
        int i;
        byte[] bArr2;
        long j = p1;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.ColorUtilsCompanion() <= 0) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        long j2 = 0;
        if (j >= 0) {
            Segment segment = this.head;
            if (segment != null) {
                long j3 = this.size;
                if (j3 - j < j) {
                    while (j3 > j) {
                        segment = segment.prev;
                        Intrinsics.checkNotNull(segment);
                        j3 -= (long) (segment.limit - segment.pos);
                    }
                    if (segment != null) {
                        byte[] bArrWakelockPlusApi = p0.getData();
                        byte b = bArrWakelockPlusApi[0];
                        int iColorUtilsCompanion = p0.ColorUtilsCompanion();
                        long j4 = (this.size - ((long) iColorUtilsCompanion)) + 1;
                        long j5 = j3;
                        while (j5 < j4) {
                            byte[] bArr3 = segment.data;
                            int i2 = iColorUtilsCompanion;
                            byte[] bArr4 = bArrWakelockPlusApi;
                            int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j4) - j5);
                            int i3 = (int) ((((long) segment.pos) + j) - j5);
                            while (i3 < iMin) {
                                if (bArr3[i3] == b) {
                                    i = i2;
                                    bArr2 = bArr4;
                                    if (BufferKt.FlutterError(segment, i3 + 1, bArr2, 1, i)) {
                                        return ((long) (i3 - segment.pos)) + j5;
                                    }
                                } else {
                                    i = i2;
                                    bArr2 = bArr4;
                                }
                                i3++;
                                bArr4 = bArr2;
                                i2 = i;
                            }
                            bArrWakelockPlusApi = bArr4;
                            j5 += (long) (segment.limit - segment.pos);
                            segment = segment.next;
                            Intrinsics.checkNotNull(segment);
                            j = j5;
                            iColorUtilsCompanion = i2;
                        }
                    }
                } else {
                    while (true) {
                        long j6 = ((long) (segment.limit - segment.pos)) + j2;
                        if (j6 > j) {
                            break;
                        }
                        segment = segment.next;
                        Intrinsics.checkNotNull(segment);
                        j2 = j6;
                    }
                    if (segment != null) {
                        byte[] bArrWakelockPlusApi2 = p0.getData();
                        byte b2 = bArrWakelockPlusApi2[0];
                        int iColorUtilsCompanion2 = p0.ColorUtilsCompanion();
                        long j7 = (this.size - ((long) iColorUtilsCompanion2)) + 1;
                        long j8 = j2;
                        while (j8 < j7) {
                            byte[] bArr5 = segment.data;
                            byte[] bArr6 = bArrWakelockPlusApi2;
                            byte b3 = b2;
                            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j7) - j8);
                            int i4 = (int) ((((long) segment.pos) + j) - j8);
                            while (i4 < iMin2) {
                                byte b4 = b3;
                                if (bArr5[i4] == b4) {
                                    bArr = bArr6;
                                    if (BufferKt.FlutterError(segment, i4 + 1, bArr, 1, iColorUtilsCompanion2)) {
                                        return ((long) (i4 - segment.pos)) + j8;
                                    }
                                } else {
                                    bArr = bArr6;
                                }
                                i4++;
                                b3 = b4;
                                bArr6 = bArr;
                            }
                            b2 = b3;
                            j8 += (long) (segment.limit - segment.pos);
                            segment = segment.next;
                            Intrinsics.checkNotNull(segment);
                            j = j8;
                            bArrWakelockPlusApi2 = bArr6;
                        }
                    }
                }
            }
            return -1L;
        }
        StringBuilder sb = new StringBuilder("fromIndex < 0: ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final long IsEnabledMessage(ByteString p0, long p1) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(p0, "");
        long j = 0;
        if (p1 < 0) {
            StringBuilder sb = new StringBuilder("fromIndex < 0: ");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        Segment segment = this.head;
        if (segment == null) {
            return -1L;
        }
        long j2 = this.size;
        if (j2 - p1 < p1) {
            while (j2 > p1) {
                segment = segment.prev;
                Intrinsics.checkNotNull(segment);
                j2 -= (long) (segment.limit - segment.pos);
            }
            if (segment == null) {
                return -1L;
            }
            if (p0.ColorUtilsCompanion() != 2) {
                byte[] bArrWakelockPlusApi = p0.getData();
                while (j2 < this.size) {
                    byte[] bArr = segment.data;
                    i = (int) ((((long) segment.pos) + p1) - j2);
                    int i3 = segment.limit;
                    while (i < i3) {
                        byte b = bArr[i];
                        for (byte b2 : bArrWakelockPlusApi) {
                            if (b == b2) {
                                i2 = segment.pos;
                            }
                        }
                        i++;
                    }
                    j2 += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    Intrinsics.checkNotNull(segment);
                    p1 = j2;
                }
                return -1L;
            }
            byte bColorUtils = p0.ColorUtils(0);
            byte bColorUtils2 = p0.ColorUtils(1);
            while (j2 < this.size) {
                byte[] bArr2 = segment.data;
                i = (int) ((((long) segment.pos) + p1) - j2);
                int i4 = segment.limit;
                while (i < i4) {
                    byte b3 = bArr2[i];
                    if (b3 == bColorUtils || b3 == bColorUtils2) {
                        i2 = segment.pos;
                    } else {
                        i++;
                    }
                }
                j2 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                p1 = j2;
            }
            return -1L;
        }
        while (true) {
            long j3 = ((long) (segment.limit - segment.pos)) + j;
            if (j3 > p1) {
                break;
            }
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            j = j3;
        }
        if (segment == null) {
            return -1L;
        }
        if (p0.ColorUtilsCompanion() != 2) {
            byte[] bArrWakelockPlusApi2 = p0.getData();
            j2 = j;
            while (j2 < this.size) {
                byte[] bArr3 = segment.data;
                i = (int) ((((long) segment.pos) + p1) - j2);
                int i5 = segment.limit;
                while (i < i5) {
                    byte b4 = bArr3[i];
                    for (byte b5 : bArrWakelockPlusApi2) {
                        if (b4 == b5) {
                            i2 = segment.pos;
                        }
                    }
                    i++;
                }
                j2 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                p1 = j2;
            }
            return -1L;
        }
        byte bColorUtils3 = p0.ColorUtils(0);
        byte bColorUtils4 = p0.ColorUtils(1);
        while (j < this.size) {
            byte[] bArr4 = segment.data;
            i = (int) ((((long) segment.pos) + p1) - j);
            int i6 = segment.limit;
            while (i < i6) {
                byte b6 = bArr4[i];
                if (b6 == bColorUtils3 || b6 == bColorUtils4) {
                    j2 = j;
                    i2 = segment.pos;
                } else {
                    i++;
                }
            }
            j += (long) (segment.limit - segment.pos);
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            p1 = j;
        }
        return -1L;
        return ((long) (i - i2)) + j2;
    }

    @Override // okio.BufferedSource
    public final boolean IsEnabledMessageCompanion(long p0, ByteString p1) {
        Intrinsics.checkNotNullParameter(p1, "");
        int iColorUtilsCompanion = p1.ColorUtilsCompanion();
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 < 0 || iColorUtilsCompanion < 0 || this.size - p0 < iColorUtilsCompanion || p1.ColorUtilsCompanion() < iColorUtilsCompanion) {
            return false;
        }
        for (int i = 0; i < iColorUtilsCompanion; i++) {
            if (IsEnabledMessageCompanion(((long) i) + p0) != p1.ColorUtils(i)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.Source
    public final long read(Buffer p0, long p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j = this.size;
        if (j == 0) {
            return -1L;
        }
        if (p1 > j) {
            p1 = j;
        }
        p0.write(this, p1);
        return p1;
    }

    @Override // okio.BufferedSource
    public final long FlutterError(Sink p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        long j = this.size;
        if (j > 0) {
            p0.write(this, j);
        }
        return j;
    }

    @Override // okio.BufferedSource
    public final byte Messages_gKt() throws EOFException {
        if (this.size != 0) {
            Segment segment = this.head;
            Intrinsics.checkNotNull(segment);
            int i = segment.pos;
            int i2 = segment.limit;
            int i3 = i + 1;
            byte b = segment.data[i];
            this.size--;
            if (i3 == i2) {
                this.head = segment.IsEnabledMessage();
                SegmentPool.ColorUtilsCompanion(segment);
            } else {
                segment.pos = i3;
            }
            return b;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final byte[] WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return IsEnabledMessage(this.size);
    }

    @Override // okio.BufferedSource
    public final byte[] IsEnabledMessage(long p0) throws EOFException {
        if (p0 < 0 || p0 > 2147483647L) {
            StringBuilder sb = new StringBuilder("byteCount: ");
            sb.append(p0);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (this.size < p0) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) p0];
        IsEnabledMessage(bArr);
        return bArr;
    }

    @Override // okio.BufferedSource
    public final ByteString ColorUtils(long p0) throws EOFException {
        if (p0 < 0 || p0 > 2147483647L) {
            StringBuilder sb = new StringBuilder("byteCount: ");
            sb.append(p0);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (this.size < p0) {
            throw new EOFException();
        }
        if (p0 >= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            ByteString byteStringIsEnabledMessage = IsEnabledMessage((int) p0);
            WakelockPlusApiCompanion(p0);
            return byteStringIsEnabledMessage;
        }
        return new ByteString(IsEnabledMessage(p0));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0 A[EDGE_INSN: B:46:0x00b0->B:37:0x00b0 BREAK  A[LOOP:0: B:5:0x000f->B:48:?], SYNTHETIC] */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long WakelockPlusApiCompanioncodec2() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.size
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lba
            r0 = 0
            r4 = -7
            r1 = r0
            r5 = r4
            r3 = r2
            r2 = r1
        Lf:
            okio.Segment r7 = r15.head
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            byte[] r8 = r7.data
            int r9 = r7.pos
            int r10 = r7.limit
        L1a:
            if (r9 >= r10) goto L9c
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L6e
            r12 = 57
            if (r11 > r12) goto L6e
            int r12 = 48 - r11
            r13 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r13 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r13 < 0) goto L3e
            if (r13 != 0) goto L38
            long r13 = (long) r12
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r13 < 0) goto L3e
        L38:
            r13 = 10
            long r3 = r3 * r13
            long r11 = (long) r12
            long r3 = r3 + r11
            goto L79
        L3e:
            okio.Buffer r1 = new okio.Buffer
            r1.<init>()
            okio.Buffer r1 = r1.ToggleMessageCompanion(r3)
            okio.Buffer r1 = r1.FlutterError(r11)
            if (r0 != 0) goto L50
            r1.Messages_gKt()
        L50:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Number too large: "
            r0.<init>(r2)
            long r2 = r1.size
            java.nio.charset.Charset r4 = kotlin.text.Charsets.UTF_8
            java.lang.String r1 = r1.IsEnabledMessageCompanion(r2, r4)
            r0.append(r1)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            throw r1
        L6e:
            r12 = 45
            r13 = 1
            if (r11 != r12) goto L7e
            if (r1 != 0) goto L7e
            r11 = 1
            long r5 = r5 - r11
            r0 = r13
        L79:
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L1a
        L7e:
            if (r1 == 0) goto L82
            r2 = r13
            goto L9c
        L82:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected leading [0-9] or '-' character but was 0x"
            r0.<init>(r1)
            java.lang.String r1 = okio.Util.IsEnabledMessage(r11)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r1.<init>(r0)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            throw r1
        L9c:
            if (r9 != r10) goto La8
            okio.Segment r8 = r7.IsEnabledMessage()
            r15.head = r8
            okio.SegmentPool.ColorUtilsCompanion(r7)
            goto Laa
        La8:
            r7.pos = r9
        Laa:
            if (r2 != 0) goto Lb0
            okio.Segment r7 = r15.head
            if (r7 != 0) goto Lf
        Lb0:
            long r5 = r15.size
            long r1 = (long) r1
            long r5 = r5 - r1
            r15.size = r5
            if (r0 != 0) goto Lb9
            long r3 = -r3
        Lb9:
            return r3
        Lba:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.WakelockPlusApiCompanioncodec2():long");
    }

    @Override // okio.BufferedSource
    public final void IsEnabledMessage(Buffer p0, long p1) throws EOFException {
        Intrinsics.checkNotNullParameter(p0, "");
        long j = this.size;
        if (j < p1) {
            p0.write(this, j);
            throw new EOFException();
        }
        p0.write(this, p1);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7 A[EDGE_INSN: B:43:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long WakelockPlusApiCodec() throws java.io.EOFException {
        /*
            r14 = this;
            long r0 = r14.size
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lae
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            okio.Segment r6 = r14.head
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            byte[] r7 = r6.data
            int r8 = r6.pos
            int r9 = r6.limit
        L16:
            if (r8 >= r9) goto L93
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L25
            r11 = 57
            if (r10 > r11) goto L25
            int r11 = r10 + (-48)
            goto L3a
        L25:
            r11 = 97
            if (r10 < r11) goto L2e
            r12 = 102(0x66, float:1.43E-43)
            if (r10 > r12) goto L2e
            goto L36
        L2e:
            r11 = 65
            if (r10 < r11) goto L75
            r12 = 70
            if (r10 > r12) goto L75
        L36:
            int r11 = r10 - r11
            int r11 = r11 + 10
        L3a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L4a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L16
        L4a:
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            okio.Buffer r0 = r0.ArtificialStackFrames(r4)
            okio.Buffer r0 = r0.FlutterError(r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Number too large: "
            r1.<init>(r2)
            long r2 = r0.size
            java.nio.charset.Charset r4 = kotlin.text.Charsets.UTF_8
            java.lang.String r0 = r0.IsEnabledMessageCompanion(r2, r4)
            r1.append(r0)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        L75:
            if (r0 == 0) goto L79
            r1 = 1
            goto L93
        L79:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            r0.<init>(r1)
            java.lang.String r1 = okio.Util.IsEnabledMessage(r10)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r1.<init>(r0)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            throw r1
        L93:
            if (r8 != r9) goto L9f
            okio.Segment r7 = r6.IsEnabledMessage()
            r14.head = r7
            okio.SegmentPool.ColorUtilsCompanion(r6)
            goto La1
        L9f:
            r6.pos = r8
        La1:
            if (r1 != 0) goto La7
            okio.Segment r6 = r14.head
            if (r6 != 0) goto Lb
        La7:
            long r1 = r14.size
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.size = r1
            return r4
        Lae:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.WakelockPlusApiCodec():long");
    }

    @Override // okio.BufferedSource
    public final int WakelockPlusApiCompanionExternalSyntheticLambda0() throws EOFException {
        int iMessages_gKt;
        int iMessages_gKt2;
        if (this.size >= 4) {
            Segment segment = this.head;
            Intrinsics.checkNotNull(segment);
            int i = segment.pos;
            int i2 = segment.limit;
            if (i2 - i < 4) {
                iMessages_gKt = ((Messages_gKt() & 255) << 24) | ((Messages_gKt() & 255) << 16) | ((Messages_gKt() & 255) << 8);
                iMessages_gKt2 = Messages_gKt() & 255;
            } else {
                byte[] bArr = segment.data;
                byte b = bArr[i];
                byte b2 = bArr[i + 1];
                byte b3 = bArr[i + 2];
                int i3 = i + 4;
                byte b4 = bArr[i + 3];
                this.size -= 4;
                if (i3 == i2) {
                    this.head = segment.IsEnabledMessage();
                    SegmentPool.ColorUtilsCompanion(segment);
                } else {
                    segment.pos = i3;
                }
                iMessages_gKt = b4 & 255;
                iMessages_gKt2 = ((b2 & 255) << 16) | ((b & 255) << 24) | ((b3 & 255) << 8);
            }
            return iMessages_gKt | iMessages_gKt2;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final long ArtificialStackFrames() throws EOFException {
        if (this.size >= 8) {
            Segment segment = this.head;
            Intrinsics.checkNotNull(segment);
            int i = segment.pos;
            int i2 = segment.limit;
            if (i2 - i < 8) {
                return ((((long) WakelockPlusApiCompanionExternalSyntheticLambda0()) & KeyboardMap.kValueMask) << 32) | (KeyboardMap.kValueMask & ((long) WakelockPlusApiCompanionExternalSyntheticLambda0()));
            }
            byte[] bArr = segment.data;
            long j = bArr[i];
            long j2 = bArr[i + 1];
            long j3 = bArr[i + 2];
            long j4 = bArr[i + 3];
            long j5 = bArr[i + 4];
            long j6 = bArr[i + 5];
            long j7 = bArr[i + 6];
            int i3 = i + 8;
            long j8 = bArr[i + 7];
            this.size -= 8;
            if (i3 == i2) {
                this.head = segment.IsEnabledMessage();
                SegmentPool.ColorUtilsCompanion(segment);
            } else {
                segment.pos = i3;
            }
            return (j8 & 255) | ((j & 255) << 56) | ((j2 & 255) << 48) | ((j3 & 255) << 40) | ((j4 & 255) << 32) | ((j5 & 255) << 24) | ((j6 & 255) << 16) | ((j7 & 255) << 8);
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public final short CoroutineDebuggingKt() throws EOFException {
        int iMessages_gKt;
        int iMessages_gKt2;
        if (this.size >= 2) {
            Segment segment = this.head;
            Intrinsics.checkNotNull(segment);
            int i = segment.pos;
            int i2 = segment.limit;
            if (i2 - i < 2) {
                iMessages_gKt = (Messages_gKt() & 255) << 8;
                iMessages_gKt2 = Messages_gKt() & 255;
            } else {
                byte[] bArr = segment.data;
                byte b = bArr[i];
                int i3 = i + 2;
                byte b2 = bArr[i + 1];
                this.size -= 2;
                if (i3 == i2) {
                    this.head = segment.IsEnabledMessage();
                    SegmentPool.ColorUtilsCompanion(segment);
                } else {
                    segment.pos = i3;
                }
                iMessages_gKt = b2 & 255;
                iMessages_gKt2 = (b & 255) << 8;
            }
            return (short) (iMessages_gKt | iMessages_gKt2);
        }
        throw new EOFException();
    }

    public final ByteString ICustomTabsCallback() {
        long j = this.size;
        if (j > 2147483647L) {
            StringBuilder sb = new StringBuilder("size > Int.MAX_VALUE: ");
            sb.append(this.size);
            throw new IllegalStateException(sb.toString().toString());
        }
        return IsEnabledMessage((int) j);
    }

    @Override // okio.Sink
    public final void write(Buffer p0, long p1) {
        Segment segment;
        Segment segmentColorUtils;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 == this) {
            throw new IllegalArgumentException("source == this".toString());
        }
        Util.IsEnabledMessageCompanion(p0.size, 0L, p1);
        while (p1 > 0) {
            Segment segment2 = p0.head;
            Intrinsics.checkNotNull(segment2);
            int i = segment2.limit;
            Segment segment3 = p0.head;
            Intrinsics.checkNotNull(segment3);
            long j = i - segment3.pos;
            int i2 = 0;
            if (p1 < j) {
                Segment segment4 = this.head;
                if (segment4 != null) {
                    Intrinsics.checkNotNull(segment4);
                    segment = segment4.prev;
                } else {
                    segment = null;
                }
                if (segment != null && segment.owner) {
                    if ((((long) segment.limit) + p1) - ((long) (segment.shared ? 0 : segment.pos)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        Segment segment5 = p0.head;
                        Intrinsics.checkNotNull(segment5);
                        segment5.IsEnabledMessage(segment, (int) p1);
                        p0.size -= p1;
                        this.size += p1;
                        return;
                    }
                }
                Segment segment6 = p0.head;
                Intrinsics.checkNotNull(segment6);
                int i3 = (int) p1;
                if (i3 <= 0 || i3 > segment6.limit - segment6.pos) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i3 >= 1024) {
                    segment6.shared = true;
                    segmentColorUtils = new Segment(segment6.data, segment6.pos, segment6.limit, true, false);
                } else {
                    segmentColorUtils = SegmentPool.ColorUtils();
                    byte[] bArr = segment6.data;
                    byte[] bArr2 = segmentColorUtils.data;
                    int i4 = segment6.pos;
                    ArraysKt.copyInto$default(bArr, bArr2, 0, i4, i4 + i3, 2, (Object) null);
                }
                segmentColorUtils.limit = segmentColorUtils.pos + i3;
                segment6.pos += i3;
                Segment segment7 = segment6.prev;
                Intrinsics.checkNotNull(segment7);
                segment7.ColorUtils(segmentColorUtils);
                p0.head = segmentColorUtils;
            }
            Segment segment8 = p0.head;
            Intrinsics.checkNotNull(segment8);
            long j2 = segment8.limit - segment8.pos;
            p0.head = segment8.IsEnabledMessage();
            Segment segment9 = this.head;
            if (segment9 == null) {
                this.head = segment8;
                segment8.prev = segment8;
                segment8.next = segment8.prev;
            } else {
                Intrinsics.checkNotNull(segment9);
                Segment segment10 = segment9.prev;
                Intrinsics.checkNotNull(segment10);
                Segment segmentColorUtils2 = segment10.ColorUtils(segment8);
                Segment segment11 = segmentColorUtils2.prev;
                if (segment11 == segmentColorUtils2) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                Intrinsics.checkNotNull(segment11);
                if (segment11.owner) {
                    int i5 = segmentColorUtils2.limit - segmentColorUtils2.pos;
                    Segment segment12 = segmentColorUtils2.prev;
                    Intrinsics.checkNotNull(segment12);
                    int i6 = segment12.limit;
                    Segment segment13 = segmentColorUtils2.prev;
                    Intrinsics.checkNotNull(segment13);
                    if (!segment13.shared) {
                        Segment segment14 = segmentColorUtils2.prev;
                        Intrinsics.checkNotNull(segment14);
                        i2 = segment14.pos;
                    }
                    if (i5 <= (8192 - i6) + i2) {
                        Segment segment15 = segmentColorUtils2.prev;
                        Intrinsics.checkNotNull(segment15);
                        segmentColorUtils2.IsEnabledMessage(segment15, i5);
                        segmentColorUtils2.IsEnabledMessage();
                        SegmentPool.ColorUtilsCompanion(segmentColorUtils2);
                    }
                }
            }
            p0.size -= j2;
            this.size += j2;
            p1 -= j2;
        }
    }

    @Override // okio.BufferedSource
    public final boolean ToggleMessage(long p0) {
        return this.size >= p0;
    }

    @Override // okio.BufferedSource
    public final boolean WakelockPlusApiCompanion() {
        return this.size == 0;
    }
}
