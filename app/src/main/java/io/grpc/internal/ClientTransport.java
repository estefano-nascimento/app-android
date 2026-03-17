package io.grpc.internal;

import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.InternalChannelz;
import io.grpc.InternalInstrumented;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public interface ClientTransport extends InternalInstrumented<InternalChannelz.SocketStats> {

    public interface PingCallback {
        void IsEnabledMessageCompanion();
    }

    void ColorUtils(PingCallback pingCallback, Executor executor);

    ClientStream ColorUtilsCompanion(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr);
}
