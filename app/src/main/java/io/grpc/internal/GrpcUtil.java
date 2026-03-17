package io.grpc.internal;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.base.Stopwatch;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.qualtrics.digital.RequestInterceptor;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.InternalLogId;
import io.grpc.InternalMetadata;
import io.grpc.LoadBalancer;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.ProxiedSocketAddress;
import io.grpc.ProxyDetector;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.ClientTransport;
import io.grpc.internal.SharedResourceHolder;
import io.grpc.internal.StreamListener;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GrpcUtil {
    private static final Logger ICustomTabsServiceDefault = Logger.getLogger(GrpcUtil.class.getName());
    private static final Set<Status.Code> ICustomTabsService = Collections.unmodifiableSet(EnumSet.of(Status.Code.OK, Status.Code.INVALID_ARGUMENT, Status.Code.NOT_FOUND, Status.Code.ALREADY_EXISTS, Status.Code.FAILED_PRECONDITION, Status.Code.ABORTED, Status.Code.OUT_OF_RANGE, Status.Code.DATA_LOSS));
    public static final Charset ICustomTabsCallbackDefault = Charset.forName(C.ASCII_NAME);
    public static final Metadata.Key<Long> ICustomTabsCallback = Metadata.Key.ColorUtilsCompanion("grpc-timeout", new TimeoutMarshaller());
    public static final Metadata.Key<String> WakelockPlusApiCompanioncodec2 = Metadata.Key.ColorUtilsCompanion("grpc-encoding", Metadata.ColorUtilsCompanion);
    public static final Metadata.Key<byte[]> WakelockPlusApiCompanionExternalSyntheticLambda1 = InternalMetadata.ColorUtilsCompanion("grpc-accept-encoding", new AcceptEncodingMarshaller((byte) 0));
    public static final Metadata.Key<String> IsEnabledMessage = Metadata.Key.ColorUtilsCompanion("content-encoding", Metadata.ColorUtilsCompanion);
    public static final Metadata.Key<byte[]> FlutterError = InternalMetadata.ColorUtilsCompanion("accept-encoding", new AcceptEncodingMarshaller((byte) 0));
    static final Metadata.Key<String> IsEnabledMessageCompanion = Metadata.Key.ColorUtilsCompanion(RequestInterceptor.CONTENT_LENGTH, Metadata.ColorUtilsCompanion);
    public static final Metadata.Key<String> ToggleMessage = Metadata.Key.ColorUtilsCompanion(RequestInterceptor.CONTENT_TYPE, Metadata.ColorUtilsCompanion);
    public static final Metadata.Key<String> CoroutineDebuggingKt = Metadata.Key.ColorUtilsCompanion("te", Metadata.ColorUtilsCompanion);
    public static final Metadata.Key<String> _CREATION = Metadata.Key.ColorUtilsCompanion("user-agent", Metadata.ColorUtilsCompanion);
    public static final Splitter ColorUtilsCompanion = Splitter.on(',').trimResults();
    public static final long WakelockPlusApiCompanion = TimeUnit.SECONDS.toNanos(20);
    public static final long Messages_gKt = TimeUnit.HOURS.toNanos(2);
    public static final long ToggleMessageCompanion = TimeUnit.SECONDS.toNanos(20);
    public static final ProxyDetector WakelockPlusApi = new ProxyDetectorImpl();
    public static final ProxyDetector WakelockPlusApiCompanionExternalSyntheticLambda0 = new ProxyDetector() { // from class: io.grpc.internal.GrpcUtil.1
        @Override // io.grpc.ProxyDetector
        @Nullable
        public final ProxiedSocketAddress ColorUtils(SocketAddress socketAddress) {
            return null;
        }

        AnonymousClass1() {
        }
    };
    public static final CallOptions.Key<Boolean> ColorUtils = CallOptions.Key.IsEnabledMessage("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
    private static final ClientStreamTracer ICustomTabsCallbackStub = new ClientStreamTracer() { // from class: io.grpc.internal.GrpcUtil.2
        AnonymousClass2() {
        }
    };
    public static final SharedResourceHolder.Resource<Executor> ArtificialStackFrames = new SharedResourceHolder.Resource<Executor>() { // from class: io.grpc.internal.GrpcUtil.3
        AnonymousClass3() {
        }

        @Override // io.grpc.internal.SharedResourceHolder.Resource
        public final /* synthetic */ void FlutterError(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // io.grpc.internal.SharedResourceHolder.Resource
        public final /* synthetic */ Executor ColorUtils() {
            return Executors.newCachedThreadPool(GrpcUtil.FlutterError("grpc-default-executor-%d"));
        }

        public String toString() {
            return "grpc-default-executor";
        }
    };
    public static final SharedResourceHolder.Resource<ScheduledExecutorService> _BOUNDARY = new SharedResourceHolder.Resource<ScheduledExecutorService>() { // from class: io.grpc.internal.GrpcUtil.4
        AnonymousClass4() {
        }

        @Override // io.grpc.internal.SharedResourceHolder.Resource
        public final /* synthetic */ ScheduledExecutorService ColorUtils() {
            return IsEnabledMessageCompanion();
        }

        @Override // io.grpc.internal.SharedResourceHolder.Resource
        public final /* synthetic */ void FlutterError(ScheduledExecutorService scheduledExecutorService) {
            scheduledExecutorService.shutdown();
        }

        private static ScheduledExecutorService IsEnabledMessageCompanion() {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, GrpcUtil.FlutterError("grpc-timer-%d"));
            try {
                scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
            return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
        }
    };
    public static final Supplier<Stopwatch> WakelockPlusApiCodec = new Supplier<Stopwatch>() { // from class: io.grpc.internal.GrpcUtil.5
        AnonymousClass5() {
        }

        @Override // com.google.common.base.Supplier
        public /* synthetic */ Stopwatch get() {
            return Stopwatch.createUnstarted();
        }
    };

    static final class AcceptEncodingMarshaller implements InternalMetadata.TrustedAsciiMarshaller<byte[]> {
        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        public final /* bridge */ /* synthetic */ Object IsEnabledMessage(byte[] bArr) {
            return bArr;
        }

        private AcceptEncodingMarshaller() {
        }

        /* synthetic */ AcceptEncodingMarshaller(byte b) {
            this();
        }

        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        public final /* bridge */ /* synthetic */ byte[] IsEnabledMessage(Object obj) {
            return (byte[]) obj;
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.GrpcUtil$1 */
    class AnonymousClass1 implements ProxyDetector {
        @Override // io.grpc.ProxyDetector
        @Nullable
        public final ProxiedSocketAddress ColorUtils(SocketAddress socketAddress) {
            return null;
        }

        AnonymousClass1() {
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.GrpcUtil$2 */
    class AnonymousClass2 extends ClientStreamTracer {
        AnonymousClass2() {
        }
    }

    public static boolean ColorUtilsCompanion(CallOptions callOptions) {
        return !Boolean.TRUE.equals(callOptions.IsEnabledMessageCompanion(ColorUtils));
    }

    public static final class Http2Error extends Enum<Http2Error> {
        public static final Http2Error ArtificialStackFrames;
        public static final Http2Error ColorUtils;
        public static final Http2Error ColorUtilsCompanion;
        private static final Http2Error[] CoroutineDebuggingKt;
        public static final Http2Error FlutterError;
        public static final Http2Error IsEnabledMessage;
        public static final Http2Error IsEnabledMessageCompanion;
        public static final Http2Error Messages_gKt;
        public static final Http2Error ToggleMessage;
        public static final Http2Error ToggleMessageCompanion;
        public static final Http2Error WakelockPlusApi;
        public static final Http2Error WakelockPlusApiCodec;
        public static final Http2Error WakelockPlusApiCompanion;
        public static final Http2Error WakelockPlusApiCompanionExternalSyntheticLambda0;
        private static final /* synthetic */ Http2Error[] WakelockPlusApiCompanionExternalSyntheticLambda1;
        public static final Http2Error WakelockPlusApiCompanioncodec2;
        private final int ICustomTabsCallback;
        private final Status _CREATION;

        public static Http2Error valueOf(String str) {
            return (Http2Error) Enum.valueOf(Http2Error.class, str);
        }

        public static Http2Error[] values() {
            return (Http2Error[]) WakelockPlusApiCompanionExternalSyntheticLambda1.clone();
        }

        static {
            Http2Error http2Error;
            Http2Error http2Error2 = new Http2Error("NO_ERROR", 0, 0, Status.CoroutineDebuggingKt);
            ToggleMessage = http2Error2;
            Http2Error http2Error3 = new Http2Error("PROTOCOL_ERROR", 1, 1, Status.WakelockPlusApi);
            WakelockPlusApiCompanionExternalSyntheticLambda0 = http2Error3;
            Http2Error http2Error4 = new Http2Error("INTERNAL_ERROR", 2, 2, Status.WakelockPlusApi);
            WakelockPlusApiCompanion = http2Error4;
            Http2Error http2Error5 = new Http2Error("FLOW_CONTROL_ERROR", 3, 3, Status.WakelockPlusApi);
            ColorUtilsCompanion = http2Error5;
            Http2Error http2Error6 = new Http2Error("SETTINGS_TIMEOUT", 4, 4, Status.WakelockPlusApi);
            ArtificialStackFrames = http2Error6;
            Http2Error http2Error7 = new Http2Error("STREAM_CLOSED", 5, 5, Status.WakelockPlusApi);
            WakelockPlusApiCompanioncodec2 = http2Error7;
            Http2Error http2Error8 = new Http2Error("FRAME_SIZE_ERROR", 6, 6, Status.WakelockPlusApi);
            WakelockPlusApi = http2Error8;
            Http2Error http2Error9 = new Http2Error("REFUSED_STREAM", 7, 7, Status.CoroutineDebuggingKt);
            WakelockPlusApiCodec = http2Error9;
            Http2Error http2Error10 = new Http2Error("CANCEL", 8, 8, Status.IsEnabledMessage);
            ColorUtils = http2Error10;
            Http2Error http2Error11 = new Http2Error("COMPRESSION_ERROR", 9, 9, Status.WakelockPlusApi);
            IsEnabledMessage = http2Error11;
            Http2Error http2Error12 = new Http2Error("CONNECT_ERROR", 10, 10, Status.WakelockPlusApi);
            IsEnabledMessageCompanion = http2Error12;
            Status status = Status.WakelockPlusApiCodec;
            if (!Objects.equal(status.ICustomTabsServiceDefault, "Bandwidth exhausted")) {
                status = new Status(status.ICustomTabsCallbackStub, "Bandwidth exhausted", status.ICustomTabsCallback);
            }
            Http2Error http2Error13 = new Http2Error("ENHANCE_YOUR_CALM", 11, 11, status);
            FlutterError = http2Error13;
            Status status2 = Status.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (Objects.equal(status2.ICustomTabsServiceDefault, "Permission denied as protocol is not secure enough to call")) {
                http2Error = http2Error13;
            } else {
                http2Error = http2Error13;
                status2 = new Status(status2.ICustomTabsCallbackStub, "Permission denied as protocol is not secure enough to call", status2.ICustomTabsCallback);
            }
            Http2Error http2Error14 = new Http2Error("INADEQUATE_SECURITY", 12, 12, status2);
            Messages_gKt = http2Error14;
            Http2Error http2Error15 = new Http2Error("HTTP_1_1_REQUIRED", 13, 13, Status.ICustomTabsCallbackDefault);
            ToggleMessageCompanion = http2Error15;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = new Http2Error[]{http2Error2, http2Error3, http2Error4, http2Error5, http2Error6, http2Error7, http2Error8, http2Error9, http2Error10, http2Error11, http2Error12, http2Error, http2Error14, http2Error15};
            Http2Error[] http2ErrorArrValues = values();
            Http2Error[] http2ErrorArr = new Http2Error[http2ErrorArrValues[http2ErrorArrValues.length - 1].ICustomTabsCallback + 1];
            for (Http2Error http2Error16 : http2ErrorArrValues) {
                http2ErrorArr[http2Error16.ICustomTabsCallback] = http2Error16;
            }
            CoroutineDebuggingKt = http2ErrorArr;
        }

        private Http2Error(String str, int i, int i2, Status status) {
            super(str, i);
            this.ICustomTabsCallback = i2;
            StringBuilder sb = new StringBuilder("HTTP/2 error code: ");
            sb.append(name());
            String string = sb.toString();
            if (status.ICustomTabsServiceDefault != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(" (");
                sb2.append(status.ICustomTabsServiceDefault);
                sb2.append(")");
                string = sb2.toString();
            }
            this._CREATION = Objects.equal(status.ICustomTabsServiceDefault, string) ? status : new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
        }

        public static Status IsEnabledMessage(long j) {
            Http2Error[] http2ErrorArr = CoroutineDebuggingKt;
            Http2Error http2Error = (j >= ((long) http2ErrorArr.length) || j < 0) ? null : http2ErrorArr[(int) j];
            if (http2Error == null) {
                Status statusFlutterError = Status.FlutterError(WakelockPlusApiCompanion._CREATION.ICustomTabsCallbackStub._BOUNDARY);
                StringBuilder sb = new StringBuilder("Unrecognized HTTP/2 error code: ");
                sb.append(j);
                String string = sb.toString();
                return Objects.equal(statusFlutterError.ICustomTabsServiceDefault, string) ? statusFlutterError : new Status(statusFlutterError.ICustomTabsCallbackStub, string, statusFlutterError.ICustomTabsCallback);
            }
            return http2Error._CREATION;
        }
    }

    public static boolean IsEnabledMessage(String str) {
        if (str == null || 16 > str.length()) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.startsWith("application/grpc")) {
            return false;
        }
        if (lowerCase.length() == 16) {
            return true;
        }
        char cCharAt = lowerCase.charAt(16);
        return cCharAt == '+' || cCharAt == ';';
    }

    public static String FlutterError(String str, @Nullable String str2) {
        StringBuilder sb = new StringBuilder();
        if (str2 != null) {
            sb.append(str2);
            sb.append(' ');
        }
        sb.append("grpc-java-");
        sb.append(str);
        sb.append("/1.52.1");
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class GrpcBuildVersion {
        private final String FlutterError;
        private final String IsEnabledMessage;

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.IsEnabledMessage);
            sb.append(" ");
            sb.append(this.FlutterError);
            return sb.toString();
        }
    }

    public static URI ColorUtils(String str) {
        Preconditions.checkNotNull(str, "authority");
        try {
            return new URI(null, str, null, null, null);
        } catch (URISyntaxException e) {
            StringBuilder sb = new StringBuilder("Invalid authority: ");
            sb.append(str);
            throw new IllegalArgumentException(sb.toString(), e);
        }
    }

    public static String IsEnabledMessageCompanion(String str) {
        URI uriColorUtils = ColorUtils(str);
        Preconditions.checkArgument(uriColorUtils.getHost() != null, "No host in authority '%s'", str);
        Preconditions.checkArgument(uriColorUtils.getUserInfo() == null, "Userinfo must not be present on authority: '%s'", str);
        return str;
    }

    /* JADX INFO: renamed from: io.grpc.internal.GrpcUtil$3 */
    class AnonymousClass3 implements SharedResourceHolder.Resource<Executor> {
        AnonymousClass3() {
        }

        @Override // io.grpc.internal.SharedResourceHolder.Resource
        public final /* synthetic */ void FlutterError(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // io.grpc.internal.SharedResourceHolder.Resource
        public final /* synthetic */ Executor ColorUtils() {
            return Executors.newCachedThreadPool(GrpcUtil.FlutterError("grpc-default-executor-%d"));
        }

        public String toString() {
            return "grpc-default-executor";
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.GrpcUtil$4 */
    class AnonymousClass4 implements SharedResourceHolder.Resource<ScheduledExecutorService> {
        AnonymousClass4() {
        }

        @Override // io.grpc.internal.SharedResourceHolder.Resource
        public final /* synthetic */ ScheduledExecutorService ColorUtils() {
            return IsEnabledMessageCompanion();
        }

        @Override // io.grpc.internal.SharedResourceHolder.Resource
        public final /* synthetic */ void FlutterError(ScheduledExecutorService scheduledExecutorService) {
            scheduledExecutorService.shutdown();
        }

        private static ScheduledExecutorService IsEnabledMessageCompanion() {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, GrpcUtil.FlutterError("grpc-timer-%d"));
            try {
                scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
            return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
        }
    }

    public static ThreadFactory FlutterError(String str) {
        return new ThreadFactoryBuilder().setDaemon(true).setNameFormat(str).build();
    }

    /* JADX INFO: renamed from: io.grpc.internal.GrpcUtil$5 */
    class AnonymousClass5 implements Supplier<Stopwatch> {
        AnonymousClass5() {
        }

        @Override // com.google.common.base.Supplier
        public /* synthetic */ Stopwatch get() {
            return Stopwatch.createUnstarted();
        }
    }

    public static String ColorUtilsCompanion(InetSocketAddress inetSocketAddress) {
        try {
            return (String) InetSocketAddress.class.getMethod("getHostString", new Class[0]).invoke(inetSocketAddress, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    static class TimeoutMarshaller implements Metadata.AsciiMarshaller<Long> {
        @Override // io.grpc.Metadata.AsciiMarshaller
        public final /* synthetic */ String IsEnabledMessageCompanion(Long l) {
            Long l2 = l;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (l2.longValue() < 0) {
                throw new IllegalArgumentException("Timeout too small");
            }
            if (l2.longValue() < 100000000) {
                StringBuilder sb = new StringBuilder();
                sb.append(l2);
                sb.append("n");
                return sb.toString();
            }
            if (l2.longValue() < 100000000000L) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(timeUnit.toMicros(l2.longValue()));
                sb2.append("u");
                return sb2.toString();
            }
            if (l2.longValue() < 100000000000000L) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(timeUnit.toMillis(l2.longValue()));
                sb3.append("m");
                return sb3.toString();
            }
            if (l2.longValue() < 100000000000000000L) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(timeUnit.toSeconds(l2.longValue()));
                sb4.append("S");
                return sb4.toString();
            }
            if (l2.longValue() < 6000000000000000000L) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(timeUnit.toMinutes(l2.longValue()));
                sb5.append("M");
                return sb5.toString();
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(timeUnit.toHours(l2.longValue()));
            sb6.append("H");
            return sb6.toString();
        }

        TimeoutMarshaller() {
        }

        @Override // io.grpc.Metadata.AsciiMarshaller
        public final /* synthetic */ Long IsEnabledMessageCompanion(String str) {
            Preconditions.checkArgument(str.length() > 0, "empty timeout");
            Preconditions.checkArgument(str.length() <= 9, "bad timeout format");
            long j = Long.parseLong(str.substring(0, str.length() - 1));
            char cCharAt = str.charAt(str.length() - 1);
            if (cCharAt == 'H') {
                return Long.valueOf(TimeUnit.HOURS.toNanos(j));
            }
            if (cCharAt == 'M') {
                return Long.valueOf(TimeUnit.MINUTES.toNanos(j));
            }
            if (cCharAt == 'S') {
                return Long.valueOf(TimeUnit.SECONDS.toNanos(j));
            }
            if (cCharAt == 'u') {
                return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j));
            }
            if (cCharAt == 'm') {
                return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j));
            }
            if (cCharAt == 'n') {
                return Long.valueOf(j);
            }
            throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(cCharAt)));
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.GrpcUtil$6 */
    class AnonymousClass6 implements ClientTransport {
        final /* synthetic */ ClientTransport IsEnabledMessage;

        AnonymousClass6(ClientTransport clientTransport) {
            clientTransport = clientTransport;
        }

        @Override // io.grpc.internal.ClientTransport
        public final ClientStream ColorUtilsCompanion(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) {
            ClientStreamTracer.StreamInfo.Builder builderFlutterError = ClientStreamTracer.StreamInfo.FlutterError();
            builderFlutterError.ColorUtils = (CallOptions) Preconditions.checkNotNull(callOptions, "callOptions cannot be null");
            new ClientStreamTracer.StreamInfo(builderFlutterError.ColorUtils, builderFlutterError.FlutterError, builderFlutterError.ColorUtilsCompanion);
            ClientStreamTracer clientStreamTracerColorUtils = factory.ColorUtils();
            Preconditions.checkState(clientStreamTracerArr[clientStreamTracerArr.length - 1] == GrpcUtil.ICustomTabsCallbackStub, "lb tracer already assigned");
            clientStreamTracerArr[clientStreamTracerArr.length - 1] = clientStreamTracerColorUtils;
            return clientTransport.ColorUtilsCompanion(methodDescriptor, metadata, callOptions, clientStreamTracerArr);
        }

        @Override // io.grpc.internal.ClientTransport
        public final void ColorUtils(ClientTransport.PingCallback pingCallback, Executor executor) {
            clientTransport.ColorUtils(pingCallback, executor);
        }

        @Override // io.grpc.InternalWithLogId
        public final InternalLogId ColorUtils() {
            return clientTransport.ColorUtils();
        }
    }

    static void ColorUtils(StreamListener.MessageProducer messageProducer) {
        while (true) {
            InputStream inputStreamFlutterError = messageProducer.FlutterError();
            if (inputStreamFlutterError == null) {
                return;
            }
            if (inputStreamFlutterError != null) {
                try {
                    inputStreamFlutterError.close();
                } catch (IOException e) {
                    ICustomTabsServiceDefault.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e);
                }
            }
        }
    }

    public static void IsEnabledMessageCompanion(@Nullable Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            ICustomTabsServiceDefault.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e);
        }
    }

    public static void FlutterError(InputStream inputStream) throws IOException {
        while (inputStream.read(new byte[256]) != -1) {
        }
    }

    public static Status ColorUtilsCompanion(Status status) {
        Preconditions.checkArgument(status != null);
        if (!ICustomTabsService.contains(status.ICustomTabsCallbackStub)) {
            return status;
        }
        Status status2 = Status.WakelockPlusApi;
        StringBuilder sb = new StringBuilder("Inappropriate status code from control plane: ");
        sb.append(status.ICustomTabsCallbackStub);
        sb.append(" ");
        sb.append(status.ICustomTabsServiceDefault);
        String string = sb.toString();
        if (!Objects.equal(status2.ICustomTabsServiceDefault, string)) {
            status2 = new Status(status2.ICustomTabsCallbackStub, string, status2.ICustomTabsCallback);
        }
        Throwable th = status.ICustomTabsCallback;
        return Objects.equal(status2.ICustomTabsCallback, th) ? status2 : new Status(status2.ICustomTabsCallbackStub, status2.ICustomTabsServiceDefault, th);
    }

    static <T> boolean FlutterError(Iterable<T> iterable, T t) {
        if (iterable instanceof Collection) {
            try {
                return ((Collection) iterable).contains(t);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            if (Objects.equal(it.next(), t)) {
                return true;
            }
        }
        return false;
    }

    private GrpcUtil() {
    }

    public static ClientStreamTracer[] IsEnabledMessageCompanion(CallOptions callOptions, int i, boolean z) {
        List<ClientStreamTracer.Factory> list = callOptions.WakelockPlusApi;
        int size = list.size();
        ClientStreamTracer[] clientStreamTracerArr = new ClientStreamTracer[size + 1];
        ClientStreamTracer.StreamInfo.Builder builderFlutterError = ClientStreamTracer.StreamInfo.FlutterError();
        builderFlutterError.ColorUtils = (CallOptions) Preconditions.checkNotNull(callOptions, "callOptions cannot be null");
        builderFlutterError.FlutterError = i;
        builderFlutterError.ColorUtilsCompanion = z;
        new ClientStreamTracer.StreamInfo(builderFlutterError.ColorUtils, builderFlutterError.FlutterError, builderFlutterError.ColorUtilsCompanion);
        for (int i2 = 0; i2 < list.size(); i2++) {
            clientStreamTracerArr[i2] = list.get(i2).ColorUtils();
        }
        clientStreamTracerArr[size] = ICustomTabsCallbackStub;
        return clientStreamTracerArr;
    }

    @Nullable
    static ClientTransport ColorUtilsCompanion(LoadBalancer.PickResult pickResult, boolean z) {
        LoadBalancer.Subchannel subchannel = pickResult.IsEnabledMessage;
        ClientTransport clientTransportFlutterError = subchannel != null ? ((TransportProvider) subchannel.FlutterError()).FlutterError() : null;
        if (clientTransportFlutterError != null) {
            ClientStreamTracer.Factory factory = pickResult.ColorUtils;
            return factory == null ? clientTransportFlutterError : new ClientTransport() { // from class: io.grpc.internal.GrpcUtil.6
                final /* synthetic */ ClientTransport IsEnabledMessage;

                AnonymousClass6(ClientTransport clientTransportFlutterError2) {
                    clientTransport = clientTransportFlutterError2;
                }

                @Override // io.grpc.internal.ClientTransport
                public final ClientStream ColorUtilsCompanion(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) {
                    ClientStreamTracer.StreamInfo.Builder builderFlutterError = ClientStreamTracer.StreamInfo.FlutterError();
                    builderFlutterError.ColorUtils = (CallOptions) Preconditions.checkNotNull(callOptions, "callOptions cannot be null");
                    new ClientStreamTracer.StreamInfo(builderFlutterError.ColorUtils, builderFlutterError.FlutterError, builderFlutterError.ColorUtilsCompanion);
                    ClientStreamTracer clientStreamTracerColorUtils = factory.ColorUtils();
                    Preconditions.checkState(clientStreamTracerArr[clientStreamTracerArr.length - 1] == GrpcUtil.ICustomTabsCallbackStub, "lb tracer already assigned");
                    clientStreamTracerArr[clientStreamTracerArr.length - 1] = clientStreamTracerColorUtils;
                    return clientTransport.ColorUtilsCompanion(methodDescriptor, metadata, callOptions, clientStreamTracerArr);
                }

                @Override // io.grpc.internal.ClientTransport
                public final void ColorUtils(ClientTransport.PingCallback pingCallback, Executor executor) {
                    clientTransport.ColorUtils(pingCallback, executor);
                }

                @Override // io.grpc.InternalWithLogId
                public final InternalLogId ColorUtils() {
                    return clientTransport.ColorUtils();
                }
            };
        }
        if (Status.Code.OK != pickResult.IsEnabledMessageCompanion.ICustomTabsCallbackStub) {
            if (pickResult.FlutterError) {
                return new FailingClientTransport(ColorUtilsCompanion(pickResult.IsEnabledMessageCompanion), ClientStreamListener.RpcProgress.DROPPED);
            }
            if (!z) {
                return new FailingClientTransport(ColorUtilsCompanion(pickResult.IsEnabledMessageCompanion), ClientStreamListener.RpcProgress.PROCESSED);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static io.grpc.Status FlutterError(int r3) {
        /*
            r0 = 100
            if (r3 < r0) goto L8
            r0 = 200(0xc8, float:2.8E-43)
            if (r3 < r0) goto L32
        L8:
            r0 = 400(0x190, float:5.6E-43)
            if (r3 == r0) goto L32
            r0 = 401(0x191, float:5.62E-43)
            if (r3 == r0) goto L2f
            r0 = 403(0x193, float:5.65E-43)
            if (r3 == r0) goto L2c
            r0 = 404(0x194, float:5.66E-43)
            if (r3 == r0) goto L29
            r0 = 429(0x1ad, float:6.01E-43)
            if (r3 == r0) goto L26
            r0 = 431(0x1af, float:6.04E-43)
            if (r3 == r0) goto L32
            switch(r3) {
                case 502: goto L26;
                case 503: goto L26;
                case 504: goto L26;
                default: goto L23;
            }
        L23:
            io.grpc.Status$Code r0 = io.grpc.Status.Code.UNKNOWN
            goto L34
        L26:
            io.grpc.Status$Code r0 = io.grpc.Status.Code.UNAVAILABLE
            goto L34
        L29:
            io.grpc.Status$Code r0 = io.grpc.Status.Code.UNIMPLEMENTED
            goto L34
        L2c:
            io.grpc.Status$Code r0 = io.grpc.Status.Code.PERMISSION_DENIED
            goto L34
        L2f:
            io.grpc.Status$Code r0 = io.grpc.Status.Code.UNAUTHENTICATED
            goto L34
        L32:
            io.grpc.Status$Code r0 = io.grpc.Status.Code.INTERNAL
        L34:
            java.util.List r1 = io.grpc.Status.IsEnabledMessage()
            int r0 = r0._BOUNDARY
            java.lang.Object r0 = r1.get(r0)
            io.grpc.Status r0 = (io.grpc.Status) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "HTTP status code "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r1 = r0.ICustomTabsServiceDefault
            boolean r1 = com.google.common.base.Objects.equal(r1, r3)
            if (r1 == 0) goto L57
            return r0
        L57:
            io.grpc.Status r1 = new io.grpc.Status
            io.grpc.Status$Code r2 = r0.ICustomTabsCallbackStub
            java.lang.Throwable r0 = r0.ICustomTabsCallback
            r1.<init>(r2, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.GrpcUtil.FlutterError(int):io.grpc.Status");
    }
}
