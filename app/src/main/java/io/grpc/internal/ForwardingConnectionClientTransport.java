package io.grpc.internal;

import com.google.common.base.MoreObjects;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.InternalLogId;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientTransport;
import io.grpc.internal.ManagedClientTransport;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
abstract class ForwardingConnectionClientTransport implements ConnectionClientTransport {
    protected abstract ConnectionClientTransport IsEnabledMessage();

    ForwardingConnectionClientTransport() {
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final Runnable IsEnabledMessageCompanion(ManagedClientTransport.Listener listener) {
        return IsEnabledMessage().IsEnabledMessageCompanion(listener);
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public void IsEnabledMessage(Status status) {
        IsEnabledMessage().IsEnabledMessage(status);
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public void FlutterError(Status status) {
        IsEnabledMessage().FlutterError(status);
    }

    @Override // io.grpc.internal.ClientTransport
    public ClientStream ColorUtilsCompanion(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) {
        return IsEnabledMessage().ColorUtilsCompanion(methodDescriptor, metadata, callOptions, clientStreamTracerArr);
    }

    @Override // io.grpc.internal.ClientTransport
    public final void ColorUtils(ClientTransport.PingCallback pingCallback, Executor executor) {
        IsEnabledMessage().ColorUtils(pingCallback, executor);
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        return IsEnabledMessage().ColorUtils();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", IsEnabledMessage()).toString();
    }
}
