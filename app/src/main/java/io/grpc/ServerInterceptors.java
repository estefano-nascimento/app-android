package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.MethodDescriptor;
import io.grpc.ServerCall;
import java.io.BufferedInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerInterceptors {
    private ServerInterceptors() {
    }

    /* JADX INFO: renamed from: io.grpc.ServerInterceptors$1, reason: invalid class name */
    class AnonymousClass1 implements MethodDescriptor.Marshaller<InputStream> {
        AnonymousClass1() {
        }

        @Override // io.grpc.MethodDescriptor.Marshaller
        public final /* bridge */ /* synthetic */ InputStream FlutterError(InputStream inputStream) {
            return inputStream;
        }

        @Override // io.grpc.MethodDescriptor.Marshaller
        public final /* synthetic */ InputStream ColorUtils(InputStream inputStream) {
            if (inputStream.markSupported()) {
                return inputStream;
            }
            if (inputStream instanceof KnownLength) {
                return new KnownLengthBufferedInputStream(inputStream);
            }
            return new BufferedInputStream(inputStream);
        }
    }

    static final class KnownLengthBufferedInputStream extends BufferedInputStream implements KnownLength {
        public KnownLengthBufferedInputStream(InputStream inputStream) {
            super(inputStream);
        }
    }

    static final class InterceptCallHandler<ReqT, RespT> implements ServerCallHandler<ReqT, RespT> {
        private final ServerCallHandler<ReqT, RespT> ColorUtils;
        private final ServerInterceptor FlutterError;

        public static <ReqT, RespT> InterceptCallHandler<ReqT, RespT> FlutterError(ServerInterceptor serverInterceptor, ServerCallHandler<ReqT, RespT> serverCallHandler) {
            return new InterceptCallHandler<>(serverInterceptor, serverCallHandler);
        }

        private InterceptCallHandler(ServerInterceptor serverInterceptor, ServerCallHandler<ReqT, RespT> serverCallHandler) {
            this.FlutterError = (ServerInterceptor) Preconditions.checkNotNull(serverInterceptor, "interceptor");
            this.ColorUtils = serverCallHandler;
        }

        @Override // io.grpc.ServerCallHandler
        public final ServerCall.Listener<ReqT> IsEnabledMessageCompanion(ServerCall<ReqT, RespT> serverCall, Metadata metadata) {
            return this.FlutterError.ColorUtils(serverCall, metadata, this.ColorUtils);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [WRespT, WReqT] */
    /* JADX INFO: renamed from: io.grpc.ServerInterceptors$2, reason: invalid class name */
    class AnonymousClass2<WReqT, WRespT> implements ServerCallHandler<WReqT, WRespT> {
        final /* synthetic */ MethodDescriptor ColorUtils;
        final /* synthetic */ MethodDescriptor IsEnabledMessage;
        final /* synthetic */ ServerCallHandler IsEnabledMessageCompanion;

        @Override // io.grpc.ServerCallHandler
        public final ServerCall.Listener<WReqT> IsEnabledMessageCompanion(final ServerCall<WReqT, WRespT> serverCall, Metadata metadata) {
            final ServerCall.Listener listenerIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(new PartialForwardingServerCall<OReqT, ORespT>() { // from class: io.grpc.ServerInterceptors.2.1
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // io.grpc.ServerCall
                public final void IsEnabledMessageCompanion(ORespT orespt) {
                    serverCall.IsEnabledMessageCompanion(AnonymousClass2.this.IsEnabledMessage.FlutterError.ColorUtils(AnonymousClass2.this.ColorUtils.FlutterError.FlutterError((RespT) orespt)));
                }

                @Override // io.grpc.ServerCall
                public final MethodDescriptor<OReqT, ORespT> Messages_gKt() {
                    return AnonymousClass2.this.ColorUtils;
                }

                @Override // io.grpc.PartialForwardingServerCall
                protected final ServerCall<WReqT, WRespT> ColorUtilsCompanion() {
                    return serverCall;
                }
            }, metadata);
            return new PartialForwardingServerCallListener<WReqT>() { // from class: io.grpc.ServerInterceptors.2.2
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // io.grpc.ServerCall.Listener
                public final void FlutterError(WReqT wreqt) {
                    listenerIsEnabledMessageCompanion.FlutterError(AnonymousClass2.this.ColorUtils.IsEnabledMessage.ColorUtils(AnonymousClass2.this.IsEnabledMessage.IsEnabledMessage.FlutterError((ReqT) wreqt)));
                }

                @Override // io.grpc.PartialForwardingServerCallListener
                protected final ServerCall.Listener<OReqT> IsEnabledMessage() {
                    return listenerIsEnabledMessageCompanion;
                }
            };
        }
    }
}
