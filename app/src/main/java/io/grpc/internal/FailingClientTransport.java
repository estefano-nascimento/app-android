package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.InternalLogId;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.ClientTransport;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
class FailingClientTransport implements ClientTransport {
    private final ClientStreamListener.RpcProgress ColorUtils;
    final Status ColorUtilsCompanion;

    FailingClientTransport(Status status, ClientStreamListener.RpcProgress rpcProgress) {
        Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "error must not be OK");
        this.ColorUtilsCompanion = status;
        this.ColorUtils = rpcProgress;
    }

    @Override // io.grpc.internal.ClientTransport
    public final ClientStream ColorUtilsCompanion(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) {
        return new FailingClientStream(this.ColorUtilsCompanion, this.ColorUtils, clientStreamTracerArr);
    }

    @Override // io.grpc.internal.ClientTransport
    public final void ColorUtils(final ClientTransport.PingCallback pingCallback, Executor executor) {
        executor.execute(new Runnable() { // from class: io.grpc.internal.FailingClientTransport.1
            @Override // java.lang.Runnable
            public void run() {
                ClientTransport.PingCallback pingCallback2 = pingCallback;
                new StatusException(FailingClientTransport.this.ColorUtilsCompanion);
                pingCallback2.IsEnabledMessageCompanion();
            }
        });
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        throw new UnsupportedOperationException("Not a real transport");
    }
}
