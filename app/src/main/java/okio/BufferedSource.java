package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0000H&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0014H&¢\u0006\u0004\b\t\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u000b\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\u000b\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u0019H&¢\u0006\u0004\b\u000b\u0010\"J\u001f\u0010\u000b\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010$J\u000f\u0010%\u001a\u00020\bH&¢\u0006\u0004\b%\u0010 J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH&¢\u0006\u0004\b)\u0010 J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,J\u0017\u0010\u000b\u001a\u00020.2\u0006\u0010\u0007\u001a\u00020-H&¢\u0006\u0004\b\u000b\u0010/J\u0017\u00100\u001a\u00020.2\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020.H&¢\u0006\u0004\b2\u00103J\u0017\u0010\t\u001a\u00020.2\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0004\b\t\u00101J\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0004\b\r\u00104J\u0017\u0010\u0017\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0004\b\u0017\u00105J\u0017\u0010\u000b\u001a\u00020&2\u0006\u0010\u0007\u001a\u000206H&¢\u0006\u0004\b\u000b\u00107J\u0017\u0010\u0004\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0004\b\u0004\u00105R\u0014\u0010\u000b\u001a\u00020#8'X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00109"}, d2 = {"Lokio/BufferedSource;", "Lokio/Source;", "Ljava/nio/channels/ReadableByteChannel;", "", "WakelockPlusApiCompanion", "()Z", "Lokio/ByteString;", "p0", "", "FlutterError", "(Lokio/ByteString;)J", "IsEnabledMessage", "Ljava/io/InputStream;", "ToggleMessage", "()Ljava/io/InputStream;", "ToggleMessageCompanion", "()Lokio/BufferedSource;", "p1", "IsEnabledMessageCompanion", "(JLokio/ByteString;)Z", "Lokio/Sink;", "(Lokio/Sink;)J", "", "Messages_gKt", "()B", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()[B", "(J)[B", "ColorUtils", "(J)Lokio/ByteString;", "WakelockPlusApiCompanioncodec2", "()J", "", "([B)V", "Lokio/Buffer;", "(Lokio/Buffer;J)V", "WakelockPlusApiCodec", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()I", "ArtificialStackFrames", "", "CoroutineDebuggingKt", "()S", "Ljava/nio/charset/Charset;", "", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "ColorUtilsCompanion", "(J)Ljava/lang/String;", "ICustomTabsCallbackDefault", "()Ljava/lang/String;", "(J)Z", "(J)V", "Lokio/Options;", "(Lokio/Options;)I", "WakelockPlusApi", "()Lokio/Buffer;"}, k = 1, mv = {1, 4, 1})
public interface BufferedSource extends Source, ReadableByteChannel {
    long ArtificialStackFrames() throws IOException;

    ByteString ColorUtils(long p0) throws IOException;

    String ColorUtilsCompanion(long p0) throws IOException;

    short CoroutineDebuggingKt() throws IOException;

    long FlutterError(ByteString p0) throws IOException;

    long FlutterError(Sink p0) throws IOException;

    String FlutterError(long p0) throws IOException;

    String ICustomTabsCallbackDefault() throws IOException;

    int IsEnabledMessage(Options p0) throws IOException;

    long IsEnabledMessage(ByteString p0) throws IOException;

    String IsEnabledMessage(Charset p0) throws IOException;

    void IsEnabledMessage(Buffer p0, long p1) throws IOException;

    void IsEnabledMessage(byte[] p0) throws IOException;

    byte[] IsEnabledMessage(long p0) throws IOException;

    boolean IsEnabledMessageCompanion(long p0, ByteString p1) throws IOException;

    byte Messages_gKt() throws IOException;

    void Messages_gKt(long p0) throws IOException;

    InputStream ToggleMessage();

    boolean ToggleMessage(long p0) throws IOException;

    BufferedSource ToggleMessageCompanion();

    Buffer WakelockPlusApi();

    long WakelockPlusApiCodec() throws IOException;

    void WakelockPlusApiCompanion(long p0) throws IOException;

    boolean WakelockPlusApiCompanion() throws IOException;

    int WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException;

    byte[] WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException;

    long WakelockPlusApiCompanioncodec2() throws IOException;
}
