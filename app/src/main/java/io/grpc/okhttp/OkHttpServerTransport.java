package io.grpc.okhttp;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.google.android.gms.wallet.WalletConstants;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import com.qualtrics.digital.RequestInterceptor;
import io.flutter.embedding.android.KeyboardMap;
import io.grpc.Attributes;
import io.grpc.InternalChannelz;
import io.grpc.InternalLogId;
import io.grpc.InternalStatus;
import io.grpc.Metadata;
import io.grpc.ServerStreamTracer;
import io.grpc.Status;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.KeepAliveEnforcer;
import io.grpc.internal.KeepAliveManager;
import io.grpc.internal.MaxConnectionIdleManager;
import io.grpc.internal.ObjectPool;
import io.grpc.internal.ServerTransport;
import io.grpc.internal.ServerTransportListener;
import io.grpc.internal.StatsTraceContext;
import io.grpc.internal.TransportTracer;
import io.grpc.okhttp.ExceptionHandlingFrameWriter;
import io.grpc.okhttp.OkHttpFrameLogger;
import io.grpc.okhttp.OkHttpServerStream;
import io.grpc.okhttp.OkHttpServerTransport;
import io.grpc.okhttp.OutboundFlowController;
import io.grpc.okhttp.OutboundFlowController.StreamState;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.FrameReader;
import io.grpc.okhttp.internal.framed.FrameWriter;
import io.grpc.okhttp.internal.framed.Http2;
import io.grpc.okhttp.internal.framed.Settings;
import io.grpc.okhttp.internal.framed.Variant;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Header;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Platform;

/* JADX INFO: loaded from: classes10.dex */
final class OkHttpServerTransport implements ServerTransport, ExceptionHandlingFrameWriter.TransportExceptionHandler, OutboundFlowController.Transport {
    Executor ArtificialStackFrames;
    final Config ColorUtils;
    ExceptionHandlingFrameWriter ColorUtilsCompanion;
    Attributes FlutterError;
    private boolean ICustomTabsServiceStubProxy;
    private ScheduledFuture<?> IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackStub;
    private Status IEngagementSignalsCallback_Parcel;
    private final KeepAliveEnforcer IPostMessageService;
    private int IPostMessageServiceDefault;
    private final InternalLogId IPostMessageServiceStub;
    private ScheduledFuture<?> IPostMessageServiceStubProxy;
    private final TransportTracer IPostMessageService_Parcel;
    final Socket IsEnabledMessage;
    ScheduledFuture<?> Messages_gKt;
    ServerTransportListener ToggleMessage;
    KeepAliveManager ToggleMessageCompanion;
    boolean WakelockPlusApi;
    OutboundFlowController WakelockPlusApiCodec;
    InternalChannelz.Security WakelockPlusApiCompanionExternalSyntheticLambda0;
    ScheduledExecutorService WakelockPlusApiCompanionExternalSyntheticLambda1;
    MaxConnectionIdleManager WakelockPlusApiCompanioncodec2;
    static final Logger IsEnabledMessageCompanion = Logger.getLogger(OkHttpServerTransport.class.getName());
    private static final ByteString ICustomTabsService = ByteString.ColorUtilsCompanion(Header.TARGET_METHOD_UTF8);
    private static final ByteString ICustomTabsCallback = ByteString.ColorUtilsCompanion("CONNECT");
    private static final ByteString ICustomTabsCallbackStubProxy = ByteString.ColorUtilsCompanion("POST");
    private static final ByteString ICustomTabsServiceStub = ByteString.ColorUtilsCompanion(Header.TARGET_SCHEME_UTF8);
    private static final ByteString ICustomTabsCallbackStub = ByteString.ColorUtilsCompanion(Header.TARGET_PATH_UTF8);
    private static final ByteString _BOUNDARY = ByteString.ColorUtilsCompanion(Header.TARGET_AUTHORITY_UTF8);
    private static final ByteString _CREATION = ByteString.ColorUtilsCompanion("connection");
    private static final ByteString ICustomTabsServiceDefault = ByteString.ColorUtilsCompanion(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
    private static final ByteString ICustomTabsService_Parcel = ByteString.ColorUtilsCompanion("te");
    private static final ByteString IEngagementSignalsCallbackDefault = ByteString.ColorUtilsCompanion("trailers");
    private static final ByteString ICustomTabsCallback_Parcel = ByteString.ColorUtilsCompanion(RequestInterceptor.CONTENT_TYPE);
    private static final ByteString CoroutineDebuggingKt = ByteString.ColorUtilsCompanion(RequestInterceptor.CONTENT_LENGTH);
    final Variant ICustomTabsCallbackDefault = new Http2();
    final Object WakelockPlusApiCompanion = new Object();
    private final Map<Integer, StreamState> ITrustedWebActivityCallback = new TreeMap();
    private int IEngagementSignalsCallbackStubProxy = Integer.MAX_VALUE;

    static final class Config {
        final ObjectPool<Executor> ArtificialStackFrames;
        final long ColorUtils;
        final int ColorUtilsCompanion;
        final HandshakerSocketFactory FlutterError;
        final long IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        final long Messages_gKt;
        final long ToggleMessage;
        final long ToggleMessageCompanion;
        final int WakelockPlusApi;
        final List<? extends ServerStreamTracer.Factory> WakelockPlusApiCodec;
        final int WakelockPlusApiCompanion;
        final TransportTracer.Factory WakelockPlusApiCompanionExternalSyntheticLambda0;
        final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
        final ObjectPool<ScheduledExecutorService> WakelockPlusApiCompanioncodec2;
    }

    interface StreamState {
        void ColorUtils(Status status);

        void IsEnabledMessage(Status status);

        void IsEnabledMessage(Buffer buffer, int i, boolean z);

        int Messages_gKt();

        OutboundFlowController.StreamState ToggleMessage();

        boolean WakelockPlusApi();
    }

    public OkHttpServerTransport(Config config, Socket socket) {
        this.ColorUtils = (Config) Preconditions.checkNotNull(config, ConfigurationDownloader.CONFIG_CACHE_NAME);
        this.IsEnabledMessage = (Socket) Preconditions.checkNotNull(socket, "bareSocket");
        TransportTracer transportTracer = new TransportTracer(config.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError, (byte) 0);
        this.IPostMessageService_Parcel = transportTracer;
        transportTracer.IsEnabledMessage = (TransportTracer.FlowControlReader) Preconditions.checkNotNull(new TransportTracer.FlowControlReader() { // from class: io.grpc.okhttp.OkHttpServerTransport$$ExternalSyntheticLambda5
        });
        this.IPostMessageServiceStub = InternalLogId.ColorUtils(getClass(), socket.getRemoteSocketAddress().toString());
        this.ArtificialStackFrames = config.ArtificialStackFrames.ColorUtils();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = config.WakelockPlusApiCompanioncodec2.ColorUtils();
        this.IPostMessageService = new KeepAliveEnforcer(config.WakelockPlusApiCompanionExternalSyntheticLambda1, config.ToggleMessageCompanion, TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.OkHttpServerTransport$1 */
    class AnonymousClass1 extends ForwardingFrameWriter {
        AnonymousClass1(FrameWriter frameWriter) {
            super(frameWriter);
        }

        @Override // io.grpc.okhttp.ForwardingFrameWriter, io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtilsCompanion(boolean z, int i, List<io.grpc.okhttp.internal.framed.Header> list) throws IOException {
            KeepAliveEnforcer keepAliveEnforcer = OkHttpServerTransport.this.IPostMessageService;
            keepAliveEnforcer.ColorUtils = keepAliveEnforcer.ColorUtilsCompanion;
            keepAliveEnforcer.Messages_gKt = 0;
            super.ColorUtilsCompanion(z, i, list);
        }

        @Override // io.grpc.okhttp.ForwardingFrameWriter, io.grpc.okhttp.internal.framed.FrameWriter
        public final void ColorUtils(int i, List<io.grpc.okhttp.internal.framed.Header> list) throws IOException {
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
    }

    @Override // io.grpc.internal.ServerTransport
    public final void Q_() {
        ColorUtils(Long.valueOf(TimeUnit.SECONDS.toNanos(1L)));
    }

    final void ColorUtils(Long l) {
        synchronized (this.WakelockPlusApiCompanion) {
            if (!this.IEngagementSignalsCallbackStub && !this.ICustomTabsServiceStubProxy) {
                this.IEngagementSignalsCallbackStub = true;
                if (this.ColorUtilsCompanion == null) {
                    this.WakelockPlusApi = true;
                    GrpcUtil.IsEnabledMessageCompanion(this.IsEnabledMessage);
                } else {
                    this.IPostMessageServiceStubProxy = this.WakelockPlusApiCompanionExternalSyntheticLambda1.schedule(new Runnable() { // from class: io.grpc.okhttp.OkHttpServerTransport$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.FlutterError.ICustomTabsCallback();
                        }
                    }, l.longValue(), TimeUnit.NANOSECONDS);
                    this.ColorUtilsCompanion.IsEnabledMessage(Integer.MAX_VALUE, ErrorCode.NO_ERROR, new byte[0]);
                    this.ColorUtilsCompanion.IsEnabledMessage(false, 0, 4369);
                    ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = this.ColorUtilsCompanion;
                    try {
                        exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                    } catch (IOException e) {
                        exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                    }
                }
            }
        }
    }

    public void ICustomTabsCallback() {
        synchronized (this.WakelockPlusApiCompanion) {
            ScheduledFuture<?> scheduledFuture = this.IPostMessageServiceStubProxy;
            if (scheduledFuture == null) {
                return;
            }
            scheduledFuture.cancel(false);
            this.IPostMessageServiceStubProxy = null;
            this.ColorUtilsCompanion.IsEnabledMessage(this.IPostMessageServiceDefault, ErrorCode.NO_ERROR, new byte[0]);
            this.IEngagementSignalsCallbackStubProxy = this.IPostMessageServiceDefault;
            if (this.ITrustedWebActivityCallback.isEmpty()) {
                this.ColorUtilsCompanion.close();
            } else {
                ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = this.ColorUtilsCompanion;
                try {
                    exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                } catch (IOException e) {
                    exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                }
            }
        }
    }

    @Override // io.grpc.internal.ServerTransport, io.grpc.internal.ManagedClientTransport
    public final void FlutterError(Status status) {
        synchronized (this.WakelockPlusApiCompanion) {
            if (this.ColorUtilsCompanion == null) {
                this.WakelockPlusApi = true;
                GrpcUtil.IsEnabledMessageCompanion(this.IsEnabledMessage);
            } else {
                ColorUtilsCompanion(ErrorCode.NO_ERROR, "", status, true);
            }
        }
    }

    @Override // io.grpc.okhttp.ExceptionHandlingFrameWriter.TransportExceptionHandler
    public final void ColorUtilsCompanion(Throwable th) {
        Preconditions.checkNotNull(th, "failureCause");
        Status status = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status.ICustomTabsCallback, th)) {
            status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th);
        }
        ColorUtilsCompanion(ErrorCode.INTERNAL_ERROR, "I/O failure", status, false);
    }

    public void ColorUtilsCompanion(ErrorCode errorCode, String str, Status status, boolean z) {
        synchronized (this.WakelockPlusApiCompanion) {
            if (this.ICustomTabsServiceStubProxy) {
                return;
            }
            this.ICustomTabsServiceStubProxy = true;
            this.IEngagementSignalsCallback_Parcel = status;
            ScheduledFuture<?> scheduledFuture = this.IPostMessageServiceStubProxy;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.IPostMessageServiceStubProxy = null;
            }
            for (Map.Entry<Integer, StreamState> entry : this.ITrustedWebActivityCallback.entrySet()) {
                if (z) {
                    this.ColorUtilsCompanion.FlutterError(entry.getKey().intValue(), ErrorCode.CANCEL);
                }
                entry.getValue().ColorUtils(status);
            }
            this.ITrustedWebActivityCallback.clear();
            this.ColorUtilsCompanion.IsEnabledMessage(this.IPostMessageServiceDefault, errorCode, str.getBytes(GrpcUtil.ICustomTabsCallbackDefault));
            this.IEngagementSignalsCallbackStubProxy = this.IPostMessageServiceDefault;
            this.ColorUtilsCompanion.close();
            this.IEngagementSignalsCallback = this.WakelockPlusApiCompanionExternalSyntheticLambda1.schedule(new Runnable() { // from class: io.grpc.okhttp.OkHttpServerTransport$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    GrpcUtil.IsEnabledMessageCompanion(this.FlutterError.IsEnabledMessage);
                }
            }, 1L, TimeUnit.SECONDS);
        }
    }

    public final void CoroutineDebuggingKt() {
        ScheduledFuture<?> scheduledFuture;
        synchronized (this.WakelockPlusApiCompanion) {
            ScheduledFuture<?> scheduledFuture2 = this.IEngagementSignalsCallback;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(false);
                this.IEngagementSignalsCallback = null;
            }
        }
        KeepAliveManager keepAliveManager = this.ToggleMessageCompanion;
        if (keepAliveManager != null) {
            keepAliveManager.ColorUtils();
        }
        MaxConnectionIdleManager maxConnectionIdleManager = this.WakelockPlusApiCompanioncodec2;
        if (maxConnectionIdleManager != null && (scheduledFuture = maxConnectionIdleManager.Messages_gKt) != null) {
            scheduledFuture.cancel(false);
            maxConnectionIdleManager.Messages_gKt = null;
        }
        ScheduledFuture<?> scheduledFuture3 = this.Messages_gKt;
        if (scheduledFuture3 != null) {
            scheduledFuture3.cancel(false);
        }
        this.ColorUtils.ArtificialStackFrames.ColorUtilsCompanion(this.ArtificialStackFrames);
        this.ArtificialStackFrames = null;
        this.ColorUtils.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        this.ToggleMessage.ColorUtils();
    }

    @Override // io.grpc.okhttp.OutboundFlowController.Transport
    public final OutboundFlowController.StreamState[] IsEnabledMessageCompanion() {
        OutboundFlowController.StreamState[] streamStateArr;
        synchronized (this.WakelockPlusApiCompanion) {
            streamStateArr = new OutboundFlowController.StreamState[this.ITrustedWebActivityCallback.size()];
            Iterator<StreamState> it = this.ITrustedWebActivityCallback.values().iterator();
            int i = 0;
            while (it.hasNext()) {
                streamStateArr[i] = it.next().ToggleMessage();
                i++;
            }
        }
        return streamStateArr;
    }

    final void FlutterError(int i, boolean z) {
        synchronized (this.WakelockPlusApiCompanion) {
            this.ITrustedWebActivityCallback.remove(Integer.valueOf(i));
            if (this.ITrustedWebActivityCallback.isEmpty()) {
                this.IPostMessageService.IsEnabledMessage = false;
                MaxConnectionIdleManager maxConnectionIdleManager = this.WakelockPlusApiCompanioncodec2;
                if (maxConnectionIdleManager != null) {
                    maxConnectionIdleManager.FlutterError();
                }
            }
            if (this.IEngagementSignalsCallbackStub && this.ITrustedWebActivityCallback.isEmpty()) {
                this.ColorUtilsCompanion.close();
            } else if (z) {
                ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = this.ColorUtilsCompanion;
                try {
                    exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                } catch (IOException e) {
                    exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                }
            }
        }
    }

    public static int IsEnabledMessageCompanion(List<io.grpc.okhttp.internal.framed.Header> list, ByteString byteString, int i) {
        while (i < list.size()) {
            if (list.get(i).WakelockPlusApi.equals(byteString)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    class FrameHandler implements FrameReader.Handler, Runnable {
        private boolean ColorUtils;
        private final OkHttpFrameLogger ColorUtilsCompanion = new OkHttpFrameLogger(Level.FINE, (Class<?>) OkHttpServerTransport.class);
        private int IsEnabledMessage;
        private final FrameReader IsEnabledMessageCompanion;

        public FrameHandler(FrameReader frameReader) {
            this.IsEnabledMessageCompanion = frameReader;
        }

        @Override // java.lang.Runnable
        public void run() {
            OkHttpServerTransport okHttpServerTransport;
            InputStream inputStream;
            Status status;
            OkHttpServerTransport okHttpServerTransport2;
            String name = Thread.currentThread().getName();
            Thread.currentThread().setName("OkHttpServerTransport");
            try {
                try {
                    this.IsEnabledMessageCompanion.ColorUtils();
                } catch (Throwable th) {
                    try {
                        OkHttpServerTransport.IsEnabledMessageCompanion.log(Level.WARNING, "Error decoding HTTP/2 frames", th);
                        OkHttpServerTransport okHttpServerTransport3 = OkHttpServerTransport.this;
                        ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
                        Status status2 = Status.WakelockPlusApi;
                        if (!Objects.equal(status2.ICustomTabsServiceDefault, "Error decoding HTTP/2 frames")) {
                            status2 = new Status(status2.ICustomTabsCallbackStub, "Error decoding HTTP/2 frames", status2.ICustomTabsCallback);
                        }
                        if (!Objects.equal(status2.ICustomTabsCallback, th)) {
                            status2 = new Status(status2.ICustomTabsCallbackStub, status2.ICustomTabsServiceDefault, th);
                        }
                        okHttpServerTransport3.ColorUtilsCompanion(errorCode, "Error in frame decoder", status2, false);
                        okHttpServerTransport = OkHttpServerTransport.this;
                    } catch (Throwable th2) {
                        try {
                            GrpcUtil.FlutterError(OkHttpServerTransport.this.IsEnabledMessage.getInputStream());
                        } catch (IOException unused) {
                        }
                        GrpcUtil.IsEnabledMessageCompanion(OkHttpServerTransport.this.IsEnabledMessage);
                        OkHttpServerTransport.this.CoroutineDebuggingKt();
                        Thread.currentThread().setName(name);
                        throw th2;
                    }
                }
            } catch (IOException unused2) {
            }
            if (this.IsEnabledMessageCompanion.ColorUtilsCompanion(this)) {
                if (this.ColorUtils) {
                    while (this.IsEnabledMessageCompanion.ColorUtilsCompanion(this)) {
                        if (OkHttpServerTransport.this.ToggleMessageCompanion != null) {
                            OkHttpServerTransport.this.ToggleMessageCompanion.FlutterError();
                        }
                    }
                    synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                        status = OkHttpServerTransport.this.IEngagementSignalsCallback_Parcel;
                    }
                    if (status == null) {
                        Status status3 = Status.CoroutineDebuggingKt;
                        status = Objects.equal(status3.ICustomTabsServiceDefault, "TCP connection closed or IOException") ? status3 : new Status(status3.ICustomTabsCallbackStub, "TCP connection closed or IOException", status3.ICustomTabsCallback);
                    }
                    OkHttpServerTransport.this.ColorUtilsCompanion(ErrorCode.INTERNAL_ERROR, "I/O failure", status, false);
                    okHttpServerTransport = OkHttpServerTransport.this;
                } else {
                    IsEnabledMessage(ErrorCode.PROTOCOL_ERROR, "First HTTP/2 frame must be SETTINGS. RFC7540 section 3.5");
                    okHttpServerTransport2 = OkHttpServerTransport.this;
                }
                inputStream = okHttpServerTransport.IsEnabledMessage.getInputStream();
                GrpcUtil.FlutterError(inputStream);
                GrpcUtil.IsEnabledMessageCompanion(OkHttpServerTransport.this.IsEnabledMessage);
                OkHttpServerTransport.this.CoroutineDebuggingKt();
                Thread.currentThread().setName(name);
            }
            IsEnabledMessage(ErrorCode.INTERNAL_ERROR, "Failed to read initial SETTINGS");
            okHttpServerTransport2 = OkHttpServerTransport.this;
            inputStream = okHttpServerTransport2.IsEnabledMessage.getInputStream();
            GrpcUtil.FlutterError(inputStream);
            GrpcUtil.IsEnabledMessageCompanion(OkHttpServerTransport.this.IsEnabledMessage);
            OkHttpServerTransport.this.CoroutineDebuggingKt();
            Thread.currentThread().setName(name);
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void ColorUtilsCompanion(boolean z, int i, List<io.grpc.okhttp.internal.framed.Header> list) {
            int iIsEnabledMessageCompanion;
            this.ColorUtilsCompanion.FlutterError(OkHttpFrameLogger.Direction.INBOUND, i, list, z);
            if ((i & 1) != 0) {
                synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                    if (i > OkHttpServerTransport.this.IEngagementSignalsCallbackStubProxy) {
                        return;
                    }
                    boolean z2 = i > OkHttpServerTransport.this.IPostMessageServiceDefault;
                    if (z2) {
                        OkHttpServerTransport.this.IPostMessageServiceDefault = i;
                    }
                    long jColorUtilsCompanion = 0;
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        io.grpc.okhttp.internal.framed.Header header = list.get(i2);
                        jColorUtilsCompanion += (long) (header.WakelockPlusApi.ColorUtilsCompanion() + 32 + header.ToggleMessage.ColorUtilsCompanion());
                    }
                    int iMin = (int) Math.min(jColorUtilsCompanion, 2147483647L);
                    if (iMin > OkHttpServerTransport.this.ColorUtils.WakelockPlusApi) {
                        IsEnabledMessage(i, z, 431, Status.Code.RESOURCE_EXHAUSTED, String.format(Locale.US, "Request metadata larger than %d: %d", Integer.valueOf(OkHttpServerTransport.this.ColorUtils.WakelockPlusApi), Integer.valueOf(iMin)));
                        return;
                    }
                    OkHttpServerTransport.FlutterError(list, ByteString.EMPTY);
                    ByteString byteString = null;
                    ByteString byteString2 = null;
                    ByteString byteString3 = null;
                    ByteString byteString4 = null;
                    while (list.size() > 0 && list.get(0).WakelockPlusApi.ColorUtils(0) == 58) {
                        io.grpc.okhttp.internal.framed.Header headerRemove = list.remove(0);
                        if (OkHttpServerTransport.ICustomTabsService.equals(headerRemove.WakelockPlusApi) && byteString == null) {
                            byteString = headerRemove.ToggleMessage;
                        } else if (OkHttpServerTransport.ICustomTabsServiceStub.equals(headerRemove.WakelockPlusApi) && byteString2 == null) {
                            byteString2 = headerRemove.ToggleMessage;
                        } else if (OkHttpServerTransport.ICustomTabsCallbackStub.equals(headerRemove.WakelockPlusApi) && byteString3 == null) {
                            byteString3 = headerRemove.ToggleMessage;
                        } else if (OkHttpServerTransport._BOUNDARY.equals(headerRemove.WakelockPlusApi) && byteString4 == null) {
                            byteString4 = headerRemove.ToggleMessage;
                        } else {
                            IsEnabledMessage(i, ErrorCode.PROTOCOL_ERROR, "Unexpected pseudo header. RFC7540 section 8.1.2.1");
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        if (list.get(i3).WakelockPlusApi.ColorUtils(0) == 58) {
                            IsEnabledMessage(i, ErrorCode.PROTOCOL_ERROR, "Pseudo header not before regular headers. RFC7540 section 8.1.2.1");
                            return;
                        }
                    }
                    if (!OkHttpServerTransport.ICustomTabsCallback.equals(byteString) && z2 && (byteString == null || byteString2 == null || byteString3 == null)) {
                        IsEnabledMessage(i, ErrorCode.PROTOCOL_ERROR, "Missing required pseudo header. RFC7540 section 8.1.2.3");
                        return;
                    }
                    if (OkHttpServerTransport.ColorUtilsCompanion(list, OkHttpServerTransport._CREATION)) {
                        IsEnabledMessage(i, ErrorCode.PROTOCOL_ERROR, "Connection-specific headers not permitted. RFC7540 section 8.1.2.2");
                        return;
                    }
                    if (!z2) {
                        if (z) {
                            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                                StreamState streamState = (StreamState) OkHttpServerTransport.this.ITrustedWebActivityCallback.get(Integer.valueOf(i));
                                if (streamState == null) {
                                    IsEnabledMessage(i, ErrorCode.STREAM_CLOSED, "Received headers for closed stream");
                                    return;
                                } else if (streamState.WakelockPlusApi()) {
                                    IsEnabledMessage(i, ErrorCode.STREAM_CLOSED, "Received HEADERS for half-closed (remote) stream. RFC7540 section 5.1");
                                    return;
                                } else {
                                    streamState.IsEnabledMessage(new Buffer(), 0, true);
                                    return;
                                }
                            }
                        }
                        IsEnabledMessage(i, ErrorCode.PROTOCOL_ERROR, "Headers disallowed in the middle of the stream. RFC7540 section 8.1");
                        return;
                    }
                    if (byteString4 == null && (iIsEnabledMessageCompanion = OkHttpServerTransport.IsEnabledMessageCompanion(list, OkHttpServerTransport.ICustomTabsServiceDefault, 0)) != -1) {
                        if (OkHttpServerTransport.IsEnabledMessageCompanion(list, OkHttpServerTransport.ICustomTabsServiceDefault, iIsEnabledMessageCompanion + 1) != -1) {
                            IsEnabledMessage(i, z, 400, Status.Code.INTERNAL, "Multiple host headers disallowed. RFC7230 section 5.4");
                            return;
                        }
                        byteString4 = list.get(iIsEnabledMessageCompanion).ToggleMessage;
                    }
                    ByteString byteString5 = byteString4;
                    OkHttpServerTransport.FlutterError(list, OkHttpServerTransport.ICustomTabsServiceDefault);
                    if (byteString3.ColorUtilsCompanion() == 0 || byteString3.ColorUtils(0) != 47) {
                        Status.Code code = Status.Code.UNIMPLEMENTED;
                        StringBuilder sb = new StringBuilder("Expected path to start with /: ");
                        sb.append(OkHttpServerTransport.IsEnabledMessageCompanion(byteString3));
                        IsEnabledMessage(i, z, WalletConstants.ERROR_CODE_INVALID_PARAMETERS, code, sb.toString());
                        return;
                    }
                    String strSubstring = OkHttpServerTransport.IsEnabledMessageCompanion(byteString3).substring(1);
                    ByteString byteStringIsEnabledMessageCompanion = OkHttpServerTransport.IsEnabledMessageCompanion(list, OkHttpServerTransport.ICustomTabsCallback_Parcel);
                    if (byteStringIsEnabledMessageCompanion == null) {
                        IsEnabledMessage(i, z, 415, Status.Code.INTERNAL, "Content-Type is missing or duplicated");
                        return;
                    }
                    String strIsEnabledMessageCompanion = OkHttpServerTransport.IsEnabledMessageCompanion(byteStringIsEnabledMessageCompanion);
                    if (!GrpcUtil.IsEnabledMessage(strIsEnabledMessageCompanion)) {
                        Status.Code code2 = Status.Code.INTERNAL;
                        StringBuilder sb2 = new StringBuilder("Content-Type is not supported: ");
                        sb2.append(strIsEnabledMessageCompanion);
                        IsEnabledMessage(i, z, 415, code2, sb2.toString());
                        return;
                    }
                    if (!OkHttpServerTransport.ICustomTabsCallbackStubProxy.equals(byteString)) {
                        Status.Code code3 = Status.Code.INTERNAL;
                        StringBuilder sb3 = new StringBuilder("HTTP Method is not supported: ");
                        sb3.append(OkHttpServerTransport.IsEnabledMessageCompanion(byteString));
                        IsEnabledMessage(i, z, WalletConstants.ERROR_CODE_MERCHANT_ACCOUNT_ERROR, code3, sb3.toString());
                        return;
                    }
                    ByteString byteStringIsEnabledMessageCompanion2 = OkHttpServerTransport.IsEnabledMessageCompanion(list, OkHttpServerTransport.ICustomTabsService_Parcel);
                    if (!OkHttpServerTransport.IEngagementSignalsCallbackDefault.equals(byteStringIsEnabledMessageCompanion2)) {
                        Status.Code code4 = Status.Code.INTERNAL;
                        Object[] objArr = new Object[2];
                        objArr[0] = OkHttpServerTransport.IsEnabledMessageCompanion(OkHttpServerTransport.IEngagementSignalsCallbackDefault);
                        objArr[1] = byteStringIsEnabledMessageCompanion2 == null ? "<missing>" : OkHttpServerTransport.IsEnabledMessageCompanion(byteStringIsEnabledMessageCompanion2);
                        String str = String.format("Expected header TE: %s, but %s is received. Some intermediate proxy may not support trailers", objArr);
                        Metadata metadata = new Metadata();
                        metadata.FlutterError(InternalStatus.IsEnabledMessage, (Status) Status.ICustomTabsCallbackStubProxy.get(code4._BOUNDARY));
                        metadata.FlutterError(InternalStatus.IsEnabledMessageCompanion, str);
                        List<io.grpc.okhttp.internal.framed.Header> listColorUtils = Headers.ColorUtils(metadata, false);
                        synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                            OkHttpServerTransport.this.ColorUtilsCompanion.ColorUtilsCompanion(true, i, listColorUtils);
                            if (!z) {
                                OkHttpServerTransport.this.ColorUtilsCompanion.FlutterError(i, ErrorCode.NO_ERROR);
                            }
                            ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = OkHttpServerTransport.this.ColorUtilsCompanion;
                            try {
                                exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                            } catch (IOException e) {
                                exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                            }
                        }
                        return;
                    }
                    OkHttpServerTransport.FlutterError(list, OkHttpServerTransport.CoroutineDebuggingKt);
                    Metadata metadataIsEnabledMessageCompanion = Utils.IsEnabledMessageCompanion(list);
                    StatsTraceContext statsTraceContextColorUtilsCompanion = StatsTraceContext.ColorUtilsCompanion(OkHttpServerTransport.this.ColorUtils.WakelockPlusApiCodec);
                    synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                        OkHttpServerTransport okHttpServerTransport = OkHttpServerTransport.this;
                        OkHttpServerStream.TransportState transportState = new OkHttpServerStream.TransportState(okHttpServerTransport, i, okHttpServerTransport.ColorUtils.WakelockPlusApiCompanion, statsTraceContextColorUtilsCompanion, OkHttpServerTransport.this.WakelockPlusApiCompanion, OkHttpServerTransport.this.ColorUtilsCompanion, OkHttpServerTransport.this.WakelockPlusApiCodec, OkHttpServerTransport.this.ColorUtils.ColorUtilsCompanion, OkHttpServerTransport.this.IPostMessageService_Parcel, strSubstring);
                        OkHttpServerStream okHttpServerStream = new OkHttpServerStream(transportState, OkHttpServerTransport.this.FlutterError, byteString5 != null ? OkHttpServerTransport.IsEnabledMessageCompanion(byteString5) : null, statsTraceContextColorUtilsCompanion, OkHttpServerTransport.this.IPostMessageService_Parcel);
                        if (OkHttpServerTransport.this.ITrustedWebActivityCallback.isEmpty()) {
                            OkHttpServerTransport.this.IPostMessageService.IsEnabledMessage = true;
                            if (OkHttpServerTransport.this.WakelockPlusApiCompanioncodec2 != null) {
                                MaxConnectionIdleManager maxConnectionIdleManager = OkHttpServerTransport.this.WakelockPlusApiCompanioncodec2;
                                maxConnectionIdleManager.FlutterError = true;
                                maxConnectionIdleManager.ColorUtils = true;
                            }
                        }
                        OkHttpServerTransport.this.ITrustedWebActivityCallback.put(Integer.valueOf(i), transportState);
                        OkHttpServerTransport.this.ToggleMessage.FlutterError(okHttpServerStream, strSubstring, metadataIsEnabledMessageCompanion);
                        transportState.ColorUtilsCompanion();
                        if (z) {
                            transportState.IsEnabledMessage(new Buffer(), 0, z);
                        }
                    }
                    return;
                }
            }
            IsEnabledMessage(ErrorCode.PROTOCOL_ERROR, "Clients cannot open even numbered streams. RFC7540 section 5.1.1");
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void ColorUtilsCompanion(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException {
            this.ColorUtilsCompanion.FlutterError(OkHttpFrameLogger.Direction.INBOUND, i, bufferedSource.getIsEnabledMessage(), i2, z);
            if (i == 0) {
                IsEnabledMessage(ErrorCode.PROTOCOL_ERROR, "Stream 0 is reserved for control messages. RFC7540 section 5.1.1");
                return;
            }
            if ((i & 1) == 0) {
                IsEnabledMessage(ErrorCode.PROTOCOL_ERROR, "Clients cannot open even numbered streams. RFC7540 section 5.1.1");
                return;
            }
            long j = i2;
            bufferedSource.Messages_gKt(j);
            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                StreamState streamState = (StreamState) OkHttpServerTransport.this.ITrustedWebActivityCallback.get(Integer.valueOf(i));
                if (streamState == null) {
                    bufferedSource.WakelockPlusApiCompanion(j);
                    IsEnabledMessage(i, ErrorCode.STREAM_CLOSED, "Received data for closed stream");
                    return;
                }
                if (streamState.WakelockPlusApi()) {
                    bufferedSource.WakelockPlusApiCompanion(j);
                    IsEnabledMessage(i, ErrorCode.STREAM_CLOSED, "Received DATA for half-closed (remote) stream. RFC7540 section 5.1");
                    return;
                }
                if (streamState.Messages_gKt() < i2) {
                    bufferedSource.WakelockPlusApiCompanion(j);
                    IsEnabledMessage(i, ErrorCode.FLOW_CONTROL_ERROR, "Received DATA size exceeded window size. RFC7540 section 6.9");
                    return;
                }
                Buffer buffer = new Buffer();
                buffer.write(bufferedSource.getIsEnabledMessage(), j);
                streamState.IsEnabledMessage(buffer, i2, z);
                int i3 = this.IsEnabledMessage + i2;
                this.IsEnabledMessage = i3;
                if (i3 >= OkHttpServerTransport.this.ColorUtils.ColorUtilsCompanion * 0.5f) {
                    synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                        OkHttpServerTransport.this.ColorUtilsCompanion.ColorUtils(0, this.IsEnabledMessage);
                        ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = OkHttpServerTransport.this.ColorUtilsCompanion;
                        try {
                            exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                        } catch (IOException e) {
                            exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                        }
                    }
                    this.IsEnabledMessage = 0;
                }
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void FlutterError(int i, ErrorCode errorCode) {
            this.ColorUtilsCompanion.ColorUtils(OkHttpFrameLogger.Direction.INBOUND, i, errorCode);
            if (!ErrorCode.NO_ERROR.equals(errorCode) && !ErrorCode.CANCEL.equals(errorCode) && !ErrorCode.STREAM_CLOSED.equals(errorCode)) {
                Logger logger = OkHttpServerTransport.IsEnabledMessageCompanion;
                Level level = Level.INFO;
                StringBuilder sb = new StringBuilder("Received RST_STREAM: ");
                sb.append(errorCode);
                logger.log(level, sb.toString());
            }
            Status statusIsEnabledMessage = GrpcUtil.Http2Error.IsEnabledMessage(errorCode._CREATION);
            if (!Objects.equal(statusIsEnabledMessage.ICustomTabsServiceDefault, "RST_STREAM")) {
                statusIsEnabledMessage = new Status(statusIsEnabledMessage.ICustomTabsCallbackStub, "RST_STREAM", statusIsEnabledMessage.ICustomTabsCallback);
            }
            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                StreamState streamState = (StreamState) OkHttpServerTransport.this.ITrustedWebActivityCallback.get(Integer.valueOf(i));
                if (streamState != null) {
                    streamState.IsEnabledMessage(statusIsEnabledMessage);
                    OkHttpServerTransport.this.FlutterError(i, false);
                }
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void FlutterError(Settings settings) {
            boolean zColorUtils;
            this.ColorUtilsCompanion.ColorUtils(OkHttpFrameLogger.Direction.INBOUND, settings);
            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                if (OkHttpSettingsUtil.ColorUtils(settings, 7)) {
                    zColorUtils = OkHttpServerTransport.this.WakelockPlusApiCodec.ColorUtils(OkHttpSettingsUtil.IsEnabledMessage(settings, 7));
                } else {
                    zColorUtils = false;
                }
                OkHttpServerTransport.this.ColorUtilsCompanion.ColorUtilsCompanion(settings);
                ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = OkHttpServerTransport.this.ColorUtilsCompanion;
                try {
                    exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                } catch (IOException e) {
                    exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                }
                if (!this.ColorUtils) {
                    this.ColorUtils = true;
                    OkHttpServerTransport okHttpServerTransport = OkHttpServerTransport.this;
                    okHttpServerTransport.FlutterError = okHttpServerTransport.ToggleMessage.ColorUtils(OkHttpServerTransport.this.FlutterError);
                }
                if (zColorUtils) {
                    OkHttpServerTransport.this.WakelockPlusApiCodec.ColorUtilsCompanion();
                }
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void IsEnabledMessageCompanion(boolean z, int i, int i2) {
            KeepAliveEnforcer keepAliveEnforcer = OkHttpServerTransport.this.IPostMessageService;
            long jIsEnabledMessage = keepAliveEnforcer.ToggleMessageCompanion.IsEnabledMessage();
            if (keepAliveEnforcer.IsEnabledMessage || keepAliveEnforcer.WakelockPlusApi ? KeepAliveEnforcer.ColorUtilsCompanion(keepAliveEnforcer.ColorUtils + keepAliveEnforcer.FlutterError, jIsEnabledMessage) > 0 : KeepAliveEnforcer.ColorUtilsCompanion(keepAliveEnforcer.ColorUtils + KeepAliveEnforcer.IsEnabledMessageCompanion, jIsEnabledMessage) > 0) {
                int i3 = keepAliveEnforcer.Messages_gKt + 1;
                keepAliveEnforcer.Messages_gKt = i3;
                if (i3 > 2) {
                    OkHttpServerTransport okHttpServerTransport = OkHttpServerTransport.this;
                    ErrorCode errorCode = ErrorCode.ENHANCE_YOUR_CALM;
                    Status status = Status.WakelockPlusApiCodec;
                    if (!Objects.equal(status.ICustomTabsServiceDefault, "Too many pings from client")) {
                        status = new Status(status.ICustomTabsCallbackStub, "Too many pings from client", status.ICustomTabsCallback);
                    }
                    okHttpServerTransport.ColorUtilsCompanion(errorCode, "too_many_pings", status, false);
                    return;
                }
            } else {
                keepAliveEnforcer.ColorUtils = jIsEnabledMessage;
            }
            long j = (((long) i) << 32) | (((long) i2) & KeyboardMap.kValueMask);
            if (!z) {
                this.ColorUtilsCompanion.ColorUtilsCompanion(OkHttpFrameLogger.Direction.INBOUND, j);
                synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                    OkHttpServerTransport.this.ColorUtilsCompanion.IsEnabledMessage(true, i, i2);
                    ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = OkHttpServerTransport.this.ColorUtilsCompanion;
                    try {
                        exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                    } catch (IOException e) {
                        exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                    }
                }
                return;
            }
            this.ColorUtilsCompanion.IsEnabledMessage(OkHttpFrameLogger.Direction.INBOUND, j);
            if (57005 == j) {
                return;
            }
            if (4369 == j) {
                OkHttpServerTransport.this.ICustomTabsCallback();
                return;
            }
            Logger logger = OkHttpServerTransport.IsEnabledMessageCompanion;
            Level level = Level.INFO;
            StringBuilder sb = new StringBuilder("Received unexpected ping ack: ");
            sb.append(j);
            logger.log(level, sb.toString());
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void FlutterError(int i, ErrorCode errorCode, ByteString byteString) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(OkHttpFrameLogger.Direction.INBOUND, i, errorCode, byteString);
            Object[] objArr = new Object[2];
            objArr[0] = errorCode;
            String strColorUtils = byteString.utf8;
            if (strColorUtils == null) {
                strColorUtils = Platform.ColorUtils(byteString.getData());
                byteString.utf8 = strColorUtils;
            }
            objArr[1] = strColorUtils;
            String str = String.format("Received GOAWAY: %s '%s'", objArr);
            Status statusIsEnabledMessage = GrpcUtil.Http2Error.IsEnabledMessage(errorCode._CREATION);
            if (!Objects.equal(statusIsEnabledMessage.ICustomTabsServiceDefault, str)) {
                statusIsEnabledMessage = new Status(statusIsEnabledMessage.ICustomTabsCallbackStub, str, statusIsEnabledMessage.ICustomTabsCallback);
            }
            if (!ErrorCode.NO_ERROR.equals(errorCode)) {
                Logger logger = OkHttpServerTransport.IsEnabledMessageCompanion;
                Level level = Level.WARNING;
                Object[] objArr2 = new Object[2];
                objArr2[0] = errorCode;
                String strColorUtils2 = byteString.utf8;
                if (strColorUtils2 == null) {
                    strColorUtils2 = Platform.ColorUtils(byteString.getData());
                    byteString.utf8 = strColorUtils2;
                }
                objArr2[1] = strColorUtils2;
                logger.log(level, "Received GOAWAY: {0} {1}", objArr2);
            }
            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                OkHttpServerTransport.this.IEngagementSignalsCallback_Parcel = statusIsEnabledMessage;
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void ColorUtilsCompanion(int i, int i2, List<io.grpc.okhttp.internal.framed.Header> list) throws IOException {
            this.ColorUtilsCompanion.ColorUtils(OkHttpFrameLogger.Direction.INBOUND, i, i2, list);
            IsEnabledMessage(ErrorCode.PROTOCOL_ERROR, "PUSH_PROMISE only allowed on peer-initiated streams. RFC7540 section 6.6");
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void ColorUtils(int i, long j) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(OkHttpFrameLogger.Direction.INBOUND, i, j);
            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                if (i == 0) {
                    OkHttpServerTransport.this.WakelockPlusApiCodec.ColorUtilsCompanion(null, (int) j);
                } else {
                    StreamState streamState = (StreamState) OkHttpServerTransport.this.ITrustedWebActivityCallback.get(Integer.valueOf(i));
                    if (streamState != null) {
                        OkHttpServerTransport.this.WakelockPlusApiCodec.ColorUtilsCompanion(streamState.ToggleMessage(), (int) j);
                    }
                }
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void ColorUtils(int i, int i2, int i3, boolean z) {
            OkHttpFrameLogger okHttpFrameLogger = this.ColorUtilsCompanion;
            OkHttpFrameLogger.Direction direction = OkHttpFrameLogger.Direction.INBOUND;
            if (okHttpFrameLogger.ColorUtils.isLoggable(okHttpFrameLogger.ColorUtilsCompanion)) {
                Logger logger = okHttpFrameLogger.ColorUtils;
                Level level = okHttpFrameLogger.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder();
                sb.append(direction);
                sb.append(" PRIORITY: streamId=");
                sb.append(i);
                sb.append(" streamDependency=");
                sb.append(i2);
                sb.append(" weight=");
                sb.append(i3);
                sb.append(" exclusive=");
                sb.append(z);
                logger.log(level, sb.toString());
            }
        }

        private void IsEnabledMessage(ErrorCode errorCode, String str) {
            Status statusIsEnabledMessage = GrpcUtil.Http2Error.IsEnabledMessage(errorCode._CREATION);
            String str2 = String.format("HTTP2 connection error: %s '%s'", errorCode, str);
            if (!Objects.equal(statusIsEnabledMessage.ICustomTabsServiceDefault, str2)) {
                statusIsEnabledMessage = new Status(statusIsEnabledMessage.ICustomTabsCallbackStub, str2, statusIsEnabledMessage.ICustomTabsCallback);
            }
            OkHttpServerTransport.this.ColorUtilsCompanion(errorCode, str, statusIsEnabledMessage, false);
        }

        private void IsEnabledMessage(int i, ErrorCode errorCode, String str) {
            if (errorCode == ErrorCode.PROTOCOL_ERROR) {
                OkHttpServerTransport.IsEnabledMessageCompanion.log(Level.FINE, "Responding with RST_STREAM {0}: {1}", new Object[]{errorCode, str});
            }
            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                OkHttpServerTransport.this.ColorUtilsCompanion.FlutterError(i, errorCode);
                ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = OkHttpServerTransport.this.ColorUtilsCompanion;
                try {
                    exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                } catch (IOException e) {
                    exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                }
                StreamState streamState = (StreamState) OkHttpServerTransport.this.ITrustedWebActivityCallback.get(Integer.valueOf(i));
                if (streamState != null) {
                    Status status = Status.WakelockPlusApi;
                    String str2 = String.format("Responded with RST_STREAM %s: %s", errorCode, str);
                    if (!Objects.equal(status.ICustomTabsServiceDefault, str2)) {
                        status = new Status(status.ICustomTabsCallbackStub, str2, status.ICustomTabsCallback);
                    }
                    streamState.ColorUtils(status);
                    OkHttpServerTransport.this.FlutterError(i, false);
                }
            }
        }

        private void IsEnabledMessage(int i, boolean z, int i2, Status.Code code, String str) {
            Metadata metadata = new Metadata();
            metadata.FlutterError(InternalStatus.IsEnabledMessage, (Status) Status.ICustomTabsCallbackStubProxy.get(code._BOUNDARY));
            metadata.FlutterError(InternalStatus.IsEnabledMessageCompanion, str);
            List<io.grpc.okhttp.internal.framed.Header> listIsEnabledMessage = Headers.IsEnabledMessage(i2, "text/plain; charset=utf-8", metadata);
            Buffer buffer = new Buffer();
            Intrinsics.checkNotNullParameter(str, "");
            Buffer bufferFlutterError = buffer.FlutterError(str, 0, str.length());
            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                final Http2ErrorStreamState http2ErrorStreamState = new Http2ErrorStreamState(i, OkHttpServerTransport.this.WakelockPlusApiCompanion, OkHttpServerTransport.this.WakelockPlusApiCodec, OkHttpServerTransport.this.ColorUtils.ColorUtilsCompanion);
                if (OkHttpServerTransport.this.ITrustedWebActivityCallback.isEmpty()) {
                    OkHttpServerTransport.this.IPostMessageService.IsEnabledMessage = true;
                    if (OkHttpServerTransport.this.WakelockPlusApiCompanioncodec2 != null) {
                        MaxConnectionIdleManager maxConnectionIdleManager = OkHttpServerTransport.this.WakelockPlusApiCompanioncodec2;
                        maxConnectionIdleManager.FlutterError = true;
                        maxConnectionIdleManager.ColorUtils = true;
                    }
                }
                OkHttpServerTransport.this.ITrustedWebActivityCallback.put(Integer.valueOf(i), http2ErrorStreamState);
                if (z) {
                    http2ErrorStreamState.IsEnabledMessage(new Buffer(), 0, true);
                }
                OkHttpServerTransport.this.ColorUtilsCompanion.ColorUtils(i, listIsEnabledMessage);
                OkHttpServerTransport.this.WakelockPlusApiCodec.IsEnabledMessage(true, http2ErrorStreamState.ToggleMessage(), bufferFlutterError, true);
                OutboundFlowController unused = OkHttpServerTransport.this.WakelockPlusApiCodec;
                OutboundFlowController.IsEnabledMessageCompanion(http2ErrorStreamState.ToggleMessage(), new Runnable() { // from class: io.grpc.okhttp.OkHttpServerTransport$FrameHandler$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OkHttpServerTransport.FrameHandler frameHandler = this.ColorUtilsCompanion;
                        OkHttpServerTransport.Http2ErrorStreamState http2ErrorStreamState2 = http2ErrorStreamState;
                        synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                            if (!http2ErrorStreamState2.WakelockPlusApi()) {
                                OkHttpServerTransport.this.ColorUtilsCompanion.FlutterError(http2ErrorStreamState2.ColorUtils, ErrorCode.NO_ERROR);
                            }
                            OkHttpServerTransport.this.FlutterError(http2ErrorStreamState2.ColorUtils, true);
                        }
                    }
                });
            }
        }
    }

    final class KeepAlivePinger implements KeepAliveManager.KeepAlivePinger {
        private KeepAlivePinger() {
        }

        /* synthetic */ KeepAlivePinger(OkHttpServerTransport okHttpServerTransport, byte b) {
            this();
        }

        @Override // io.grpc.internal.KeepAliveManager.KeepAlivePinger
        public final void ColorUtilsCompanion() {
            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                OkHttpServerTransport.this.ColorUtilsCompanion.IsEnabledMessage(false, 0, 57005);
                ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = OkHttpServerTransport.this.ColorUtilsCompanion;
                try {
                    exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                } catch (IOException e) {
                    exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                }
            }
            OkHttpServerTransport.this.IPostMessageService_Parcel.IsEnabledMessageCompanion++;
        }

        @Override // io.grpc.internal.KeepAliveManager.KeepAlivePinger
        public final void ColorUtils() {
            synchronized (OkHttpServerTransport.this.WakelockPlusApiCompanion) {
                OkHttpServerTransport okHttpServerTransport = OkHttpServerTransport.this;
                Status status = Status.CoroutineDebuggingKt;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "Keepalive failed. Considering connection dead")) {
                    status = new Status(status.ICustomTabsCallbackStub, "Keepalive failed. Considering connection dead", status.ICustomTabsCallback);
                }
                okHttpServerTransport.IEngagementSignalsCallback_Parcel = status;
                GrpcUtil.IsEnabledMessageCompanion(OkHttpServerTransport.this.IsEnabledMessage);
            }
        }
    }

    static class Http2ErrorStreamState implements StreamState, OutboundFlowController.Stream {
        private final int ColorUtils;
        private final Object ColorUtilsCompanion;
        private final OutboundFlowController.StreamState FlutterError;
        private int IsEnabledMessage;
        private boolean IsEnabledMessageCompanion;

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final void ColorUtils(Status status) {
        }

        @Override // io.grpc.okhttp.OutboundFlowController.Stream
        public final void ColorUtilsCompanion(int i) {
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final void IsEnabledMessage(Status status) {
        }

        Http2ErrorStreamState(int i, Object obj, OutboundFlowController outboundFlowController, int i2) {
            this.ColorUtils = i;
            this.ColorUtilsCompanion = obj;
            this.FlutterError = outboundFlowController.new StreamState(i, outboundFlowController.ColorUtils, (OutboundFlowController.Stream) Preconditions.checkNotNull(this, "stream"));
            this.IsEnabledMessage = i2;
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final void IsEnabledMessage(Buffer buffer, int i, boolean z) {
            synchronized (this.ColorUtilsCompanion) {
                if (z) {
                    this.IsEnabledMessageCompanion = true;
                    this.IsEnabledMessage -= i;
                    try {
                        buffer.WakelockPlusApiCompanion(buffer.size);
                    } catch (IOException e) {
                        throw new AssertionError(e);
                    }
                } else {
                    this.IsEnabledMessage -= i;
                    buffer.WakelockPlusApiCompanion(buffer.size);
                }
            }
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final boolean WakelockPlusApi() {
            boolean z;
            synchronized (this.ColorUtilsCompanion) {
                z = this.IsEnabledMessageCompanion;
            }
            return z;
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final int Messages_gKt() {
            int i;
            synchronized (this.ColorUtilsCompanion) {
                i = this.IsEnabledMessage;
            }
            return i;
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final OutboundFlowController.StreamState ToggleMessage() {
            OutboundFlowController.StreamState streamState;
            synchronized (this.ColorUtilsCompanion) {
                streamState = this.FlutterError;
            }
            return streamState;
        }
    }

    static /* synthetic */ void FlutterError(List list, ByteString byteString) {
        int iIsEnabledMessageCompanion = 0;
        while (true) {
            iIsEnabledMessageCompanion = IsEnabledMessageCompanion(list, byteString, iIsEnabledMessageCompanion);
            if (iIsEnabledMessageCompanion == -1) {
                return;
            } else {
                list.remove(iIsEnabledMessageCompanion);
            }
        }
    }

    static /* synthetic */ boolean ColorUtilsCompanion(List list, ByteString byteString) {
        return IsEnabledMessageCompanion(list, byteString, 0) != -1;
    }

    static /* synthetic */ String IsEnabledMessageCompanion(ByteString byteString) {
        for (int i = 0; i < byteString.ColorUtilsCompanion(); i++) {
            if (byteString.ColorUtils(i) >= 128) {
                return byteString.ColorUtils(GrpcUtil.ICustomTabsCallbackDefault);
            }
        }
        String str = byteString.utf8;
        if (str != null) {
            return str;
        }
        String strColorUtils = Platform.ColorUtils(byteString.getData());
        byteString.utf8 = strColorUtils;
        return strColorUtils;
    }

    static /* synthetic */ ByteString IsEnabledMessageCompanion(List list, ByteString byteString) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(list, byteString, 0);
        if (iIsEnabledMessageCompanion != -1 && IsEnabledMessageCompanion(list, byteString, iIsEnabledMessageCompanion + 1) == -1) {
            return ((io.grpc.okhttp.internal.framed.Header) list.get(iIsEnabledMessageCompanion)).ToggleMessage;
        }
        return null;
    }

    @Override // io.grpc.internal.ServerTransport
    public final ScheduledExecutorService IsEnabledMessage() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        return this.IPostMessageServiceStub;
    }
}
