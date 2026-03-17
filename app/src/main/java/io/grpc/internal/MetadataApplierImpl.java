package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.CallCredentials;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.Context;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class MetadataApplierImpl extends CallCredentials.MetadataApplier {
    private final ClientTransport ArtificialStackFrames;
    DelayedStream ColorUtils;
    private final CallOptions FlutterError;
    boolean IsEnabledMessage;
    private final MetadataApplierListener IsEnabledMessageCompanion;
    private final Metadata Messages_gKt;
    private final ClientStreamTracer[] ToggleMessage;

    @Nullable
    private ClientStream ToggleMessageCompanion;
    private final MethodDescriptor<?, ?> WakelockPlusApi;
    private final Object WakelockPlusApiCompanion = new Object();
    private final Context ColorUtilsCompanion = Context.IsEnabledMessage();

    public interface MetadataApplierListener {
        void ColorUtils();
    }

    MetadataApplierImpl(ClientTransport clientTransport, MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, MetadataApplierListener metadataApplierListener, ClientStreamTracer[] clientStreamTracerArr) {
        this.ArtificialStackFrames = clientTransport;
        this.WakelockPlusApi = methodDescriptor;
        this.Messages_gKt = metadata;
        this.FlutterError = callOptions;
        this.IsEnabledMessageCompanion = metadataApplierListener;
        this.ToggleMessage = clientStreamTracerArr;
    }

    @Override // io.grpc.CallCredentials.MetadataApplier
    public final void ColorUtilsCompanion(Metadata metadata) {
        Preconditions.checkState(!this.IsEnabledMessage, "apply() or fail() already called");
        Preconditions.checkNotNull(metadata, "headers");
        this.Messages_gKt.IsEnabledMessage(metadata);
        Context contextFlutterError = this.ColorUtilsCompanion.FlutterError();
        try {
            ClientStream clientStreamColorUtilsCompanion = this.ArtificialStackFrames.ColorUtilsCompanion(this.WakelockPlusApi, this.Messages_gKt, this.FlutterError, this.ToggleMessage);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(contextFlutterError);
            FlutterError(clientStreamColorUtilsCompanion);
        } catch (Throwable th) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(contextFlutterError);
            throw th;
        }
    }

    private void FlutterError(ClientStream clientStream) {
        boolean z;
        Preconditions.checkState(!this.IsEnabledMessage, "already finalized");
        this.IsEnabledMessage = true;
        synchronized (this.WakelockPlusApiCompanion) {
            if (this.ToggleMessageCompanion == null) {
                this.ToggleMessageCompanion = clientStream;
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            this.IsEnabledMessageCompanion.ColorUtils();
            return;
        }
        Preconditions.checkState(this.ColorUtils != null, "delayedStream is null");
        Runnable runnableFlutterError = this.ColorUtils.FlutterError(clientStream);
        if (runnableFlutterError != null) {
            runnableFlutterError.run();
        }
        this.IsEnabledMessageCompanion.ColorUtils();
    }

    final ClientStream ColorUtilsCompanion() {
        synchronized (this.WakelockPlusApiCompanion) {
            ClientStream clientStream = this.ToggleMessageCompanion;
            if (clientStream != null) {
                return clientStream;
            }
            DelayedStream delayedStream = new DelayedStream();
            this.ColorUtils = delayedStream;
            this.ToggleMessageCompanion = delayedStream;
            return delayedStream;
        }
    }

    @Override // io.grpc.CallCredentials.MetadataApplier
    public final void IsEnabledMessageCompanion(Status status) {
        Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "Cannot fail with OK status");
        Preconditions.checkState(!this.IsEnabledMessage, "apply() or fail() already called");
        FlutterError(new FailingClientStream(GrpcUtil.ColorUtilsCompanion(status), this.ToggleMessage));
    }
}
