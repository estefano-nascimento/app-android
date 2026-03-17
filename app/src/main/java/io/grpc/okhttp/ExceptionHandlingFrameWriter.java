package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import io.flutter.embedding.android.KeyboardMap;
import io.grpc.okhttp.OkHttpFrameLogger;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.FrameWriter;
import io.grpc.okhttp.internal.framed.Header;
import io.grpc.okhttp.internal.framed.Settings;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
final class ExceptionHandlingFrameWriter implements FrameWriter {
    private static final Logger ColorUtilsCompanion = Logger.getLogger(OkHttpClientTransport.class.getName());
    private final OkHttpFrameLogger ColorUtils = new OkHttpFrameLogger(Level.FINE, (Class<?>) OkHttpClientTransport.class);
    final FrameWriter FlutterError;
    final TransportExceptionHandler IsEnabledMessageCompanion;

    interface TransportExceptionHandler {
        void ColorUtilsCompanion(Throwable th);
    }

    ExceptionHandlingFrameWriter(TransportExceptionHandler transportExceptionHandler, FrameWriter frameWriter) {
        this.IsEnabledMessageCompanion = (TransportExceptionHandler) Preconditions.checkNotNull(transportExceptionHandler, "transportExceptionHandler");
        this.FlutterError = (FrameWriter) Preconditions.checkNotNull(frameWriter, "frameWriter");
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtilsCompanion() {
        try {
            this.FlutterError.ColorUtilsCompanion();
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtilsCompanion(Settings settings) {
        OkHttpFrameLogger okHttpFrameLogger = this.ColorUtils;
        OkHttpFrameLogger.Direction direction = OkHttpFrameLogger.Direction.OUTBOUND;
        if (okHttpFrameLogger.ColorUtils.isLoggable(okHttpFrameLogger.ColorUtilsCompanion)) {
            Logger logger = okHttpFrameLogger.ColorUtils;
            Level level = okHttpFrameLogger.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(direction);
            sb.append(" SETTINGS: ack=true");
            logger.log(level, sb.toString());
        }
        try {
            this.FlutterError.ColorUtilsCompanion(settings);
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtils() {
        try {
            this.FlutterError.ColorUtils();
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtils(boolean z, boolean z2, int i, int i2, List<Header> list) {
        try {
            this.FlutterError.ColorUtils(z, z2, i, i2, list);
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtilsCompanion(boolean z, int i, List<Header> list) {
        try {
            this.FlutterError.ColorUtilsCompanion(z, i, list);
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtils(int i, List<Header> list) {
        this.ColorUtils.FlutterError(OkHttpFrameLogger.Direction.OUTBOUND, i, list, false);
        try {
            this.FlutterError.ColorUtils(i, list);
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void FlutterError(int i, ErrorCode errorCode) {
        this.ColorUtils.ColorUtils(OkHttpFrameLogger.Direction.OUTBOUND, i, errorCode);
        try {
            this.FlutterError.FlutterError(i, errorCode);
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final int IsEnabledMessageCompanion() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void IsEnabledMessage(boolean z, int i, Buffer buffer, int i2) {
        this.ColorUtils.FlutterError(OkHttpFrameLogger.Direction.OUTBOUND, i, buffer, i2, z);
        try {
            this.FlutterError.IsEnabledMessage(z, i, buffer, i2);
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void IsEnabledMessageCompanion(Settings settings) {
        this.ColorUtils.ColorUtils(OkHttpFrameLogger.Direction.OUTBOUND, settings);
        try {
            this.FlutterError.IsEnabledMessageCompanion(settings);
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void IsEnabledMessage(boolean z, int i, int i2) {
        if (z) {
            this.ColorUtils.IsEnabledMessage(OkHttpFrameLogger.Direction.OUTBOUND, (KeyboardMap.kValueMask & ((long) i2)) | (((long) i) << 32));
        } else {
            this.ColorUtils.ColorUtilsCompanion(OkHttpFrameLogger.Direction.OUTBOUND, (KeyboardMap.kValueMask & ((long) i2)) | (((long) i) << 32));
        }
        try {
            this.FlutterError.IsEnabledMessage(z, i, i2);
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void IsEnabledMessage(int i, ErrorCode errorCode, byte[] bArr) {
        this.ColorUtils.ColorUtilsCompanion(OkHttpFrameLogger.Direction.OUTBOUND, i, errorCode, ByteString.IsEnabledMessage(bArr));
        try {
            this.FlutterError.IsEnabledMessage(i, errorCode, bArr);
            this.FlutterError.ColorUtils();
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public final void ColorUtils(int i, long j) {
        this.ColorUtils.ColorUtilsCompanion(OkHttpFrameLogger.Direction.OUTBOUND, i, j);
        try {
            this.FlutterError.ColorUtils(i, j);
        } catch (IOException e) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Level level;
        try {
            this.FlutterError.close();
        } catch (IOException e) {
            Logger logger = ColorUtilsCompanion;
            if (e.getClass().equals(IOException.class)) {
                level = Level.FINE;
            } else {
                level = Level.INFO;
            }
            logger.log(level, "Failed closing connection", (Throwable) e);
        }
    }
}
