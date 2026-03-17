package io.grpc.okhttp.internal.framed;

import com.google.common.primitives.SignedBytes;
import io.grpc.okhttp.internal.framed.FrameReader;
import io.grpc.okhttp.internal.framed.Hpack;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Platform;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes5.dex */
public final class Http2 implements Variant {
    private static final Logger ColorUtilsCompanion = Logger.getLogger(FrameLogger.class.getName());
    private static final ByteString FlutterError = ByteString.ColorUtilsCompanion("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    @Override // io.grpc.okhttp.internal.framed.Variant
    public final FrameReader FlutterError(BufferedSource bufferedSource, boolean z) {
        return new Reader(bufferedSource, z);
    }

    @Override // io.grpc.okhttp.internal.framed.Variant
    public final FrameWriter ColorUtilsCompanion(BufferedSink bufferedSink, boolean z) {
        return new Writer(bufferedSink, z);
    }

    static final class Reader implements FrameReader {
        final Hpack.Reader ColorUtils;
        private final boolean ColorUtilsCompanion;
        private final BufferedSource IsEnabledMessage;
        private final ContinuationSource IsEnabledMessageCompanion;

        Reader(BufferedSource bufferedSource, boolean z) {
            this.IsEnabledMessage = bufferedSource;
            this.ColorUtilsCompanion = z;
            ContinuationSource continuationSource = new ContinuationSource(bufferedSource);
            this.IsEnabledMessageCompanion = continuationSource;
            this.ColorUtils = new Hpack.Reader(4096, continuationSource);
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader
        public final void ColorUtils() throws IOException {
            if (this.ColorUtilsCompanion) {
                return;
            }
            ByteString byteStringColorUtils = this.IsEnabledMessage.ColorUtils(Http2.FlutterError.ColorUtilsCompanion());
            if (Http2.ColorUtilsCompanion.isLoggable(Level.FINE)) {
                Http2.ColorUtilsCompanion.fine(String.format("<< CONNECTION %s", byteStringColorUtils.FlutterError()));
            }
            if (Http2.FlutterError.equals(byteStringColorUtils)) {
                return;
            }
            Object[] objArr = new Object[1];
            String strColorUtils = byteStringColorUtils.utf8;
            if (strColorUtils == null) {
                strColorUtils = Platform.ColorUtils(byteStringColorUtils.getData());
                byteStringColorUtils.utf8 = strColorUtils;
            }
            objArr[0] = strColorUtils;
            throw Http2.IsEnabledMessageCompanion("Expected a connection header but was %s", objArr);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // io.grpc.okhttp.internal.framed.FrameReader
        public final boolean ColorUtilsCompanion(FrameReader.Handler handler) throws IOException {
            try {
                this.IsEnabledMessage.Messages_gKt(9L);
                int iIsEnabledMessageCompanion = Http2.IsEnabledMessageCompanion(this.IsEnabledMessage);
                if (iIsEnabledMessageCompanion < 0 || iIsEnabledMessageCompanion > 16384) {
                    throw Http2.IsEnabledMessageCompanion("FRAME_SIZE_ERROR: %s", new Object[]{Integer.valueOf(iIsEnabledMessageCompanion)});
                }
                byte bMessages_gKt = (byte) (this.IsEnabledMessage.Messages_gKt() & 255);
                byte bMessages_gKt2 = (byte) (this.IsEnabledMessage.Messages_gKt() & 255);
                int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0() & Integer.MAX_VALUE;
                if (Http2.ColorUtilsCompanion.isLoggable(Level.FINE)) {
                    Http2.ColorUtilsCompanion.fine(FrameLogger.FlutterError(true, iWakelockPlusApiCompanionExternalSyntheticLambda0, iIsEnabledMessageCompanion, bMessages_gKt, bMessages_gKt2));
                }
                switch (bMessages_gKt) {
                    case 0:
                        boolean z = (bMessages_gKt2 & 1) != 0;
                        if ((bMessages_gKt2 & 32) != 0) {
                            throw Http2.IsEnabledMessageCompanion("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                        }
                        short sMessages_gKt = (bMessages_gKt2 & 8) != 0 ? (short) (this.IsEnabledMessage.Messages_gKt() & 255) : (short) 0;
                        handler.ColorUtilsCompanion(z, iWakelockPlusApiCompanionExternalSyntheticLambda0, this.IsEnabledMessage, Http2.IsEnabledMessage(iIsEnabledMessageCompanion, bMessages_gKt2, sMessages_gKt));
                        this.IsEnabledMessage.WakelockPlusApiCompanion(sMessages_gKt);
                        return true;
                    case 1:
                        if (iWakelockPlusApiCompanionExternalSyntheticLambda0 == 0) {
                            throw Http2.IsEnabledMessageCompanion("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                        }
                        boolean z2 = (bMessages_gKt2 & 1) != 0;
                        short sMessages_gKt2 = (bMessages_gKt2 & 8) != 0 ? (short) (this.IsEnabledMessage.Messages_gKt() & 255) : (short) 0;
                        if ((bMessages_gKt2 & 32) != 0) {
                            IsEnabledMessage(handler, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                            iIsEnabledMessageCompanion -= 5;
                        }
                        List<Header> listColorUtilsCompanion = ColorUtilsCompanion(Http2.IsEnabledMessage(iIsEnabledMessageCompanion, bMessages_gKt2, sMessages_gKt2), sMessages_gKt2, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                        HeadersMode headersMode = HeadersMode.HTTP_20_HEADERS;
                        handler.ColorUtilsCompanion(z2, iWakelockPlusApiCompanionExternalSyntheticLambda0, listColorUtilsCompanion);
                        return true;
                    case 2:
                        if (iIsEnabledMessageCompanion != 5) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_PRIORITY length: %d != 5", new Object[]{Integer.valueOf(iIsEnabledMessageCompanion)});
                        }
                        if (iWakelockPlusApiCompanionExternalSyntheticLambda0 == 0) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_PRIORITY streamId == 0", new Object[0]);
                        }
                        IsEnabledMessage(handler, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                        return true;
                    case 3:
                        if (iIsEnabledMessageCompanion != 4) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_RST_STREAM length: %d != 4", new Object[]{Integer.valueOf(iIsEnabledMessageCompanion)});
                        }
                        if (iWakelockPlusApiCompanionExternalSyntheticLambda0 == 0) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_RST_STREAM streamId == 0", new Object[0]);
                        }
                        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0();
                        ErrorCode errorCodeIsEnabledMessage = ErrorCode.IsEnabledMessage(iWakelockPlusApiCompanionExternalSyntheticLambda02);
                        if (errorCodeIsEnabledMessage == null) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_RST_STREAM unexpected error code: %d", new Object[]{Integer.valueOf(iWakelockPlusApiCompanionExternalSyntheticLambda02)});
                        }
                        handler.FlutterError(iWakelockPlusApiCompanionExternalSyntheticLambda0, errorCodeIsEnabledMessage);
                        return true;
                    case 4:
                        if (iWakelockPlusApiCompanionExternalSyntheticLambda0 != 0) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_SETTINGS streamId != 0", new Object[0]);
                        }
                        if ((bMessages_gKt2 & 1) == 0) {
                            if (iIsEnabledMessageCompanion % 6 != 0) {
                                throw Http2.IsEnabledMessageCompanion("TYPE_SETTINGS length %% 6 != 0: %s", new Object[]{Integer.valueOf(iIsEnabledMessageCompanion)});
                            }
                            Settings settings = new Settings();
                            for (int i = 0; i < iIsEnabledMessageCompanion; i += 6) {
                                short sCoroutineDebuggingKt = this.IsEnabledMessage.CoroutineDebuggingKt();
                                int iWakelockPlusApiCompanionExternalSyntheticLambda03 = this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0();
                                switch (sCoroutineDebuggingKt) {
                                    case 1:
                                    case 6:
                                        settings.IsEnabledMessageCompanion(sCoroutineDebuggingKt, iWakelockPlusApiCompanionExternalSyntheticLambda03);
                                        break;
                                    case 2:
                                        if (iWakelockPlusApiCompanionExternalSyntheticLambda03 != 0 && iWakelockPlusApiCompanionExternalSyntheticLambda03 != 1) {
                                            throw Http2.IsEnabledMessageCompanion("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                        }
                                        settings.IsEnabledMessageCompanion(sCoroutineDebuggingKt, iWakelockPlusApiCompanionExternalSyntheticLambda03);
                                        break;
                                    case 3:
                                        sCoroutineDebuggingKt = 4;
                                        settings.IsEnabledMessageCompanion(sCoroutineDebuggingKt, iWakelockPlusApiCompanionExternalSyntheticLambda03);
                                        break;
                                    case 4:
                                        if (iWakelockPlusApiCompanionExternalSyntheticLambda03 < 0) {
                                            throw Http2.IsEnabledMessageCompanion("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                        }
                                        sCoroutineDebuggingKt = 7;
                                        settings.IsEnabledMessageCompanion(sCoroutineDebuggingKt, iWakelockPlusApiCompanionExternalSyntheticLambda03);
                                        break;
                                        break;
                                    case 5:
                                        if (iWakelockPlusApiCompanionExternalSyntheticLambda03 < 16384 || iWakelockPlusApiCompanionExternalSyntheticLambda03 > 16777215) {
                                            throw Http2.IsEnabledMessageCompanion("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", new Object[]{Integer.valueOf(iWakelockPlusApiCompanionExternalSyntheticLambda03)});
                                        }
                                        settings.IsEnabledMessageCompanion(sCoroutineDebuggingKt, iWakelockPlusApiCompanionExternalSyntheticLambda03);
                                        break;
                                    default:
                                        break;
                                }
                            }
                            handler.FlutterError(settings);
                            if ((settings.ColorUtils & 2) != 0 && settings.IsEnabledMessage[1] >= 0) {
                                Hpack.Reader reader = this.ColorUtils;
                                int i2 = (settings.ColorUtils & 2) != 0 ? settings.IsEnabledMessage[1] : -1;
                                reader.ColorUtils = i2;
                                reader.WakelockPlusApi = i2;
                                reader.IsEnabledMessage();
                            }
                        } else if (iIsEnabledMessageCompanion != 0) {
                            throw Http2.IsEnabledMessageCompanion("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                        }
                        return true;
                    case 5:
                        if (iWakelockPlusApiCompanionExternalSyntheticLambda0 == 0) {
                            throw Http2.IsEnabledMessageCompanion("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                        }
                        short sMessages_gKt3 = (bMessages_gKt2 & 8) != 0 ? (short) (this.IsEnabledMessage.Messages_gKt() & 255) : (short) 0;
                        handler.ColorUtilsCompanion(iWakelockPlusApiCompanionExternalSyntheticLambda0, this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0() & Integer.MAX_VALUE, ColorUtilsCompanion(Http2.IsEnabledMessage(iIsEnabledMessageCompanion - 4, bMessages_gKt2, sMessages_gKt3), sMessages_gKt3, bMessages_gKt2, iWakelockPlusApiCompanionExternalSyntheticLambda0));
                        return true;
                    case 6:
                        if (iIsEnabledMessageCompanion != 8) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_PING length != 8: %s", new Object[]{Integer.valueOf(iIsEnabledMessageCompanion)});
                        }
                        if (iWakelockPlusApiCompanionExternalSyntheticLambda0 != 0) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_PING streamId != 0", new Object[0]);
                        }
                        handler.IsEnabledMessageCompanion((bMessages_gKt2 & 1) != 0, this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0(), this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0());
                        return true;
                    case 7:
                        if (iIsEnabledMessageCompanion < 8) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_GOAWAY length < 8: %s", new Object[]{Integer.valueOf(iIsEnabledMessageCompanion)});
                        }
                        if (iWakelockPlusApiCompanionExternalSyntheticLambda0 != 0) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_GOAWAY streamId != 0", new Object[0]);
                        }
                        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0();
                        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0();
                        int i3 = iIsEnabledMessageCompanion - 8;
                        ErrorCode errorCodeIsEnabledMessage2 = ErrorCode.IsEnabledMessage(iWakelockPlusApiCompanionExternalSyntheticLambda05);
                        if (errorCodeIsEnabledMessage2 == null) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_GOAWAY unexpected error code: %d", new Object[]{Integer.valueOf(iWakelockPlusApiCompanionExternalSyntheticLambda05)});
                        }
                        ByteString byteStringColorUtils = ByteString.EMPTY;
                        if (i3 > 0) {
                            byteStringColorUtils = this.IsEnabledMessage.ColorUtils(i3);
                        }
                        handler.FlutterError(iWakelockPlusApiCompanionExternalSyntheticLambda04, errorCodeIsEnabledMessage2, byteStringColorUtils);
                        return true;
                    case 8:
                        if (iIsEnabledMessageCompanion != 4) {
                            throw Http2.IsEnabledMessageCompanion("TYPE_WINDOW_UPDATE length !=4: %s", new Object[]{Integer.valueOf(iIsEnabledMessageCompanion)});
                        }
                        long jWakelockPlusApiCompanionExternalSyntheticLambda0 = ((long) this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0()) & 2147483647L;
                        if (jWakelockPlusApiCompanionExternalSyntheticLambda0 == 0) {
                            throw Http2.IsEnabledMessageCompanion("windowSizeIncrement was 0", new Object[0]);
                        }
                        handler.ColorUtils(iWakelockPlusApiCompanionExternalSyntheticLambda0, jWakelockPlusApiCompanionExternalSyntheticLambda0);
                        return true;
                    default:
                        this.IsEnabledMessage.WakelockPlusApiCompanion(iIsEnabledMessageCompanion);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        private List<Header> ColorUtilsCompanion(int i, short s, byte b, int i2) throws IOException {
            ContinuationSource continuationSource = this.IsEnabledMessageCompanion;
            continuationSource.IsEnabledMessage = i;
            continuationSource.ColorUtils = i;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion = s;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion = b;
            this.IsEnabledMessageCompanion.FlutterError = i2;
            Hpack.Reader reader = this.ColorUtils;
            while (!reader.ToggleMessage.WakelockPlusApiCompanion()) {
                byte bMessages_gKt = reader.ToggleMessage.Messages_gKt();
                int i3 = bMessages_gKt & 255;
                if (i3 == 128) {
                    throw new IOException("index == 0");
                }
                if ((bMessages_gKt & 128) == 128) {
                    int iIsEnabledMessageCompanion = reader.IsEnabledMessageCompanion(i3, 127);
                    int i4 = iIsEnabledMessageCompanion - 1;
                    if (Hpack.Reader.ColorUtilsCompanion(i4)) {
                        reader.ColorUtilsCompanion.add(Hpack.ColorUtils[i4]);
                    } else {
                        int length = reader.Messages_gKt + 1 + (i4 - Hpack.ColorUtils.length);
                        if (length >= 0) {
                            Header[] headerArr = reader.IsEnabledMessageCompanion;
                            if (length <= headerArr.length - 1) {
                                reader.ColorUtilsCompanion.add(headerArr[length]);
                            }
                        }
                        StringBuilder sb = new StringBuilder("Header index too large ");
                        sb.append(iIsEnabledMessageCompanion);
                        throw new IOException(sb.toString());
                    }
                } else if (i3 == 64) {
                    reader.IsEnabledMessageCompanion(new Header(Hpack.ColorUtilsCompanion(reader.IsEnabledMessageCompanion()), reader.IsEnabledMessageCompanion()));
                } else if ((bMessages_gKt & SignedBytes.MAX_POWER_OF_TWO) == 64) {
                    reader.IsEnabledMessageCompanion(new Header(reader.ColorUtils(reader.IsEnabledMessageCompanion(i3, 63) - 1), reader.IsEnabledMessageCompanion()));
                } else if ((bMessages_gKt & 32) == 32) {
                    int iIsEnabledMessageCompanion2 = reader.IsEnabledMessageCompanion(i3, 31);
                    reader.WakelockPlusApi = iIsEnabledMessageCompanion2;
                    if (iIsEnabledMessageCompanion2 < 0 || iIsEnabledMessageCompanion2 > reader.ColorUtils) {
                        StringBuilder sb2 = new StringBuilder("Invalid dynamic table size update ");
                        sb2.append(reader.WakelockPlusApi);
                        throw new IOException(sb2.toString());
                    }
                    reader.IsEnabledMessage();
                } else if (i3 != 16 && i3 != 0) {
                    reader.ColorUtilsCompanion.add(new Header(reader.ColorUtils(reader.IsEnabledMessageCompanion(i3, 15) - 1), reader.IsEnabledMessageCompanion()));
                } else {
                    reader.ColorUtilsCompanion.add(new Header(Hpack.ColorUtilsCompanion(reader.IsEnabledMessageCompanion()), reader.IsEnabledMessageCompanion()));
                }
            }
            Hpack.Reader reader2 = this.ColorUtils;
            ArrayList arrayList = new ArrayList(reader2.ColorUtilsCompanion);
            reader2.ColorUtilsCompanion.clear();
            return arrayList;
        }

        private void IsEnabledMessage(FrameReader.Handler handler, int i) throws IOException {
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0();
            handler.ColorUtils(i, iWakelockPlusApiCompanionExternalSyntheticLambda0 & Integer.MAX_VALUE, (this.IsEnabledMessage.Messages_gKt() & 255) + 1, (Integer.MIN_VALUE & iWakelockPlusApiCompanionExternalSyntheticLambda0) != 0);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.IsEnabledMessage.close();
        }
    }

    static final class Writer implements FrameWriter {
        private final boolean ColorUtils;
        private boolean ColorUtilsCompanion;
        private int FlutterError;
        private final Hpack.Writer IsEnabledMessage;
        private final Buffer IsEnabledMessageCompanion;
        private final BufferedSink WakelockPlusApi;

        Writer(BufferedSink bufferedSink, boolean z) {
            this.WakelockPlusApi = bufferedSink;
            this.ColorUtils = z;
            Buffer buffer = new Buffer();
            this.IsEnabledMessageCompanion = buffer;
            this.IsEnabledMessage = new Hpack.Writer(buffer);
            this.FlutterError = 16384;
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtils() throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                this.WakelockPlusApi.flush();
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtilsCompanion(Settings settings) throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                int i = this.FlutterError;
                if ((settings.ColorUtils & 32) != 0) {
                    i = settings.IsEnabledMessage[5];
                }
                this.FlutterError = i;
                IsEnabledMessageCompanion(0, 0, (byte) 4, (byte) 1);
                this.WakelockPlusApi.flush();
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtilsCompanion() throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                if (this.ColorUtils) {
                    if (Http2.ColorUtilsCompanion.isLoggable(Level.FINE)) {
                        Http2.ColorUtilsCompanion.fine(String.format(">> CONNECTION %s", Http2.FlutterError.FlutterError()));
                    }
                    this.WakelockPlusApi.ColorUtils(Http2.FlutterError.WakelockPlusApiCompanion());
                    this.WakelockPlusApi.flush();
                }
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtils(boolean z, boolean z2, int i, int i2, List<Header> list) throws IOException {
            synchronized (this) {
                if (z2) {
                    throw new UnsupportedOperationException();
                }
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                ColorUtils(z, i, list);
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtilsCompanion(boolean z, int i, List<Header> list) throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                ColorUtils(z, i, list);
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtils(int i, List<Header> list) throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                ColorUtils(false, i, list);
            }
        }

        private void ColorUtils(boolean z, int i, List<Header> list) throws IOException {
            if (this.ColorUtilsCompanion) {
                throw new IOException("closed");
            }
            this.IsEnabledMessage.ColorUtils(list);
            long j = this.IsEnabledMessageCompanion.size;
            int iMin = (int) Math.min(this.FlutterError, j);
            long j2 = iMin;
            byte b = j == j2 ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            IsEnabledMessageCompanion(i, iMin, (byte) 1, b);
            this.WakelockPlusApi.write(this.IsEnabledMessageCompanion, j2);
            if (j > j2) {
                IsEnabledMessage(i, j - j2);
            }
        }

        private void IsEnabledMessage(int i, long j) throws IOException {
            while (j > 0) {
                int iMin = (int) Math.min(this.FlutterError, j);
                long j2 = iMin;
                j -= j2;
                IsEnabledMessageCompanion(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
                this.WakelockPlusApi.write(this.IsEnabledMessageCompanion, j2);
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void FlutterError(int i, ErrorCode errorCode) throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                if (errorCode._CREATION == -1) {
                    throw new IllegalArgumentException();
                }
                IsEnabledMessageCompanion(i, 4, (byte) 3, (byte) 0);
                this.WakelockPlusApi.ToggleMessageCompanion(errorCode._CREATION);
                this.WakelockPlusApi.flush();
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void IsEnabledMessageCompanion(Settings settings) throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                int i = 0;
                IsEnabledMessageCompanion(0, Integer.bitCount(settings.ColorUtils) * 6, (byte) 4, (byte) 0);
                while (i < 10) {
                    if (((1 << i) & settings.ColorUtils) != 0) {
                        this.WakelockPlusApi.WakelockPlusApiCompanion(i == 4 ? 3 : i == 7 ? 4 : i);
                        this.WakelockPlusApi.ToggleMessageCompanion(settings.IsEnabledMessage[i]);
                    }
                    i++;
                }
                this.WakelockPlusApi.flush();
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void IsEnabledMessage(boolean z, int i, int i2) throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                IsEnabledMessageCompanion(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
                this.WakelockPlusApi.ToggleMessageCompanion(i);
                this.WakelockPlusApi.ToggleMessageCompanion(i2);
                this.WakelockPlusApi.flush();
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void IsEnabledMessage(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                if (errorCode._CREATION == -1) {
                    throw Http2.ColorUtils("errorCode.httpCode == -1", new Object[0]);
                }
                IsEnabledMessageCompanion(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.WakelockPlusApi.ToggleMessageCompanion(i);
                this.WakelockPlusApi.ToggleMessageCompanion(errorCode._CREATION);
                if (bArr.length > 0) {
                    this.WakelockPlusApi.ColorUtils(bArr);
                }
                this.WakelockPlusApi.flush();
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtils(int i, long j) throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                if (j == 0 || j > 2147483647L) {
                    throw Http2.ColorUtils("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", new Object[]{Long.valueOf(j)});
                }
                IsEnabledMessageCompanion(i, 4, (byte) 8, (byte) 0);
                this.WakelockPlusApi.ToggleMessageCompanion((int) j);
                this.WakelockPlusApi.flush();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            synchronized (this) {
                this.ColorUtilsCompanion = true;
                this.WakelockPlusApi.close();
            }
        }

        private void IsEnabledMessageCompanion(int i, int i2, byte b, byte b2) throws IOException {
            if (Http2.ColorUtilsCompanion.isLoggable(Level.FINE)) {
                Http2.ColorUtilsCompanion.fine(FrameLogger.FlutterError(false, i, i2, b, b2));
            }
            int i3 = this.FlutterError;
            if (i2 > i3) {
                throw Http2.ColorUtils("FRAME_SIZE_ERROR length > %d: %d", new Object[]{Integer.valueOf(i3), Integer.valueOf(i2)});
            }
            if ((Integer.MIN_VALUE & i) != 0) {
                throw Http2.ColorUtils("reserved bit set: %s", new Object[]{Integer.valueOf(i)});
            }
            Http2.FlutterError(this.WakelockPlusApi, i2);
            this.WakelockPlusApi.FlutterError(b & 255);
            this.WakelockPlusApi.FlutterError(b2 & 255);
            this.WakelockPlusApi.ToggleMessageCompanion(i & Integer.MAX_VALUE);
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final void IsEnabledMessage(boolean z, int i, Buffer buffer, int i2) throws IOException {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    throw new IOException("closed");
                }
                IsEnabledMessageCompanion(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
                if (i2 > 0) {
                    this.WakelockPlusApi.write(buffer, i2);
                }
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameWriter
        public final int IsEnabledMessageCompanion() {
            return this.FlutterError;
        }
    }

    static final class ContinuationSource implements Source {
        int ColorUtils;
        short ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        byte IsEnabledMessageCompanion;
        private final BufferedSource ToggleMessage;

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }

        public ContinuationSource(BufferedSource bufferedSource) {
            this.ToggleMessage = bufferedSource;
        }

        @Override // okio.Source
        public final long read(Buffer buffer, long j) throws IOException {
            int i;
            int iWakelockPlusApiCompanionExternalSyntheticLambda0;
            do {
                int i2 = this.IsEnabledMessage;
                if (i2 == 0) {
                    this.ToggleMessage.WakelockPlusApiCompanion(this.ColorUtilsCompanion);
                    this.ColorUtilsCompanion = (short) 0;
                    if ((this.IsEnabledMessageCompanion & 4) != 0) {
                        return -1L;
                    }
                    i = this.FlutterError;
                    int iIsEnabledMessageCompanion = Http2.IsEnabledMessageCompanion(this.ToggleMessage);
                    this.IsEnabledMessage = iIsEnabledMessageCompanion;
                    this.ColorUtils = iIsEnabledMessageCompanion;
                    byte bMessages_gKt = (byte) (this.ToggleMessage.Messages_gKt() & 255);
                    this.IsEnabledMessageCompanion = (byte) (this.ToggleMessage.Messages_gKt() & 255);
                    if (Http2.ColorUtilsCompanion.isLoggable(Level.FINE)) {
                        Http2.ColorUtilsCompanion.fine(FrameLogger.FlutterError(true, this.FlutterError, this.ColorUtils, bMessages_gKt, this.IsEnabledMessageCompanion));
                    }
                    iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.ToggleMessage.WakelockPlusApiCompanionExternalSyntheticLambda0() & Integer.MAX_VALUE;
                    this.FlutterError = iWakelockPlusApiCompanionExternalSyntheticLambda0;
                    if (bMessages_gKt != 9) {
                        throw Http2.IsEnabledMessageCompanion("%s != TYPE_CONTINUATION", new Object[]{Byte.valueOf(bMessages_gKt)});
                    }
                } else {
                    long j2 = this.ToggleMessage.read(buffer, Math.min(j, i2));
                    if (j2 == -1) {
                        return -1L;
                    }
                    this.IsEnabledMessage -= (int) j2;
                    return j2;
                }
            } while (iWakelockPlusApiCompanionExternalSyntheticLambda0 == i);
            throw Http2.IsEnabledMessageCompanion("TYPE_CONTINUATION streamId changed", new Object[0]);
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: timeout */
        public final Timeout getIsEnabledMessageCompanion() {
            return this.ToggleMessage.getIsEnabledMessageCompanion();
        }
    }

    static final class FrameLogger {
        private static final String[] FlutterError = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        private static final String[] IsEnabledMessageCompanion = new String[64];
        private static final String[] ColorUtilsCompanion = new String[256];

        FrameLogger() {
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        static java.lang.String FlutterError(boolean r9, int r10, int r11, byte r12, byte r13) {
            /*
                java.lang.String[] r0 = io.grpc.okhttp.internal.framed.Http2.FrameLogger.FlutterError
                int r1 = r0.length
                r2 = 0
                r3 = 1
                if (r12 >= r1) goto La
                r0 = r0[r12]
                goto L18
            La:
                java.lang.Byte r0 = java.lang.Byte.valueOf(r12)
                java.lang.Object[] r1 = new java.lang.Object[r3]
                r1[r2] = r0
                java.lang.String r0 = "0x%02x"
                java.lang.String r0 = java.lang.String.format(r0, r1)
            L18:
                r1 = 5
                r4 = 3
                r5 = 2
                r6 = 4
                if (r13 != 0) goto L21
                java.lang.String r12 = ""
                goto L6b
            L21:
                if (r12 == r5) goto L67
                if (r12 == r4) goto L67
                if (r12 == r6) goto L5d
                r7 = 6
                if (r12 == r7) goto L5d
                r7 = 7
                if (r12 == r7) goto L67
                r7 = 8
                if (r12 == r7) goto L67
                java.lang.String[] r7 = io.grpc.okhttp.internal.framed.Http2.FrameLogger.IsEnabledMessageCompanion
                int r8 = r7.length
                if (r13 >= r8) goto L39
                r7 = r7[r13]
                goto L3d
            L39:
                java.lang.String[] r7 = io.grpc.okhttp.internal.framed.Http2.FrameLogger.ColorUtilsCompanion
                r7 = r7[r13]
            L3d:
                if (r12 != r1) goto L4c
                r8 = r13 & 4
                if (r8 == 0) goto L4c
                java.lang.String r12 = "HEADERS"
                java.lang.String r13 = "PUSH_PROMISE"
                java.lang.String r12 = r7.replace(r12, r13)
                goto L6b
            L4c:
                if (r12 != 0) goto L5b
                r12 = r13 & 32
                if (r12 == 0) goto L5b
                java.lang.String r12 = "PRIORITY"
                java.lang.String r13 = "COMPRESSED"
                java.lang.String r12 = r7.replace(r12, r13)
                goto L6b
            L5b:
                r12 = r7
                goto L6b
            L5d:
                if (r13 != r3) goto L62
                java.lang.String r12 = "ACK"
                goto L6b
            L62:
                java.lang.String[] r12 = io.grpc.okhttp.internal.framed.Http2.FrameLogger.ColorUtilsCompanion
                r12 = r12[r13]
                goto L6b
            L67:
                java.lang.String[] r12 = io.grpc.okhttp.internal.framed.Http2.FrameLogger.ColorUtilsCompanion
                r12 = r12[r13]
            L6b:
                java.util.Locale r13 = java.util.Locale.US
                java.lang.Object[] r1 = new java.lang.Object[r1]
                if (r9 == 0) goto L74
                java.lang.String r9 = "<<"
                goto L76
            L74:
                java.lang.String r9 = ">>"
            L76:
                r1[r2] = r9
                java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
                r1[r3] = r9
                java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
                r1[r5] = r9
                r1[r4] = r0
                r1[r6] = r12
                java.lang.String r9 = "%s 0x%08x %5d %-13s %s"
                java.lang.String r9 = java.lang.String.format(r13, r9, r1)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.internal.framed.Http2.FrameLogger.FlutterError(boolean, int, int, byte, byte):java.lang.String");
        }

        static {
            int i = 0;
            int i2 = 0;
            while (true) {
                String[] strArr = ColorUtilsCompanion;
                if (i2 >= strArr.length) {
                    break;
                }
                strArr[i2] = String.format("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
                i2++;
            }
            String[] strArr2 = IsEnabledMessageCompanion;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            int i3 = iArr[0];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr2[i3]);
            sb.append("|PADDED");
            strArr2[i3 | 8] = sb.toString();
            strArr2[4] = "END_HEADERS";
            strArr2[32] = "PRIORITY";
            strArr2[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i4 = 0; i4 < 3; i4++) {
                int i5 = iArr2[i4];
                int i6 = iArr[0];
                String[] strArr3 = IsEnabledMessageCompanion;
                int i7 = i6 | i5;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strArr3[i6]);
                sb2.append('|');
                sb2.append(strArr3[i5]);
                strArr3[i7] = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strArr3[i6]);
                sb3.append('|');
                sb3.append(strArr3[i5]);
                sb3.append("|PADDED");
                strArr3[i7 | 8] = sb3.toString();
            }
            while (true) {
                String[] strArr4 = IsEnabledMessageCompanion;
                if (i >= strArr4.length) {
                    return;
                }
                if (strArr4[i] == null) {
                    strArr4[i] = ColorUtilsCompanion[i];
                }
                i++;
            }
        }
    }

    static /* synthetic */ IOException IsEnabledMessageCompanion(String str, Object[] objArr) throws IOException {
        throw new IOException(String.format(Locale.US, str, objArr));
    }

    static /* synthetic */ int IsEnabledMessageCompanion(BufferedSource bufferedSource) throws IOException {
        return (bufferedSource.Messages_gKt() & 255) | ((bufferedSource.Messages_gKt() & 255) << 16) | ((bufferedSource.Messages_gKt() & 255) << 8);
    }

    static /* synthetic */ int IsEnabledMessage(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw new IOException(String.format(Locale.US, "PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i)));
    }

    static /* synthetic */ IllegalArgumentException ColorUtils(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(Locale.US, str, objArr));
    }

    static /* synthetic */ void FlutterError(BufferedSink bufferedSink, int i) throws IOException {
        bufferedSink.FlutterError((i >>> 16) & 255);
        bufferedSink.FlutterError((i >>> 8) & 255);
        bufferedSink.FlutterError(i & 255);
    }
}
