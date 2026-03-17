package io.grpc;

import com.appsflyer.AppsFlyerProperties;
import com.google.common.base.Preconditions;
import io.grpc.ClientCall;
import io.grpc.MethodDescriptor;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ClientInterceptors {
    private static final ClientCall<Object, Object> ColorUtils = new ClientCall<Object, Object>() { // from class: io.grpc.ClientInterceptors.2
        @Override // io.grpc.ClientCall
        public void cancel(String str, Throwable th) {
        }

        @Override // io.grpc.ClientCall
        public void halfClose() {
        }

        @Override // io.grpc.ClientCall
        public boolean isReady() {
            return false;
        }

        @Override // io.grpc.ClientCall
        public void request(int i) {
        }

        @Override // io.grpc.ClientCall
        public void sendMessage(Object obj) {
        }

        @Override // io.grpc.ClientCall
        public void start(ClientCall.Listener<Object> listener, Metadata metadata) {
        }
    };

    /* JADX INFO: loaded from: classes10.dex */
    public static abstract class CheckedForwardingClientCall<ReqT, RespT> extends ForwardingClientCall<ReqT, RespT> {
    }

    private ClientInterceptors() {
    }

    public static Channel IsEnabledMessageCompanion(Channel channel, ClientInterceptor... clientInterceptorArr) {
        return ColorUtils(channel, Arrays.asList(clientInterceptorArr));
    }

    public static Channel ColorUtils(Channel channel, List<? extends ClientInterceptor> list) {
        Preconditions.checkNotNull(channel, AppsFlyerProperties.CHANNEL);
        Iterator<? extends ClientInterceptor> it = list.iterator();
        while (it.hasNext()) {
            channel = new InterceptorChannel(channel, it.next(), (byte) 0);
        }
        return channel;
    }

    static class InterceptorChannel extends Channel {
        private final ClientInterceptor ColorUtilsCompanion;
        private final Channel IsEnabledMessage;

        /* synthetic */ InterceptorChannel(Channel channel, ClientInterceptor clientInterceptor, byte b) {
            this(channel, clientInterceptor);
        }

        private InterceptorChannel(Channel channel, ClientInterceptor clientInterceptor) {
            this.IsEnabledMessage = channel;
            this.ColorUtilsCompanion = (ClientInterceptor) Preconditions.checkNotNull(clientInterceptor, "interceptor");
        }

        @Override // io.grpc.Channel
        public final <ReqT, RespT> ClientCall<ReqT, RespT> ColorUtils(MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions) {
            return this.ColorUtilsCompanion.ColorUtilsCompanion(methodDescriptor, callOptions, this.IsEnabledMessage);
        }

        @Override // io.grpc.Channel
        public final String FlutterError() {
            return this.IsEnabledMessage.FlutterError();
        }
    }

    /* JADX INFO: renamed from: io.grpc.ClientInterceptors$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes10.dex */
    class AnonymousClass1 implements ClientInterceptor {
        final /* synthetic */ MethodDescriptor.Marshaller ColorUtilsCompanion;
        final /* synthetic */ ClientInterceptor IsEnabledMessage;
        final /* synthetic */ MethodDescriptor.Marshaller IsEnabledMessageCompanion;

        @Override // io.grpc.ClientInterceptor
        public final <ReqT, RespT> ClientCall<ReqT, RespT> ColorUtilsCompanion(final MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions, Channel channel) {
            MethodDescriptor.Marshaller<ReqT> marshaller = this.IsEnabledMessageCompanion;
            MethodDescriptor.Marshaller<RespT> marshaller2 = this.ColorUtilsCompanion;
            MethodDescriptor.Builder builderIsEnabledMessage = MethodDescriptor.IsEnabledMessage();
            builderIsEnabledMessage.IsEnabledMessage = marshaller;
            builderIsEnabledMessage.FlutterError = marshaller2;
            builderIsEnabledMessage.ToggleMessageCompanion = methodDescriptor.ToggleMessage;
            builderIsEnabledMessage.IsEnabledMessageCompanion = methodDescriptor.ColorUtils;
            boolean z = methodDescriptor.IsEnabledMessageCompanion;
            builderIsEnabledMessage.ColorUtilsCompanion = z;
            if (!z) {
                builderIsEnabledMessage.ColorUtils = false;
            }
            boolean z2 = methodDescriptor.ColorUtilsCompanion;
            builderIsEnabledMessage.ColorUtils = z2;
            if (z2) {
                builderIsEnabledMessage.ColorUtilsCompanion = true;
            }
            builderIsEnabledMessage.Messages_gKt = methodDescriptor.WakelockPlusApi;
            builderIsEnabledMessage.ToggleMessage = methodDescriptor.ToggleMessageCompanion;
            final ClientCall<ReqT, RespT> clientCallColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(builderIsEnabledMessage.IsEnabledMessageCompanion(), callOptions, channel);
            return new PartialForwardingClientCall<ReqT, RespT>() { // from class: io.grpc.ClientInterceptors.1.1
                @Override // io.grpc.ClientCall
                public void start(final ClientCall.Listener<RespT> listener, Metadata metadata) {
                    clientCallColorUtilsCompanion.start(new PartialForwardingClientCallListener<WRespT>() { // from class: io.grpc.ClientInterceptors.1.1.1
                        @Override // io.grpc.ClientCall.Listener
                        public void onMessage(WRespT wrespt) {
                            listener.onMessage(methodDescriptor.FlutterError.ColorUtils(AnonymousClass1.this.ColorUtilsCompanion.FlutterError(wrespt)));
                        }

                        @Override // io.grpc.PartialForwardingClientCallListener
                        protected final ClientCall.Listener<?> IsEnabledMessageCompanion() {
                            return listener;
                        }
                    }, metadata);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.grpc.ClientCall
                public void sendMessage(ReqT reqt) {
                    clientCallColorUtilsCompanion.sendMessage(AnonymousClass1.this.IsEnabledMessageCompanion.ColorUtils(methodDescriptor.IsEnabledMessage.FlutterError(reqt)));
                }

                @Override // io.grpc.PartialForwardingClientCall
                protected ClientCall<?, ?> delegate() {
                    return clientCallColorUtilsCompanion;
                }
            };
        }
    }
}
