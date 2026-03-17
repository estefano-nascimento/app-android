package okio;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0000H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H&¢\u0006\u0004\b\u000e\u0010\u0013J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0014H&¢\u0006\u0004\b\u0006\u0010\u0015J\u0017\u0010\b\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u0016H&¢\u0006\u0004\b\b\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0010H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0017H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0017H&¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0010H&¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0010H&¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u001fH&¢\u0006\u0004\b\u0006\u0010 J'\u0010\u0019\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H&¢\u0006\u0004\b\u0019\u0010!R\u0014\u0010\u0004\u001a\u00020\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0005"}, d2 = {"Lokio/BufferedSink;", "Lokio/Sink;", "Ljava/nio/channels/WritableByteChannel;", "Lokio/Buffer;", "IsEnabledMessage", "()Lokio/Buffer;", "ColorUtilsCompanion", "()Lokio/BufferedSink;", "IsEnabledMessageCompanion", "", "flush", "()V", "", "p0", "ColorUtils", "([B)Lokio/BufferedSink;", "", "p1", "p2", "([BII)Lokio/BufferedSink;", "Lokio/ByteString;", "(Lokio/ByteString;)Lokio/BufferedSink;", "Lokio/Source;", "", "(Lokio/Source;)J", "FlutterError", "(I)Lokio/BufferedSink;", "ToggleMessageCompanion", "(J)Lokio/BufferedSink;", "ArtificialStackFrames", "WakelockPlusApiCompanion", "", "(Ljava/lang/String;)Lokio/BufferedSink;", "(Ljava/lang/String;II)Lokio/BufferedSink;", "WakelockPlusApi"}, k = 1, mv = {1, 4, 1})
public interface BufferedSink extends Sink, WritableByteChannel {
    BufferedSink ArtificialStackFrames(long p0) throws IOException;

    BufferedSink ColorUtils(byte[] p0) throws IOException;

    BufferedSink ColorUtils(byte[] p0, int p1, int p2) throws IOException;

    BufferedSink ColorUtilsCompanion() throws IOException;

    BufferedSink ColorUtilsCompanion(String p0) throws IOException;

    BufferedSink ColorUtilsCompanion(ByteString p0) throws IOException;

    BufferedSink FlutterError(int p0) throws IOException;

    BufferedSink FlutterError(String p0, int p1, int p2) throws IOException;

    @Deprecated(level = DeprecationLevel.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @ReplaceWith(expression = "buffer", imports = {}))
    Buffer IsEnabledMessage();

    long IsEnabledMessageCompanion(Source p0) throws IOException;

    BufferedSink IsEnabledMessageCompanion() throws IOException;

    BufferedSink ToggleMessageCompanion(int p0) throws IOException;

    BufferedSink ToggleMessageCompanion(long p0) throws IOException;

    Buffer WakelockPlusApi();

    BufferedSink WakelockPlusApiCompanion(int p0) throws IOException;

    @Override // okio.Sink, java.io.Flushable
    void flush() throws IOException;
}
