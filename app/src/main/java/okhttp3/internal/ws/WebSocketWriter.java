package okhttp3.internal.ws;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.Sink;
import okio.Timeout;
import okio.internal.BufferKt;

/* JADX INFO: loaded from: classes5.dex */
final class WebSocketWriter {
    boolean activeWriter;
    final Buffer buffer = new Buffer();
    final FrameSink frameSink = new FrameSink();
    final boolean isClient;
    private final Buffer.UnsafeCursor maskCursor;
    private final byte[] maskKey;
    final Random random;
    final BufferedSink sink;
    final Buffer sinkBuffer;
    boolean writerClosed;

    WebSocketWriter(boolean z, BufferedSink bufferedSink, Random random) {
        if (bufferedSink == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.isClient = z;
        this.sink = bufferedSink;
        this.sinkBuffer = bufferedSink.getIsEnabledMessageCompanion();
        this.random = random;
        this.maskKey = z ? new byte[4] : null;
        this.maskCursor = z ? new Buffer.UnsafeCursor() : null;
    }

    final void writePing(ByteString byteString) throws IOException {
        writeControlFrame(9, byteString);
    }

    final void writePong(ByteString byteString) throws IOException {
        writeControlFrame(10, byteString);
    }

    final void writeClose(int i, ByteString byteString) throws IOException {
        ByteString byteStringColorUtils = ByteString.EMPTY;
        if (i != 0 || byteString != null) {
            if (i != 0) {
                WebSocketProtocol.validateCloseCode(i);
            }
            Buffer buffer = new Buffer();
            buffer.WakelockPlusApiCompanion(i);
            if (byteString != null) {
                Intrinsics.checkNotNullParameter(byteString, "");
                byteString.ColorUtils(buffer, 0, byteString.ColorUtilsCompanion());
            }
            byteStringColorUtils = buffer.ColorUtils(buffer.size);
        }
        try {
            writeControlFrame(8, byteStringColorUtils);
        } finally {
            this.writerClosed = true;
        }
    }

    final Sink newMessageSink(int i, long j) {
        if (this.activeWriter) {
            throw new IllegalStateException("Another message writer is active. Did you call close()?");
        }
        this.activeWriter = true;
        this.frameSink.formatOpcode = i;
        this.frameSink.contentLength = j;
        this.frameSink.isFirstFrame = true;
        this.frameSink.closed = false;
        return this.frameSink;
    }

    final void writeMessageFrame(int i, long j, boolean z, boolean z2) throws IOException {
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        if (!z) {
            i = 0;
        }
        if (z2) {
            i |= 128;
        }
        this.sinkBuffer.FlutterError(i);
        int i2 = this.isClient ? 128 : 0;
        if (j <= 125) {
            this.sinkBuffer.FlutterError(i2 | ((int) j));
        } else if (j <= 65535) {
            this.sinkBuffer.FlutterError(i2 | 126);
            this.sinkBuffer.WakelockPlusApiCompanion((int) j);
        } else {
            this.sinkBuffer.FlutterError(i2 | 127);
            this.sinkBuffer.WakelockPlusApiCodec(j);
        }
        if (this.isClient) {
            this.random.nextBytes(this.maskKey);
            Buffer buffer = this.sinkBuffer;
            byte[] bArr = this.maskKey;
            Intrinsics.checkNotNullParameter(bArr, "");
            buffer.ColorUtils(bArr, 0, bArr.length);
            if (j > 0) {
                long j2 = this.sinkBuffer.size;
                this.sinkBuffer.write(this.buffer, j);
                Buffer buffer2 = this.sinkBuffer;
                Buffer.UnsafeCursor unsafeCursor = this.maskCursor;
                Intrinsics.checkNotNullParameter(unsafeCursor, "");
                BufferKt.ColorUtilsCompanion(buffer2, unsafeCursor);
                this.maskCursor.ColorUtils(j2);
                WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            this.sinkBuffer.write(this.buffer, j);
        }
        this.sink.ColorUtilsCompanion();
    }

    final class FrameSink implements Sink {
        boolean closed;
        long contentLength;
        int formatOpcode;
        boolean isFirstFrame;

        FrameSink() {
        }

        @Override // okio.Sink
        public final void write(Buffer buffer, long j) throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            WebSocketWriter.this.buffer.write(buffer, j);
            boolean z = this.isFirstFrame && this.contentLength != -1 && WebSocketWriter.this.buffer.size > this.contentLength - PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            long jFlutterError = WebSocketWriter.this.buffer.FlutterError();
            if (jFlutterError <= 0 || z) {
                return;
            }
            WebSocketWriter.this.writeMessageFrame(this.formatOpcode, jFlutterError, this.isFirstFrame, false);
            this.isFirstFrame = false;
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            WebSocketWriter webSocketWriter = WebSocketWriter.this;
            webSocketWriter.writeMessageFrame(this.formatOpcode, webSocketWriter.buffer.size, this.isFirstFrame, false);
            this.isFirstFrame = false;
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: timeout */
        public final Timeout getFlutterError() {
            return WebSocketWriter.this.sink.getFlutterError();
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.closed) {
                throw new IOException("closed");
            }
            WebSocketWriter webSocketWriter = WebSocketWriter.this;
            webSocketWriter.writeMessageFrame(this.formatOpcode, webSocketWriter.buffer.size, this.isFirstFrame, true);
            this.closed = true;
            WebSocketWriter.this.activeWriter = false;
        }
    }

    private void writeControlFrame(int i, ByteString byteString) throws IOException {
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        int iColorUtilsCompanion = byteString.ColorUtilsCompanion();
        if (iColorUtilsCompanion > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.sinkBuffer.FlutterError(i | 128);
        if (this.isClient) {
            this.sinkBuffer.FlutterError(iColorUtilsCompanion | 128);
            this.random.nextBytes(this.maskKey);
            Buffer buffer = this.sinkBuffer;
            byte[] bArr = this.maskKey;
            Intrinsics.checkNotNullParameter(bArr, "");
            buffer.ColorUtils(bArr, 0, bArr.length);
            if (iColorUtilsCompanion > 0) {
                long j = this.sinkBuffer.size;
                Buffer buffer2 = this.sinkBuffer;
                Intrinsics.checkNotNullParameter(byteString, "");
                byteString.ColorUtils(buffer2, 0, byteString.ColorUtilsCompanion());
                Buffer buffer3 = this.sinkBuffer;
                Buffer.UnsafeCursor unsafeCursor = this.maskCursor;
                Intrinsics.checkNotNullParameter(unsafeCursor, "");
                BufferKt.ColorUtilsCompanion(buffer3, unsafeCursor);
                this.maskCursor.ColorUtils(j);
                WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            this.sinkBuffer.FlutterError(iColorUtilsCompanion);
            Buffer buffer4 = this.sinkBuffer;
            Intrinsics.checkNotNullParameter(byteString, "");
            byteString.ColorUtils(buffer4, 0, byteString.ColorUtilsCompanion());
        }
        this.sink.flush();
    }
}
