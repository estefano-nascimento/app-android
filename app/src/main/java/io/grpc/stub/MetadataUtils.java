package io.grpc.stub;

import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ClientCall;
import io.grpc.ClientInterceptor;
import io.grpc.ForwardingClientCall;
import io.grpc.ForwardingClientCallListener;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class MetadataUtils {
    private MetadataUtils() {
    }

    static final class HeaderAttachingClientInterceptor implements ClientInterceptor {
        private final Metadata ColorUtils;

        @Override // io.grpc.ClientInterceptor
        public final <ReqT, RespT> ClientCall<ReqT, RespT> ColorUtilsCompanion(MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions, Channel channel) {
            return new HeaderAttachingClientCall(channel.ColorUtils(methodDescriptor, callOptions));
        }

        final class HeaderAttachingClientCall<ReqT, RespT> extends ForwardingClientCall.SimpleForwardingClientCall<ReqT, RespT> {
            HeaderAttachingClientCall(ClientCall<ReqT, RespT> clientCall) {
                super(clientCall);
            }

            @Override // io.grpc.ForwardingClientCall, io.grpc.ClientCall
            public final void start(ClientCall.Listener<RespT> listener, Metadata metadata) {
                metadata.IsEnabledMessage(HeaderAttachingClientInterceptor.this.ColorUtils);
                super.start(listener, metadata);
            }
        }
    }

    static final class MetadataCapturingClientInterceptor implements ClientInterceptor {
        final AtomicReference<Metadata> FlutterError;
        final AtomicReference<Metadata> IsEnabledMessage;

        @Override // io.grpc.ClientInterceptor
        public final <ReqT, RespT> ClientCall<ReqT, RespT> ColorUtilsCompanion(MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions, Channel channel) {
            return new MetadataCapturingClientCall(channel.ColorUtils(methodDescriptor, callOptions));
        }

        final class MetadataCapturingClientCall<ReqT, RespT> extends ForwardingClientCall.SimpleForwardingClientCall<ReqT, RespT> {
            MetadataCapturingClientCall(ClientCall<ReqT, RespT> clientCall) {
                super(clientCall);
            }

            @Override // io.grpc.ForwardingClientCall, io.grpc.ClientCall
            public final void start(ClientCall.Listener<RespT> listener, Metadata metadata) {
                MetadataCapturingClientInterceptor.this.FlutterError.set(null);
                MetadataCapturingClientInterceptor.this.IsEnabledMessage.set(null);
                super.start(new MetadataCapturingClientCallListener(listener), metadata);
            }

            final class MetadataCapturingClientCallListener extends ForwardingClientCallListener.SimpleForwardingClientCallListener<RespT> {
                MetadataCapturingClientCallListener(ClientCall.Listener<RespT> listener) {
                    super(listener);
                }

                @Override // io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener, io.grpc.ForwardingClientCallListener, io.grpc.PartialForwardingClientCallListener, io.grpc.ClientCall.Listener
                public final void onHeaders(Metadata metadata) {
                    MetadataCapturingClientInterceptor.this.FlutterError.set(metadata);
                    super.onHeaders(metadata);
                }

                @Override // io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener, io.grpc.ForwardingClientCallListener, io.grpc.PartialForwardingClientCallListener, io.grpc.ClientCall.Listener
                public final void onClose(Status status, Metadata metadata) {
                    MetadataCapturingClientInterceptor.this.IsEnabledMessage.set(metadata);
                    super.onClose(status, metadata);
                }
            }
        }
    }
}
