package io.grpc.internal;

import com.google.common.base.Preconditions;
import com.google.firebase.messaging.Constants;
import io.grpc.ClientStreamTracer;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;

/* JADX INFO: loaded from: classes5.dex */
public final class FailingClientStream extends NoopClientStream {
    private final Status ColorUtilsCompanion;
    private final ClientStreamTracer[] FlutterError;
    private boolean IsEnabledMessage;
    private final ClientStreamListener.RpcProgress IsEnabledMessageCompanion;

    public FailingClientStream(Status status, ClientStreamTracer[] clientStreamTracerArr) {
        this(status, ClientStreamListener.RpcProgress.PROCESSED, clientStreamTracerArr);
    }

    public FailingClientStream(Status status, ClientStreamListener.RpcProgress rpcProgress, ClientStreamTracer[] clientStreamTracerArr) {
        Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "error must not be OK");
        this.ColorUtilsCompanion = status;
        this.IsEnabledMessageCompanion = rpcProgress;
        this.FlutterError = clientStreamTracerArr;
    }

    @Override // io.grpc.internal.NoopClientStream, io.grpc.internal.ClientStream
    public final void FlutterError(ClientStreamListener clientStreamListener) {
        Preconditions.checkState(!this.IsEnabledMessage, "already started");
        this.IsEnabledMessage = true;
        for (ClientStreamTracer clientStreamTracer : this.FlutterError) {
            clientStreamTracer.ColorUtilsCompanion(this.ColorUtilsCompanion);
        }
        clientStreamListener.ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, new Metadata());
    }

    @Override // io.grpc.internal.NoopClientStream, io.grpc.internal.ClientStream
    public final void ColorUtils(InsightBuilder insightBuilder) {
        insightBuilder.IsEnabledMessageCompanion(Constants.IPC_BUNDLE_KEY_SEND_ERROR, this.ColorUtilsCompanion).IsEnabledMessageCompanion("progress", this.IsEnabledMessageCompanion);
    }
}
