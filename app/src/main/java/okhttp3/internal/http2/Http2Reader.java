package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UShort;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Platform;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes5.dex */
final class Http2Reader implements Closeable {
    static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private final ContinuationSource continuation;
    final Hpack.Reader hpackReader;
    private final BufferedSource source;

    interface Handler {
        void ackSettings();

        void alternateService(int i, String str, ByteString byteString, String str2, int i2, long j);

        void data(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException;

        void goAway(int i, ErrorCode errorCode, ByteString byteString);

        void headers(boolean z, int i, int i2, List<Header> list);

        void ping(boolean z, int i, int i2);

        void priority(int i, int i2, int i3, boolean z);

        void pushPromise(int i, int i2, List<Header> list) throws IOException;

        void rstStream(int i, ErrorCode errorCode);

        void settings(boolean z, Settings settings);

        void windowUpdate(int i, long j);
    }

    Http2Reader(BufferedSource bufferedSource, boolean z) {
        this.source = bufferedSource;
        this.client = z;
        ContinuationSource continuationSource = new ContinuationSource(bufferedSource);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(4096, continuationSource);
    }

    public final void readConnectionPreface(Handler handler) throws IOException {
        if (this.client) {
            if (!nextFrame(true, handler)) {
                throw Http2.ioException("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        ByteString byteStringColorUtils = this.source.ColorUtils(Http2.CONNECTION_PREFACE.ColorUtilsCompanion());
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Util.format("<< CONNECTION %s", byteStringColorUtils.FlutterError()));
        }
        if (Http2.CONNECTION_PREFACE.equals(byteStringColorUtils)) {
            return;
        }
        Object[] objArr = new Object[1];
        String strColorUtils = byteStringColorUtils.utf8;
        if (strColorUtils == null) {
            strColorUtils = Platform.ColorUtils(byteStringColorUtils.getData());
            byteStringColorUtils.utf8 = strColorUtils;
        }
        objArr[0] = strColorUtils;
        throw Http2.ioException("Expected a connection header but was %s", objArr);
    }

    public final boolean nextFrame(boolean z, Handler handler) throws IOException {
        try {
            this.source.Messages_gKt(9L);
            int medium = readMedium(this.source);
            if (medium < 0 || medium > 16384) {
                throw Http2.ioException("FRAME_SIZE_ERROR: %s", Integer.valueOf(medium));
            }
            byte bMessages_gKt = (byte) (this.source.Messages_gKt() & 255);
            if (z && bMessages_gKt != 4) {
                throw Http2.ioException("Expected a SETTINGS frame but was %s", Byte.valueOf(bMessages_gKt));
            }
            byte bMessages_gKt2 = (byte) (this.source.Messages_gKt() & 255);
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.source.WakelockPlusApiCompanionExternalSyntheticLambda0() & Integer.MAX_VALUE;
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Http2.frameLog(true, iWakelockPlusApiCompanionExternalSyntheticLambda0, medium, bMessages_gKt, bMessages_gKt2));
            }
            switch (bMessages_gKt) {
                case 0:
                    readData(handler, medium, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    return true;
                case 1:
                    readHeaders(handler, medium, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    return true;
                case 2:
                    readPriority(handler, medium, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    return true;
                case 3:
                    readRstStream(handler, medium, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    return true;
                case 4:
                    readSettings(handler, medium, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    return true;
                case 5:
                    readPushPromise(handler, medium, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    return true;
                case 6:
                    readPing(handler, medium, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    return true;
                case 7:
                    readGoAway(handler, medium, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    return true;
                case 8:
                    readWindowUpdate(handler, medium, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    return true;
                default:
                    this.source.WakelockPlusApiCompanion(medium);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    private void readHeaders(Handler handler, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b & 1) != 0;
        short sMessages_gKt = (b & 8) != 0 ? (short) (this.source.Messages_gKt() & 255) : (short) 0;
        if ((b & 32) != 0) {
            readPriority(handler, i2);
            i -= 5;
        }
        handler.headers(z, i2, -1, readHeaderBlock(lengthWithoutPadding(i, b, sMessages_gKt), sMessages_gKt, b, i2));
    }

    private List<Header> readHeaderBlock(int i, short s, byte b, int i2) throws IOException {
        ContinuationSource continuationSource = this.continuation;
        continuationSource.left = i;
        continuationSource.length = i;
        this.continuation.padding = s;
        this.continuation.flags = b;
        this.continuation.streamId = i2;
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private void readData(Handler handler, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b & 1) != 0;
        if ((b & 32) != 0) {
            throw Http2.ioException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short sMessages_gKt = (b & 8) != 0 ? (short) (this.source.Messages_gKt() & 255) : (short) 0;
        handler.data(z, i2, this.source, lengthWithoutPadding(i, b, sMessages_gKt));
        this.source.WakelockPlusApiCompanion(sMessages_gKt);
    }

    private void readPriority(Handler handler, int i, byte b, int i2) throws IOException {
        if (i != 5) {
            throw Http2.ioException("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw Http2.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        readPriority(handler, i2);
    }

    private void readPriority(Handler handler, int i) throws IOException {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.source.WakelockPlusApiCompanionExternalSyntheticLambda0();
        handler.priority(i, iWakelockPlusApiCompanionExternalSyntheticLambda0 & Integer.MAX_VALUE, (this.source.Messages_gKt() & 255) + 1, (Integer.MIN_VALUE & iWakelockPlusApiCompanionExternalSyntheticLambda0) != 0);
    }

    private void readRstStream(Handler handler, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            throw Http2.ioException("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw Http2.ioException("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.source.WakelockPlusApiCompanionExternalSyntheticLambda0();
        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(iWakelockPlusApiCompanionExternalSyntheticLambda0);
        if (errorCodeFromHttp2 == null) {
            throw Http2.ioException("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iWakelockPlusApiCompanionExternalSyntheticLambda0));
        }
        handler.rstStream(i2, errorCodeFromHttp2);
    }

    private void readSettings(Handler handler, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            throw Http2.ioException("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b & 1) != 0) {
            if (i != 0) {
                throw Http2.ioException("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            handler.ackSettings();
            return;
        }
        if (i % 6 != 0) {
            throw Http2.ioException("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        Settings settings = new Settings();
        for (int i3 = 0; i3 < i; i3 += 6) {
            int iCoroutineDebuggingKt = this.source.CoroutineDebuggingKt() & UShort.MAX_VALUE;
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.source.WakelockPlusApiCompanionExternalSyntheticLambda0();
            if (iCoroutineDebuggingKt == 2) {
                if (iWakelockPlusApiCompanionExternalSyntheticLambda0 != 0 && iWakelockPlusApiCompanionExternalSyntheticLambda0 != 1) {
                    throw Http2.ioException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (iCoroutineDebuggingKt == 3) {
                iCoroutineDebuggingKt = 4;
            } else if (iCoroutineDebuggingKt != 4) {
                if (iCoroutineDebuggingKt == 5 && (iWakelockPlusApiCompanionExternalSyntheticLambda0 < 16384 || iWakelockPlusApiCompanionExternalSyntheticLambda0 > 16777215)) {
                    throw Http2.ioException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iWakelockPlusApiCompanionExternalSyntheticLambda0));
                }
            } else {
                if (iWakelockPlusApiCompanionExternalSyntheticLambda0 < 0) {
                    throw Http2.ioException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                iCoroutineDebuggingKt = 7;
            }
            settings.set(iCoroutineDebuggingKt, iWakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        handler.settings(false, settings);
    }

    private void readPushPromise(Handler handler, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw Http2.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short sMessages_gKt = (b & 8) != 0 ? (short) (this.source.Messages_gKt() & 255) : (short) 0;
        handler.pushPromise(i2, Integer.MAX_VALUE & this.source.WakelockPlusApiCompanionExternalSyntheticLambda0(), readHeaderBlock(lengthWithoutPadding(i - 4, b, sMessages_gKt), sMessages_gKt, b, i2));
    }

    private void readPing(Handler handler, int i, byte b, int i2) throws IOException {
        if (i != 8) {
            throw Http2.ioException("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw Http2.ioException("TYPE_PING streamId != 0", new Object[0]);
        }
        handler.ping((b & 1) != 0, this.source.WakelockPlusApiCompanionExternalSyntheticLambda0(), this.source.WakelockPlusApiCompanionExternalSyntheticLambda0());
    }

    private void readGoAway(Handler handler, int i, byte b, int i2) throws IOException {
        if (i < 8) {
            throw Http2.ioException("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw Http2.ioException("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.source.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = this.source.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i3 = i - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(iWakelockPlusApiCompanionExternalSyntheticLambda02);
        if (errorCodeFromHttp2 == null) {
            throw Http2.ioException("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iWakelockPlusApiCompanionExternalSyntheticLambda02));
        }
        ByteString byteStringColorUtils = ByteString.EMPTY;
        if (i3 > 0) {
            byteStringColorUtils = this.source.ColorUtils(i3);
        }
        handler.goAway(iWakelockPlusApiCompanionExternalSyntheticLambda0, errorCodeFromHttp2, byteStringColorUtils);
    }

    private void readWindowUpdate(Handler handler, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            throw Http2.ioException("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long jWakelockPlusApiCompanionExternalSyntheticLambda0 = ((long) this.source.WakelockPlusApiCompanionExternalSyntheticLambda0()) & 2147483647L;
        if (jWakelockPlusApiCompanionExternalSyntheticLambda0 == 0) {
            throw Http2.ioException("windowSizeIncrement was 0", Long.valueOf(jWakelockPlusApiCompanionExternalSyntheticLambda0));
        }
        handler.windowUpdate(i2, jWakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.source.close();
    }

    static final class ContinuationSource implements Source {
        byte flags;
        int left;
        int length;
        short padding;
        private final BufferedSource source;
        int streamId;

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }

        ContinuationSource(BufferedSource bufferedSource) {
            this.source = bufferedSource;
        }

        @Override // okio.Source
        public final long read(Buffer buffer, long j) throws IOException {
            while (true) {
                int i = this.left;
                if (i == 0) {
                    this.source.WakelockPlusApiCompanion(this.padding);
                    this.padding = (short) 0;
                    if ((this.flags & 4) != 0) {
                        return -1L;
                    }
                    readContinuationHeader();
                } else {
                    long j2 = this.source.read(buffer, Math.min(j, i));
                    if (j2 == -1) {
                        return -1L;
                    }
                    this.left = (int) (((long) this.left) - j2);
                    return j2;
                }
            }
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: timeout */
        public final Timeout getIsEnabledMessageCompanion() {
            return this.source.getIsEnabledMessageCompanion();
        }

        private void readContinuationHeader() throws IOException {
            int i = this.streamId;
            int medium = Http2Reader.readMedium(this.source);
            this.left = medium;
            this.length = medium;
            byte bMessages_gKt = (byte) (this.source.Messages_gKt() & 255);
            this.flags = (byte) (this.source.Messages_gKt() & 255);
            if (Http2Reader.logger.isLoggable(Level.FINE)) {
                Http2Reader.logger.fine(Http2.frameLog(true, this.streamId, this.length, bMessages_gKt, this.flags));
            }
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.source.WakelockPlusApiCompanionExternalSyntheticLambda0() & Integer.MAX_VALUE;
            this.streamId = iWakelockPlusApiCompanionExternalSyntheticLambda0;
            if (bMessages_gKt != 9) {
                throw Http2.ioException("%s != TYPE_CONTINUATION", Byte.valueOf(bMessages_gKt));
            }
            if (iWakelockPlusApiCompanionExternalSyntheticLambda0 != i) {
                throw Http2.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    static int readMedium(BufferedSource bufferedSource) throws IOException {
        return (bufferedSource.Messages_gKt() & 255) | ((bufferedSource.Messages_gKt() & 255) << 16) | ((bufferedSource.Messages_gKt() & 255) << 8);
    }

    static int lengthWithoutPadding(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw Http2.ioException("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
