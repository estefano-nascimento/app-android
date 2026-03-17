package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import io.grpc.internal.SerializingExecutor;
import io.grpc.okhttp.ExceptionHandlingFrameWriter;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.FrameWriter;
import io.grpc.okhttp.internal.framed.Settings;
import io.perfmark.Link;
import io.perfmark.PerfMark;
import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: loaded from: classes5.dex */
final class AsyncSink implements Sink {
    private boolean ColorUtilsCompanion;
    private int IsEnabledMessage;

    @Nullable
    private Sink ToggleMessage;
    private final SerializingExecutor ToggleMessageCompanion;
    private final ExceptionHandlingFrameWriter.TransportExceptionHandler WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;

    @Nullable
    private Socket WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Object Messages_gKt = new Object();
    private final Buffer FlutterError = new Buffer();
    private boolean WakelockPlusApiCompanioncodec2 = false;
    private boolean IsEnabledMessageCompanion = false;
    private boolean ColorUtils = false;
    private final int WakelockPlusApi = 10000;

    static /* synthetic */ boolean FlutterError(AsyncSink asyncSink) {
        asyncSink.WakelockPlusApiCompanioncodec2 = false;
        return false;
    }

    static /* synthetic */ int IsEnabledMessageCompanion(AsyncSink asyncSink, int i) {
        int i2 = asyncSink.WakelockPlusApiCompanion - i;
        asyncSink.WakelockPlusApiCompanion = i2;
        return i2;
    }

    static /* synthetic */ boolean ToggleMessage(AsyncSink asyncSink) {
        asyncSink.IsEnabledMessageCompanion = false;
        return false;
    }

    static /* synthetic */ int WakelockPlusApi(AsyncSink asyncSink) {
        int i = asyncSink.IsEnabledMessage;
        asyncSink.IsEnabledMessage = i + 1;
        return i;
    }

    private AsyncSink(SerializingExecutor serializingExecutor, ExceptionHandlingFrameWriter.TransportExceptionHandler transportExceptionHandler, int i) {
        this.ToggleMessageCompanion = (SerializingExecutor) Preconditions.checkNotNull(serializingExecutor, "executor");
        this.WakelockPlusApiCodec = (ExceptionHandlingFrameWriter.TransportExceptionHandler) Preconditions.checkNotNull(transportExceptionHandler, "exceptionHandler");
    }

    static AsyncSink FlutterError(SerializingExecutor serializingExecutor, ExceptionHandlingFrameWriter.TransportExceptionHandler transportExceptionHandler) {
        return new AsyncSink(serializingExecutor, transportExceptionHandler, 10000);
    }

    final void ColorUtilsCompanion(Sink sink, Socket socket) {
        Preconditions.checkState(this.ToggleMessage == null, "AsyncSink's becomeConnected should only be called once.");
        this.ToggleMessage = (Sink) Preconditions.checkNotNull(sink, "sink");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (Socket) Preconditions.checkNotNull(socket, "socket");
    }

    @Override // okio.Sink
    public final void write(Buffer buffer, long j) throws IOException {
        Preconditions.checkNotNull(buffer, "source");
        if (this.ColorUtils) {
            throw new IOException("closed");
        }
        PerfMark.ToggleMessageCompanion();
        try {
            synchronized (this.Messages_gKt) {
                this.FlutterError.write(buffer, j);
                int i = this.WakelockPlusApiCompanion + this.IsEnabledMessage;
                this.WakelockPlusApiCompanion = i;
                boolean z = false;
                this.IsEnabledMessage = 0;
                if (this.ColorUtilsCompanion || i <= this.WakelockPlusApi) {
                    if (!this.WakelockPlusApiCompanioncodec2 && !this.IsEnabledMessageCompanion && this.FlutterError.FlutterError() > 0) {
                        this.WakelockPlusApiCompanioncodec2 = true;
                    }
                }
                this.ColorUtilsCompanion = true;
                z = true;
                if (!z) {
                    this.ToggleMessageCompanion.execute(new WriteRunnable() { // from class: io.grpc.okhttp.AsyncSink.1
                        final Link ColorUtilsCompanion = PerfMark.ToggleMessage();

                        @Override // io.grpc.okhttp.AsyncSink.WriteRunnable
                        public final void ColorUtils() throws IOException {
                            int i2;
                            PerfMark.ToggleMessageCompanion();
                            PerfMark.FlutterError();
                            Buffer buffer2 = new Buffer();
                            try {
                                synchronized (AsyncSink.this.Messages_gKt) {
                                    buffer2.write(AsyncSink.this.FlutterError, AsyncSink.this.FlutterError.FlutterError());
                                    AsyncSink.FlutterError(AsyncSink.this);
                                    i2 = AsyncSink.this.WakelockPlusApiCompanion;
                                }
                                AsyncSink.this.ToggleMessage.write(buffer2, buffer2.size);
                                synchronized (AsyncSink.this.Messages_gKt) {
                                    AsyncSink.IsEnabledMessageCompanion(AsyncSink.this, i2);
                                }
                            } finally {
                                PerfMark.WakelockPlusApiCompanion();
                            }
                        }
                    });
                    return;
                }
                try {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.close();
                } catch (IOException e) {
                    this.WakelockPlusApiCodec.ColorUtilsCompanion(e);
                }
            }
        } finally {
            PerfMark.WakelockPlusApiCompanion();
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        if (this.ColorUtils) {
            throw new IOException("closed");
        }
        PerfMark.ToggleMessageCompanion();
        try {
            synchronized (this.Messages_gKt) {
                if (this.IsEnabledMessageCompanion) {
                    return;
                }
                this.IsEnabledMessageCompanion = true;
                this.ToggleMessageCompanion.execute(new WriteRunnable() { // from class: io.grpc.okhttp.AsyncSink.2
                    final Link ColorUtils = PerfMark.ToggleMessage();

                    @Override // io.grpc.okhttp.AsyncSink.WriteRunnable
                    public final void ColorUtils() throws IOException {
                        PerfMark.ToggleMessageCompanion();
                        PerfMark.FlutterError();
                        Buffer buffer = new Buffer();
                        try {
                            synchronized (AsyncSink.this.Messages_gKt) {
                                buffer.write(AsyncSink.this.FlutterError, AsyncSink.this.FlutterError.size);
                                AsyncSink.ToggleMessage(AsyncSink.this);
                            }
                            AsyncSink.this.ToggleMessage.write(buffer, buffer.size);
                            AsyncSink.this.ToggleMessage.flush();
                        } finally {
                            PerfMark.WakelockPlusApiCompanion();
                        }
                    }
                });
            }
        } finally {
            PerfMark.WakelockPlusApiCompanion();
        }
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: timeout */
    public final Timeout getFlutterError() {
        return Timeout.NONE;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.ColorUtils) {
            return;
        }
        this.ColorUtils = true;
        this.ToggleMessageCompanion.execute(new Runnable() { // from class: io.grpc.okhttp.AsyncSink.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (AsyncSink.this.ToggleMessage != null && AsyncSink.this.FlutterError.size > 0) {
                        AsyncSink.this.ToggleMessage.write(AsyncSink.this.FlutterError, AsyncSink.this.FlutterError.size);
                    }
                } catch (IOException e) {
                    AsyncSink.this.WakelockPlusApiCodec.ColorUtilsCompanion(e);
                }
                AsyncSink.this.FlutterError.close();
                try {
                    if (AsyncSink.this.ToggleMessage != null) {
                        AsyncSink.this.ToggleMessage.close();
                    }
                } catch (IOException e2) {
                    AsyncSink.this.WakelockPlusApiCodec.ColorUtilsCompanion(e2);
                }
                try {
                    if (AsyncSink.this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                        AsyncSink.this.WakelockPlusApiCompanionExternalSyntheticLambda1.close();
                    }
                } catch (IOException e3) {
                    AsyncSink.this.WakelockPlusApiCodec.ColorUtilsCompanion(e3);
                }
            }
        });
    }

    abstract class WriteRunnable implements Runnable {
        public abstract void ColorUtils() throws IOException;

        private WriteRunnable() {
        }

        /* synthetic */ WriteRunnable(AsyncSink asyncSink, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (AsyncSink.this.ToggleMessage == null) {
                    throw new IOException("Unable to perform write due to unavailable sink.");
                }
                ColorUtils();
            } catch (Exception e) {
                AsyncSink.this.WakelockPlusApiCodec.ColorUtilsCompanion(e);
            }
        }
    }

    class LimitControlFramesWriter extends ForwardingFrameWriter {
        public LimitControlFramesWriter(FrameWriter frameWriter) {
            super(frameWriter);
        }

        @Override // io.grpc.okhttp.ForwardingFrameWriter, io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtilsCompanion(Settings settings) throws IOException {
            AsyncSink.WakelockPlusApi(AsyncSink.this);
            super.ColorUtilsCompanion(settings);
        }

        @Override // io.grpc.okhttp.ForwardingFrameWriter, io.grpc.okhttp.internal.framed.FrameWriter
        public final void FlutterError(int i, ErrorCode errorCode) throws IOException {
            AsyncSink.WakelockPlusApi(AsyncSink.this);
            super.FlutterError(i, errorCode);
        }

        @Override // io.grpc.okhttp.ForwardingFrameWriter, io.grpc.okhttp.internal.framed.FrameWriter
        public final void IsEnabledMessage(boolean z, int i, int i2) throws IOException {
            if (z) {
                AsyncSink.WakelockPlusApi(AsyncSink.this);
            }
            super.IsEnabledMessage(z, i, i2);
        }
    }
}
