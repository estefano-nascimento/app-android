package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.ClientCall;
import io.grpc.ClientStreamTracer;
import io.grpc.ConnectivityState;
import io.grpc.Context;
import io.grpc.EquivalentAddressGroup;
import io.grpc.InternalChannelz;
import io.grpc.InternalInstrumented;
import io.grpc.InternalLogId;
import io.grpc.LoadBalancer;
import io.grpc.ManagedChannel;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientCallImpl;
import io.grpc.internal.InternalSubchannel.AnonymousClass2;
import io.grpc.internal.InternalSubchannel.AnonymousClass5;
import io.grpc.internal.ManagedClientTransport;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
final class OobChannel extends ManagedChannel implements InternalInstrumented<InternalChannelz.ChannelStats> {
    private static final Logger WakelockPlusApiCompanion = Logger.getLogger(OobChannel.class.getName());
    private volatile boolean ArtificialStackFrames;
    final InternalChannelz ColorUtils;
    final DelayedClientTransport ColorUtilsCompanion;
    final Executor FlutterError;
    private AbstractSubchannel ICustomTabsCallback;
    final ChannelTracer IsEnabledMessage;
    final ObjectPool<? extends Executor> IsEnabledMessageCompanion;
    InternalSubchannel Messages_gKt;
    final CountDownLatch ToggleMessage;
    LoadBalancer.SubchannelPicker ToggleMessageCompanion;
    final TimeProvider WakelockPlusApi;
    private final CallTracer WakelockPlusApiCodec;
    private final String WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final InternalLogId WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ScheduledExecutorService WakelockPlusApiCompanioncodec2;
    private final ClientCallImpl.ClientStreamProvider _CREATION;

    /* JADX INFO: renamed from: io.grpc.internal.OobChannel$1, reason: invalid class name */
    class AnonymousClass1 implements ClientCallImpl.ClientStreamProvider {
        final /* synthetic */ OobChannel ColorUtilsCompanion;

        @Override // io.grpc.internal.ClientCallImpl.ClientStreamProvider
        public final ClientStream ColorUtils(MethodDescriptor<?, ?> methodDescriptor, CallOptions callOptions, Metadata metadata, Context context) {
            ClientStreamTracer[] clientStreamTracerArrIsEnabledMessageCompanion = GrpcUtil.IsEnabledMessageCompanion(callOptions, 0, false);
            Context contextFlutterError = context.FlutterError();
            try {
                return this.ColorUtilsCompanion.ColorUtilsCompanion.ColorUtilsCompanion(methodDescriptor, metadata, callOptions, clientStreamTracerArrIsEnabledMessageCompanion);
            } finally {
                context.IsEnabledMessageCompanion(contextFlutterError);
            }
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.OobChannel$2, reason: invalid class name */
    class AnonymousClass2 implements ManagedClientTransport.Listener {
        final /* synthetic */ OobChannel ColorUtils;

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void ColorUtils() {
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void IsEnabledMessageCompanion(Status status) {
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void IsEnabledMessageCompanion(boolean z) {
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void FlutterError() {
            this.ColorUtils.ICustomTabsCallback.WakelockPlusApi();
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.OobChannel$3, reason: invalid class name */
    class AnonymousClass3 extends AbstractSubchannel {
        final /* synthetic */ InternalSubchannel FlutterError;

        @Override // io.grpc.LoadBalancer.Subchannel
        public final void WakelockPlusApi() {
            InternalSubchannel internalSubchannel = this.FlutterError;
            Status status = Status.CoroutineDebuggingKt;
            if (!Objects.equal(status.ICustomTabsServiceDefault, "OobChannel is shutdown")) {
                status = new Status(status.ICustomTabsCallbackStub, "OobChannel is shutdown", status.ICustomTabsCallback);
            }
            internalSubchannel.FlutterError.execute(internalSubchannel.new AnonymousClass5(status));
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final void IsEnabledMessage() {
            InternalSubchannel internalSubchannel = this.FlutterError;
            if (internalSubchannel.ColorUtilsCompanion == null) {
                internalSubchannel.FlutterError.execute(internalSubchannel.new AnonymousClass2());
            }
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final Attributes IsEnabledMessageCompanion() {
            return Attributes.FlutterError;
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final List<EquivalentAddressGroup> ColorUtils() {
            return this.FlutterError.IsEnabledMessage;
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final Object FlutterError() {
            return this.FlutterError;
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.OobChannel$1OobSubchannelPicker, reason: invalid class name */
    final class C1OobSubchannelPicker extends LoadBalancer.SubchannelPicker {
        final LoadBalancer.PickResult FlutterError;

        public final String toString() {
            return MoreObjects.toStringHelper((Class<?>) C1OobSubchannelPicker.class).add("result", this.FlutterError).toString();
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            return this.FlutterError;
        }
    }

    @Override // io.grpc.ManagedChannel
    public final boolean ColorUtils(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.ToggleMessage.await(j, timeUnit);
    }

    @Override // io.grpc.ManagedChannel
    public final ConnectivityState IsEnabledMessage(boolean z) {
        InternalSubchannel internalSubchannel = this.Messages_gKt;
        if (internalSubchannel == null) {
            return ConnectivityState.IDLE;
        }
        return internalSubchannel.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
    }

    @Override // io.grpc.ManagedChannel
    public final ManagedChannel IsEnabledMessageCompanion() {
        this.ArtificialStackFrames = true;
        DelayedClientTransport delayedClientTransport = this.ColorUtilsCompanion;
        Status status = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status.ICustomTabsServiceDefault, "OobChannel.shutdown() called")) {
            status = new Status(status.ICustomTabsCallbackStub, "OobChannel.shutdown() called", status.ICustomTabsCallback);
        }
        delayedClientTransport.IsEnabledMessage(status);
        return this;
    }

    @Override // io.grpc.ManagedChannel
    public final ManagedChannel IsEnabledMessage() {
        this.ArtificialStackFrames = true;
        DelayedClientTransport delayedClientTransport = this.ColorUtilsCompanion;
        Status status = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status.ICustomTabsServiceDefault, "OobChannel.shutdownNow() called")) {
            status = new Status(status.ICustomTabsCallbackStub, "OobChannel.shutdownNow() called", status.ICustomTabsCallback);
        }
        delayedClientTransport.FlutterError(status);
        return this;
    }

    /* JADX INFO: renamed from: io.grpc.internal.OobChannel$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[ConnectivityState.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[ConnectivityState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[ConnectivityState.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtilsCompanion[ConnectivityState.TRANSIENT_FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("logId", this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils).add("authority", this.WakelockPlusApiCompanionExternalSyntheticLambda0).toString();
    }

    @Override // io.grpc.Channel
    public final <RequestT, ResponseT> ClientCall<RequestT, ResponseT> ColorUtils(MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
        Executor executor;
        if (callOptions.Messages_gKt == null) {
            executor = this.FlutterError;
        } else {
            executor = callOptions.Messages_gKt;
        }
        return new ClientCallImpl(methodDescriptor, executor, callOptions, this._CREATION, this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCodec);
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // io.grpc.Channel
    public final String FlutterError() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }
}
