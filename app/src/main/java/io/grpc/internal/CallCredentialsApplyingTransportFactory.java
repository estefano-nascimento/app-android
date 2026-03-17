package io.grpc.internal;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.CallCredentials;
import io.grpc.CallOptions;
import io.grpc.ChannelLogger;
import io.grpc.ClientStreamTracer;
import io.grpc.CompositeCallCredentials;
import io.grpc.InternalMayRequireSpecificExecutor;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientTransportFactory;
import io.grpc.internal.MetadataApplierImpl;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
final class CallCredentialsApplyingTransportFactory implements ClientTransportFactory {
    private final ClientTransportFactory ColorUtils;
    private final Executor FlutterError;
    private final CallCredentials IsEnabledMessage;

    CallCredentialsApplyingTransportFactory(ClientTransportFactory clientTransportFactory, CallCredentials callCredentials, Executor executor) {
        this.ColorUtils = (ClientTransportFactory) Preconditions.checkNotNull(clientTransportFactory, "delegate");
        this.IsEnabledMessage = callCredentials;
        this.FlutterError = (Executor) Preconditions.checkNotNull(executor, "appExecutor");
    }

    @Override // io.grpc.internal.ClientTransportFactory
    public final ConnectionClientTransport IsEnabledMessage(SocketAddress socketAddress, ClientTransportFactory.ClientTransportOptions clientTransportOptions, ChannelLogger channelLogger) {
        return new CallCredentialsApplyingTransport(this.ColorUtils.IsEnabledMessage(socketAddress, clientTransportOptions, channelLogger), clientTransportOptions.FlutterError);
    }

    @Override // io.grpc.internal.ClientTransportFactory
    public final ScheduledExecutorService IsEnabledMessage() {
        return this.ColorUtils.IsEnabledMessage();
    }

    @Override // io.grpc.internal.ClientTransportFactory, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ColorUtils.close();
    }

    class CallCredentialsApplyingTransport extends ForwardingConnectionClientTransport {
        private final ConnectionClientTransport ColorUtils;
        private final String IsEnabledMessage;
        private Status ToggleMessage;
        private volatile Status WakelockPlusApi;
        private Status WakelockPlusApiCompanion;
        private final AtomicInteger FlutterError = new AtomicInteger(C.RATE_UNSET_INT);
        private final MetadataApplierImpl.MetadataApplierListener IsEnabledMessageCompanion = new MetadataApplierImpl.MetadataApplierListener() { // from class: io.grpc.internal.CallCredentialsApplyingTransportFactory.CallCredentialsApplyingTransport.1
            @Override // io.grpc.internal.MetadataApplierImpl.MetadataApplierListener
            public final void ColorUtils() {
                if (CallCredentialsApplyingTransport.this.FlutterError.decrementAndGet() == 0) {
                    CallCredentialsApplyingTransport.IsEnabledMessageCompanion(CallCredentialsApplyingTransport.this);
                }
            }
        };

        CallCredentialsApplyingTransport(ConnectionClientTransport connectionClientTransport, String str) {
            this.ColorUtils = (ConnectionClientTransport) Preconditions.checkNotNull(connectionClientTransport, "delegate");
            this.IsEnabledMessage = (String) Preconditions.checkNotNull(str, "authority");
        }

        @Override // io.grpc.internal.ForwardingConnectionClientTransport, io.grpc.internal.ManagedClientTransport
        public final void IsEnabledMessage(Status status) {
            Preconditions.checkNotNull(status, "status");
            synchronized (this) {
                if (this.FlutterError.get() < 0) {
                    this.WakelockPlusApi = status;
                    this.FlutterError.addAndGet(Integer.MAX_VALUE);
                    if (this.FlutterError.get() != 0) {
                        this.WakelockPlusApiCompanion = status;
                    } else {
                        super.IsEnabledMessage(status);
                    }
                }
            }
        }

        @Override // io.grpc.internal.ForwardingConnectionClientTransport, io.grpc.internal.ManagedClientTransport
        public final void FlutterError(Status status) {
            Preconditions.checkNotNull(status, "status");
            synchronized (this) {
                if (this.FlutterError.get() < 0) {
                    this.WakelockPlusApi = status;
                    this.FlutterError.addAndGet(Integer.MAX_VALUE);
                } else if (this.ToggleMessage != null) {
                    return;
                }
                if (this.FlutterError.get() != 0) {
                    this.ToggleMessage = status;
                } else {
                    super.FlutterError(status);
                }
            }
        }

        static /* synthetic */ void IsEnabledMessageCompanion(CallCredentialsApplyingTransport callCredentialsApplyingTransport) {
            synchronized (callCredentialsApplyingTransport) {
                if (callCredentialsApplyingTransport.FlutterError.get() != 0) {
                    return;
                }
                Status status = callCredentialsApplyingTransport.WakelockPlusApiCompanion;
                Status status2 = callCredentialsApplyingTransport.ToggleMessage;
                callCredentialsApplyingTransport.WakelockPlusApiCompanion = null;
                callCredentialsApplyingTransport.ToggleMessage = null;
                if (status != null) {
                    super.IsEnabledMessage(status);
                }
                if (status2 != null) {
                    super.FlutterError(status2);
                }
            }
        }

        @Override // io.grpc.internal.ForwardingConnectionClientTransport, io.grpc.internal.ClientTransport
        public final ClientStream ColorUtilsCompanion(final MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, final CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) {
            Executor executor;
            CallCredentials compositeCallCredentials = callOptions.IsEnabledMessageCompanion;
            if (compositeCallCredentials == null) {
                compositeCallCredentials = CallCredentialsApplyingTransportFactory.this.IsEnabledMessage;
            } else if (CallCredentialsApplyingTransportFactory.this.IsEnabledMessage != null) {
                compositeCallCredentials = new CompositeCallCredentials(CallCredentialsApplyingTransportFactory.this.IsEnabledMessage, compositeCallCredentials);
            }
            if (compositeCallCredentials != null) {
                MetadataApplierImpl metadataApplierImpl = new MetadataApplierImpl(this.ColorUtils, methodDescriptor, metadata, callOptions, this.IsEnabledMessageCompanion, clientStreamTracerArr);
                if (this.FlutterError.incrementAndGet() > 0) {
                    this.IsEnabledMessageCompanion.ColorUtils();
                    return new FailingClientStream(this.WakelockPlusApi, clientStreamTracerArr);
                }
                CallCredentials.RequestInfo requestInfo = new CallCredentials.RequestInfo() { // from class: io.grpc.internal.CallCredentialsApplyingTransportFactory.CallCredentialsApplyingTransport.2
                };
                try {
                    if (!(compositeCallCredentials instanceof InternalMayRequireSpecificExecutor) || !((InternalMayRequireSpecificExecutor) compositeCallCredentials).ColorUtils() || callOptions.Messages_gKt == null) {
                        executor = CallCredentialsApplyingTransportFactory.this.FlutterError;
                    } else {
                        executor = callOptions.Messages_gKt;
                    }
                    compositeCallCredentials.applyRequestMetadata(requestInfo, executor, metadataApplierImpl);
                } catch (Throwable th) {
                    Status status = Status._BOUNDARY;
                    if (!Objects.equal(status.ICustomTabsServiceDefault, "Credentials should use fail() instead of throwing exceptions")) {
                        status = new Status(status.ICustomTabsCallbackStub, "Credentials should use fail() instead of throwing exceptions", status.ICustomTabsCallback);
                    }
                    if (!Objects.equal(status.ICustomTabsCallback, th)) {
                        status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th);
                    }
                    metadataApplierImpl.IsEnabledMessageCompanion(status);
                }
                return metadataApplierImpl.ColorUtilsCompanion();
            }
            if (this.FlutterError.get() >= 0) {
                return new FailingClientStream(this.WakelockPlusApi, clientStreamTracerArr);
            }
            return this.ColorUtils.ColorUtilsCompanion(methodDescriptor, metadata, callOptions, clientStreamTracerArr);
        }

        @Override // io.grpc.internal.ForwardingConnectionClientTransport
        protected final ConnectionClientTransport IsEnabledMessage() {
            return this.ColorUtils;
        }
    }
}
