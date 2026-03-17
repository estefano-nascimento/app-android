package okhttp3.internal.ws;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.internal.BufferKt;

/* JADX INFO: loaded from: classes2.dex */
public final class WebSocketReader {
    public static int ColorUtilsCompanion;
    public static int IsEnabledMessage;
    boolean closed;
    final FrameCallback frameCallback;
    long frameLength;
    final boolean isClient;
    boolean isControlFrame;
    boolean isFinalFrame;
    private final Buffer.UnsafeCursor maskCursor;
    private final byte[] maskKey;
    int opcode;
    final BufferedSource source;
    private final Buffer controlFrameBuffer = new Buffer();
    private final Buffer messageFrameBuffer = new Buffer();

    /* JADX INFO: loaded from: classes5.dex */
    public interface FrameCallback {
        void onReadClose(int i, String str);

        void onReadMessage(String str) throws IOException;

        void onReadMessage(ByteString byteString) throws IOException;

        void onReadPing(ByteString byteString);

        void onReadPong(ByteString byteString);
    }

    WebSocketReader(boolean z, BufferedSource bufferedSource, FrameCallback frameCallback) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        if (frameCallback == null) {
            throw new NullPointerException("frameCallback == null");
        }
        this.isClient = z;
        this.source = bufferedSource;
        this.frameCallback = frameCallback;
        this.maskKey = z ? null : new byte[4];
        this.maskCursor = z ? null : new Buffer.UnsafeCursor();
    }

    final void processNextFrame() throws IOException {
        readHeader();
        if (this.isControlFrame) {
            readControlFrame();
        } else {
            readMessageFrame();
        }
    }

    private void readHeader() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        long timeoutNanos = this.source.timeout().getTimeoutNanos();
        this.source.timeout().clearTimeout();
        try {
            byte bMessages_gKt = this.source.Messages_gKt();
            this.source.timeout().timeout(timeoutNanos, TimeUnit.NANOSECONDS);
            this.opcode = bMessages_gKt & Ascii.SI;
            boolean z = (bMessages_gKt & 128) != 0;
            this.isFinalFrame = z;
            boolean z2 = (bMessages_gKt & 8) != 0;
            this.isControlFrame = z2;
            if (z2 && !z) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z3 = (bMessages_gKt & SignedBytes.MAX_POWER_OF_TWO) != 0;
            boolean z4 = (bMessages_gKt & 32) != 0;
            boolean z5 = (bMessages_gKt & 16) != 0;
            if (z3 || z4 || z5) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            byte bMessages_gKt2 = this.source.Messages_gKt();
            boolean z6 = (bMessages_gKt2 & 128) != 0;
            boolean z7 = this.isClient;
            if (z6 == z7) {
                throw new ProtocolException(z7 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j = bMessages_gKt2 & 127;
            this.frameLength = j;
            if (j == 126) {
                this.frameLength = ((long) this.source.CoroutineDebuggingKt()) & 65535;
            } else if (j == 127) {
                long jArtificialStackFrames = this.source.ArtificialStackFrames();
                this.frameLength = jArtificialStackFrames;
                if (jArtificialStackFrames < 0) {
                    StringBuilder sb = new StringBuilder("Frame length 0x");
                    sb.append(Long.toHexString(this.frameLength));
                    sb.append(" > 0x7FFFFFFFFFFFFFFF");
                    throw new ProtocolException(sb.toString());
                }
            }
            if (this.isControlFrame && this.frameLength > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z6) {
                this.source.IsEnabledMessage(this.maskKey);
            }
        } catch (Throwable th) {
            this.source.timeout().timeout(timeoutNanos, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private void readControlFrame() throws IOException {
        short sCoroutineDebuggingKt;
        long j = this.frameLength;
        String strIsEnabledMessageCompanion = "";
        if (j > 0) {
            this.source.IsEnabledMessage(this.controlFrameBuffer, j);
            if (!this.isClient) {
                Buffer buffer = this.controlFrameBuffer;
                Buffer.UnsafeCursor unsafeCursor = this.maskCursor;
                Intrinsics.checkNotNullParameter(unsafeCursor, "");
                BufferKt.ColorUtilsCompanion(buffer, unsafeCursor);
                this.maskCursor.ColorUtils(0L);
                WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        }
        switch (this.opcode) {
            case 8:
                long j2 = this.controlFrameBuffer.size;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j2 != 0) {
                    sCoroutineDebuggingKt = this.controlFrameBuffer.CoroutineDebuggingKt();
                    Buffer buffer2 = this.controlFrameBuffer;
                    strIsEnabledMessageCompanion = buffer2.IsEnabledMessageCompanion(buffer2.size, Charsets.UTF_8);
                    String strCloseCodeExceptionMessage = WebSocketProtocol.closeCodeExceptionMessage(sCoroutineDebuggingKt);
                    if (strCloseCodeExceptionMessage != null) {
                        throw new ProtocolException(strCloseCodeExceptionMessage);
                    }
                } else {
                    sCoroutineDebuggingKt = 1005;
                }
                this.frameCallback.onReadClose(sCoroutineDebuggingKt, strIsEnabledMessageCompanion);
                this.closed = true;
                return;
            case 9:
                FrameCallback frameCallback = this.frameCallback;
                Buffer buffer3 = this.controlFrameBuffer;
                frameCallback.onReadPing(buffer3.ColorUtils(buffer3.size));
                return;
            case 10:
                FrameCallback frameCallback2 = this.frameCallback;
                Buffer buffer4 = this.controlFrameBuffer;
                frameCallback2.onReadPong(buffer4.ColorUtils(buffer4.size));
                return;
            default:
                StringBuilder sb = new StringBuilder("Unknown control opcode: ");
                sb.append(Integer.toHexString(this.opcode));
                throw new ProtocolException(sb.toString());
        }
    }

    private void readMessageFrame() throws IOException {
        int i = this.opcode;
        if (i != 1 && i != 2) {
            StringBuilder sb = new StringBuilder("Unknown opcode: ");
            sb.append(Integer.toHexString(i));
            throw new ProtocolException(sb.toString());
        }
        readMessage();
        if (i == 1) {
            FrameCallback frameCallback = this.frameCallback;
            Buffer buffer = this.messageFrameBuffer;
            frameCallback.onReadMessage(buffer.IsEnabledMessageCompanion(buffer.size, Charsets.UTF_8));
        } else {
            FrameCallback frameCallback2 = this.frameCallback;
            Buffer buffer2 = this.messageFrameBuffer;
            frameCallback2.onReadMessage(buffer2.ColorUtils(buffer2.size));
        }
    }

    private void readUntilNonControlFrame() throws IOException {
        while (!this.closed) {
            readHeader();
            if (!this.isControlFrame) {
                return;
            } else {
                readControlFrame();
            }
        }
    }

    private void readMessage() throws IOException {
        while (!this.closed) {
            long j = this.frameLength;
            if (j > 0) {
                this.source.IsEnabledMessage(this.messageFrameBuffer, j);
                if (!this.isClient) {
                    Buffer buffer = this.messageFrameBuffer;
                    Buffer.UnsafeCursor unsafeCursor = this.maskCursor;
                    Intrinsics.checkNotNullParameter(unsafeCursor, "");
                    BufferKt.ColorUtilsCompanion(buffer, unsafeCursor);
                    this.maskCursor.ColorUtils(this.messageFrameBuffer.size - this.frameLength);
                    WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                    this.maskCursor.close();
                }
            }
            if (this.isFinalFrame) {
                return;
            }
            readUntilNonControlFrame();
            if (this.opcode != 0) {
                StringBuilder sb = new StringBuilder("Expected continuation opcode. Got: ");
                sb.append(Integer.toHexString(this.opcode));
                throw new ProtocolException(sb.toString());
            }
        }
        throw new IOException("closed");
    }

    public static int ColorUtils() {
        int i = ColorUtilsCompanion;
        int i2 = i % 5150593;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        IsEnabledMessage = iFreeMemory;
        return iFreeMemory;
    }
}
