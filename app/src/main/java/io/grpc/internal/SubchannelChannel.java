package io.grpc.internal;

import com.google.common.base.Objects;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ClientCall;
import io.grpc.ClientStreamTracer;
import io.grpc.Context;
import io.grpc.InternalConfigSelector;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientCallImpl;
import io.grpc.internal.ClientStreamListener;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
final class SubchannelChannel extends Channel {
    static final Status ColorUtils;
    static final Status ColorUtilsCompanion;
    private static final FailingClientTransport IsEnabledMessageCompanion;
    private final AtomicReference<InternalConfigSelector> FlutterError;
    private final CallTracer IsEnabledMessage;
    private final InternalSubchannel Messages_gKt;
    private final Executor ToggleMessage;
    private final ScheduledExecutorService WakelockPlusApi;
    private final ClientCallImpl.ClientStreamProvider WakelockPlusApiCompanion;

    static {
        Status status = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status.ICustomTabsServiceDefault, "Subchannel is NOT READY")) {
            status = new Status(status.ICustomTabsCallbackStub, "Subchannel is NOT READY", status.ICustomTabsCallback);
        }
        ColorUtils = status;
        Status status2 = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status2.ICustomTabsServiceDefault, "wait-for-ready RPC is not supported on Subchannel.asChannel()")) {
            status2 = new Status(status2.ICustomTabsCallbackStub, "wait-for-ready RPC is not supported on Subchannel.asChannel()", status2.ICustomTabsCallback);
        }
        ColorUtilsCompanion = status2;
        IsEnabledMessageCompanion = new FailingClientTransport(status, ClientStreamListener.RpcProgress.MISCARRIED);
    }

    /* JADX INFO: renamed from: io.grpc.internal.SubchannelChannel$1, reason: invalid class name */
    class AnonymousClass1 implements ClientCallImpl.ClientStreamProvider {
        final /* synthetic */ SubchannelChannel FlutterError;

        @Override // io.grpc.internal.ClientCallImpl.ClientStreamProvider
        public final ClientStream ColorUtils(MethodDescriptor<?, ?> methodDescriptor, CallOptions callOptions, Metadata metadata, Context context) {
            ClientTransport clientTransport = this.FlutterError.Messages_gKt.ColorUtilsCompanion;
            if (clientTransport == null) {
                clientTransport = SubchannelChannel.IsEnabledMessageCompanion;
            }
            ClientStreamTracer[] clientStreamTracerArrIsEnabledMessageCompanion = GrpcUtil.IsEnabledMessageCompanion(callOptions, 0, false);
            Context contextFlutterError = context.FlutterError();
            try {
                return clientTransport.ColorUtilsCompanion(methodDescriptor, metadata, callOptions, clientStreamTracerArrIsEnabledMessageCompanion);
            } finally {
                context.IsEnabledMessageCompanion(contextFlutterError);
            }
        }
    }

    @Override // io.grpc.Channel
    public final String FlutterError() {
        return this.Messages_gKt.ColorUtils;
    }

    @Override // io.grpc.Channel
    public final <RequestT, ResponseT> ClientCall<RequestT, ResponseT> ColorUtils(MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
        Executor executor;
        if (callOptions.Messages_gKt == null) {
            executor = this.ToggleMessage;
        } else {
            executor = callOptions.Messages_gKt;
        }
        final Executor executor2 = executor;
        if (Boolean.TRUE.equals(callOptions.ToggleMessage)) {
            return new ClientCall<RequestT, ResponseT>() { // from class: io.grpc.internal.SubchannelChannel.2
                @Override // io.grpc.ClientCall
                public void cancel(String str, Throwable th) {
                }

                @Override // io.grpc.ClientCall
                public void halfClose() {
                }

                @Override // io.grpc.ClientCall
                public void request(int i) {
                }

                @Override // io.grpc.ClientCall
                public void sendMessage(RequestT requestt) {
                }

                @Override // io.grpc.ClientCall
                public void start(final ClientCall.Listener<ResponseT> listener, Metadata metadata) {
                    executor2.execute(new Runnable() { // from class: io.grpc.internal.SubchannelChannel.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            listener.onClose(SubchannelChannel.ColorUtilsCompanion, new Metadata());
                        }
                    });
                }
            };
        }
        CallOptions callOptionsFlutterError = callOptions.FlutterError(GrpcUtil.ColorUtils, Boolean.TRUE);
        ClientCallImpl.ClientStreamProvider clientStreamProvider = this.WakelockPlusApiCompanion;
        ScheduledExecutorService scheduledExecutorService = this.WakelockPlusApi;
        CallTracer callTracer = this.IsEnabledMessage;
        this.FlutterError.get();
        return new ClientCallImpl(methodDescriptor, executor2, callOptionsFlutterError, clientStreamProvider, scheduledExecutorService, callTracer);
    }
}
