package io.grpc.okhttp;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.InternalChannelz;
import io.grpc.InternalInstrumented;
import io.grpc.InternalLogId;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.InternalServer;
import io.grpc.internal.KeepAliveEnforcer;
import io.grpc.internal.KeepAliveManager;
import io.grpc.internal.LogExceptionRunnable;
import io.grpc.internal.MaxConnectionIdleManager;
import io.grpc.internal.SerializingExecutor;
import io.grpc.internal.ServerListener;
import io.grpc.internal.ServerTransportListener;
import io.grpc.okhttp.AsyncSink;
import io.grpc.okhttp.HandshakerSocketFactory;
import io.grpc.okhttp.OkHttpServerTransport;
import io.grpc.okhttp.OkHttpServerTransport.FrameHandler;
import io.grpc.okhttp.internal.framed.Header;
import io.grpc.okhttp.internal.framed.Settings;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.Okio;

/* JADX INFO: loaded from: classes10.dex */
final class OkHttpServer implements InternalServer {
    private static final Logger FlutterError = Logger.getLogger(OkHttpServer.class.getName());
    private final OkHttpServerTransport.Config ColorUtils;
    private boolean ColorUtilsCompanion;
    private ServerSocket IsEnabledMessage;
    private ServerListener IsEnabledMessageCompanion;

    static final class ListenSocket implements InternalInstrumented<InternalChannelz.SocketStats> {
        private final InternalLogId ColorUtils;
        private final ServerSocket IsEnabledMessage;

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("logId", this.ColorUtils.ColorUtils).add("socket", this.IsEnabledMessage).toString();
        }

        @Override // io.grpc.InternalWithLogId
        public final InternalLogId ColorUtils() {
            return this.ColorUtils;
        }
    }

    public static /* synthetic */ void FlutterError(OkHttpServer okHttpServer) {
        while (true) {
            try {
                try {
                    final OkHttpServerTransport okHttpServerTransport = new OkHttpServerTransport(okHttpServer.ColorUtils, okHttpServer.IsEnabledMessage.accept());
                    okHttpServerTransport.ToggleMessage = (ServerTransportListener) Preconditions.checkNotNull(okHttpServer.IsEnabledMessageCompanion.IsEnabledMessageCompanion(okHttpServerTransport), ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    final SerializingExecutor serializingExecutor = new SerializingExecutor(okHttpServerTransport.ArtificialStackFrames);
                    serializingExecutor.execute(new Runnable() { // from class: io.grpc.okhttp.OkHttpServerTransport$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            final OkHttpServerTransport okHttpServerTransport2 = okHttpServerTransport;
                            SerializingExecutor serializingExecutor2 = serializingExecutor;
                            try {
                                okHttpServerTransport2.IsEnabledMessage.setTcpNoDelay(true);
                                HandshakerSocketFactory.HandshakeResult handshakeResultColorUtilsCompanion = okHttpServerTransport2.ColorUtils.FlutterError.ColorUtilsCompanion(okHttpServerTransport2.IsEnabledMessage, Attributes.FlutterError);
                                Socket socket = handshakeResultColorUtilsCompanion.ColorUtils;
                                okHttpServerTransport2.FlutterError = handshakeResultColorUtilsCompanion.FlutterError;
                                AsyncSink asyncSinkFlutterError = AsyncSink.FlutterError(serializingExecutor2, okHttpServerTransport2);
                                asyncSinkFlutterError.ColorUtilsCompanion(Okio.FlutterError(socket), socket);
                                byte b = 0;
                                ForwardingFrameWriter forwardingFrameWriter = new ForwardingFrameWriter(new AsyncSink.LimitControlFramesWriter(asyncSinkFlutterError, okHttpServerTransport2.ICustomTabsCallbackDefault.ColorUtilsCompanion(Okio.FlutterError(asyncSinkFlutterError), false))) { // from class: io.grpc.okhttp.OkHttpServerTransport.1
                                    @Override // io.grpc.okhttp.ForwardingFrameWriter, io.grpc.okhttp.internal.framed.FrameWriter
                                    public final void ColorUtilsCompanion(boolean z, int i, List<Header> list) throws IOException {
                                        KeepAliveEnforcer keepAliveEnforcer = OkHttpServerTransport.this.IPostMessageService;
                                        keepAliveEnforcer.ColorUtils = keepAliveEnforcer.ColorUtilsCompanion;
                                        keepAliveEnforcer.Messages_gKt = 0;
                                        super.ColorUtilsCompanion(z, i, list);
                                    }

                                    @Override // io.grpc.okhttp.ForwardingFrameWriter, io.grpc.okhttp.internal.framed.FrameWriter
                                    public final void ColorUtils(int i, List<Header> list) throws IOException {
                                        KeepAliveEnforcer keepAliveEnforcer = OkHttpServerTransport.this.IPostMessageService;
                                        keepAliveEnforcer.ColorUtils = keepAliveEnforcer.ColorUtilsCompanion;
                                        keepAliveEnforcer.Messages_gKt = 0;
                                        super.ColorUtils(i, list);
                                    }

                                    @Override // io.grpc.okhttp.ForwardingFrameWriter, io.grpc.okhttp.internal.framed.FrameWriter
                                    public final void IsEnabledMessage(boolean z, int i, Buffer buffer, int i2) throws IOException {
                                        KeepAliveEnforcer keepAliveEnforcer = OkHttpServerTransport.this.IPostMessageService;
                                        keepAliveEnforcer.ColorUtils = keepAliveEnforcer.ColorUtilsCompanion;
                                        keepAliveEnforcer.Messages_gKt = 0;
                                        super.IsEnabledMessage(z, i, buffer, i2);
                                    }
                                };
                                synchronized (okHttpServerTransport2.WakelockPlusApiCompanion) {
                                    okHttpServerTransport2.WakelockPlusApiCompanionExternalSyntheticLambda0 = handshakeResultColorUtilsCompanion.IsEnabledMessageCompanion;
                                    ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = new ExceptionHandlingFrameWriter(okHttpServerTransport2, forwardingFrameWriter);
                                    okHttpServerTransport2.ColorUtilsCompanion = exceptionHandlingFrameWriter;
                                    okHttpServerTransport2.WakelockPlusApiCodec = new OutboundFlowController(okHttpServerTransport2, exceptionHandlingFrameWriter);
                                    ExceptionHandlingFrameWriter exceptionHandlingFrameWriter2 = okHttpServerTransport2.ColorUtilsCompanion;
                                    try {
                                        exceptionHandlingFrameWriter2.FlutterError.ColorUtilsCompanion();
                                    } catch (IOException e) {
                                        exceptionHandlingFrameWriter2.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                                    }
                                    Settings settings = new Settings();
                                    OkHttpSettingsUtil.ColorUtilsCompanion(settings, 7, okHttpServerTransport2.ColorUtils.ColorUtilsCompanion);
                                    OkHttpSettingsUtil.ColorUtilsCompanion(settings, 6, okHttpServerTransport2.ColorUtils.WakelockPlusApi);
                                    okHttpServerTransport2.ColorUtilsCompanion.IsEnabledMessageCompanion(settings);
                                    if (okHttpServerTransport2.ColorUtils.ColorUtilsCompanion > 65535) {
                                        okHttpServerTransport2.ColorUtilsCompanion.ColorUtils(0, okHttpServerTransport2.ColorUtils.ColorUtilsCompanion - 65535);
                                    }
                                    ExceptionHandlingFrameWriter exceptionHandlingFrameWriter3 = okHttpServerTransport2.ColorUtilsCompanion;
                                    try {
                                        exceptionHandlingFrameWriter3.FlutterError.ColorUtils();
                                    } catch (IOException e2) {
                                        exceptionHandlingFrameWriter3.IsEnabledMessageCompanion.ColorUtilsCompanion(e2);
                                    }
                                }
                                if (okHttpServerTransport2.ColorUtils.IsEnabledMessage != Long.MAX_VALUE) {
                                    KeepAliveManager keepAliveManager = new KeepAliveManager(new OkHttpServerTransport.KeepAlivePinger(okHttpServerTransport2, b), okHttpServerTransport2.WakelockPlusApiCompanionExternalSyntheticLambda1, okHttpServerTransport2.ColorUtils.IsEnabledMessage, okHttpServerTransport2.ColorUtils.IsEnabledMessageCompanion, true);
                                    okHttpServerTransport2.ToggleMessageCompanion = keepAliveManager;
                                    keepAliveManager.IsEnabledMessage();
                                }
                                if (okHttpServerTransport2.ColorUtils.Messages_gKt != Long.MAX_VALUE) {
                                    MaxConnectionIdleManager maxConnectionIdleManager = new MaxConnectionIdleManager(okHttpServerTransport2.ColorUtils.Messages_gKt);
                                    okHttpServerTransport2.WakelockPlusApiCompanioncodec2 = maxConnectionIdleManager;
                                    Runnable runnable = new Runnable() { // from class: io.grpc.okhttp.OkHttpServerTransport$$ExternalSyntheticLambda3
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            okHttpServerTransport2.Q_();
                                        }
                                    };
                                    ScheduledExecutorService scheduledExecutorService = okHttpServerTransport2.WakelockPlusApiCompanionExternalSyntheticLambda1;
                                    maxConnectionIdleManager.IsEnabledMessageCompanion = scheduledExecutorService;
                                    maxConnectionIdleManager.ColorUtilsCompanion = maxConnectionIdleManager.ToggleMessage.ColorUtilsCompanion() + maxConnectionIdleManager.IsEnabledMessage;
                                    LogExceptionRunnable logExceptionRunnable = new LogExceptionRunnable(new Runnable() { // from class: io.grpc.internal.MaxConnectionIdleManager.2
                                        final /* synthetic */ ScheduledExecutorService IsEnabledMessage;
                                        final /* synthetic */ Runnable IsEnabledMessageCompanion;

                                        public AnonymousClass2(ScheduledExecutorService scheduledExecutorService2, Runnable runnable2) {
                                            scheduledExecutorService = scheduledExecutorService2;
                                            runnable = runnable2;
                                        }

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (MaxConnectionIdleManager.this.ColorUtils) {
                                                if (MaxConnectionIdleManager.this.FlutterError) {
                                                    return;
                                                }
                                                MaxConnectionIdleManager maxConnectionIdleManager2 = MaxConnectionIdleManager.this;
                                                maxConnectionIdleManager2.Messages_gKt = scheduledExecutorService.schedule(maxConnectionIdleManager2.WakelockPlusApi, MaxConnectionIdleManager.this.ColorUtilsCompanion - MaxConnectionIdleManager.this.ToggleMessage.ColorUtilsCompanion(), TimeUnit.NANOSECONDS);
                                                MaxConnectionIdleManager.FlutterError(MaxConnectionIdleManager.this);
                                                return;
                                            }
                                            runnable.run();
                                            MaxConnectionIdleManager.this.Messages_gKt = null;
                                        }
                                    });
                                    maxConnectionIdleManager.WakelockPlusApi = logExceptionRunnable;
                                    maxConnectionIdleManager.Messages_gKt = scheduledExecutorService2.schedule(logExceptionRunnable, maxConnectionIdleManager.IsEnabledMessage, TimeUnit.NANOSECONDS);
                                }
                                if (okHttpServerTransport2.ColorUtils.ToggleMessage != Long.MAX_VALUE) {
                                    okHttpServerTransport2.Messages_gKt = okHttpServerTransport2.WakelockPlusApiCompanionExternalSyntheticLambda1.schedule(new LogExceptionRunnable(new Runnable() { // from class: io.grpc.okhttp.OkHttpServerTransport$$ExternalSyntheticLambda4
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            OkHttpServerTransport okHttpServerTransport3 = okHttpServerTransport2;
                                            okHttpServerTransport3.ColorUtils(Long.valueOf(okHttpServerTransport3.ColorUtils.ColorUtils));
                                        }
                                    }), (long) (((Math.random() * 0.2d) + 0.9d) * okHttpServerTransport2.ColorUtils.ToggleMessage), TimeUnit.NANOSECONDS);
                                }
                                okHttpServerTransport2.ArtificialStackFrames.execute(okHttpServerTransport2.new FrameHandler(okHttpServerTransport2.ICustomTabsCallbackDefault.FlutterError(Okio.IsEnabledMessage(Okio.ColorUtilsCompanion(socket)), false)));
                            } catch (IOException | Error | RuntimeException e3) {
                                synchronized (okHttpServerTransport2.WakelockPlusApiCompanion) {
                                    if (!okHttpServerTransport2.WakelockPlusApi) {
                                        OkHttpServerTransport.IsEnabledMessageCompanion.log(Level.INFO, "Socket failed to handshake", e3);
                                    }
                                }
                                GrpcUtil.IsEnabledMessageCompanion(okHttpServerTransport2.IsEnabledMessage);
                                okHttpServerTransport2.CoroutineDebuggingKt();
                            }
                        }
                    });
                } catch (IOException e) {
                    if (!okHttpServer.ColorUtilsCompanion) {
                        throw e;
                    }
                    okHttpServer.IsEnabledMessageCompanion.ColorUtils();
                    return;
                }
            } catch (Throwable th) {
                FlutterError.log(Level.SEVERE, "Accept loop failed", th);
                okHttpServer.IsEnabledMessageCompanion.ColorUtils();
                return;
            }
        }
    }
}
