package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.Context;
import io.grpc.InternalLogId;
import io.grpc.LoadBalancer;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.ClientTransport;
import io.grpc.internal.ManagedClientTransport;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class DelayedClientTransport implements ManagedClientTransport {
    private final SynchronizationContext ArtificialStackFrames;
    private final Executor ColorUtils;
    private ManagedClientTransport.Listener ColorUtilsCompanion;
    private long FlutterError;

    @Nullable
    private LoadBalancer.SubchannelPicker IsEnabledMessageCompanion;
    private Runnable Messages_gKt;
    private Runnable ToggleMessageCompanion;
    private Runnable WakelockPlusApiCompanion;
    private Status WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final InternalLogId WakelockPlusApi = InternalLogId.ColorUtils((Class<?>) DelayedClientTransport.class, (String) null);
    private final Object IsEnabledMessage = new Object();

    @Nonnull
    private Collection<PendingStream> ToggleMessage = new LinkedHashSet();

    static /* synthetic */ Runnable ColorUtils(DelayedClientTransport delayedClientTransport) {
        delayedClientTransport.Messages_gKt = null;
        return null;
    }

    DelayedClientTransport(Executor executor, SynchronizationContext synchronizationContext) {
        this.ColorUtils = executor;
        this.ArtificialStackFrames = synchronizationContext;
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final Runnable IsEnabledMessageCompanion(final ManagedClientTransport.Listener listener) {
        this.ColorUtilsCompanion = listener;
        this.ToggleMessageCompanion = new Runnable() { // from class: io.grpc.internal.DelayedClientTransport.1
            @Override // java.lang.Runnable
            public void run() {
                listener.IsEnabledMessageCompanion(true);
            }
        };
        this.WakelockPlusApiCompanion = new Runnable() { // from class: io.grpc.internal.DelayedClientTransport.2
            @Override // java.lang.Runnable
            public void run() {
                listener.IsEnabledMessageCompanion(false);
            }
        };
        this.Messages_gKt = new Runnable() { // from class: io.grpc.internal.DelayedClientTransport.3
            @Override // java.lang.Runnable
            public void run() {
                listener.FlutterError();
            }
        };
        return null;
    }

    @Override // io.grpc.internal.ClientTransport
    public final ClientStream ColorUtilsCompanion(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) {
        ClientStream failingClientStream;
        try {
            PickSubchannelArgsImpl pickSubchannelArgsImpl = new PickSubchannelArgsImpl(methodDescriptor, metadata, callOptions);
            LoadBalancer.SubchannelPicker subchannelPicker = null;
            long j = -1;
            while (true) {
                synchronized (this.IsEnabledMessage) {
                    if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                        failingClientStream = new FailingClientStream(this.WakelockPlusApiCompanionExternalSyntheticLambda1, clientStreamTracerArr);
                        break;
                    }
                    LoadBalancer.SubchannelPicker subchannelPicker2 = this.IsEnabledMessageCompanion;
                    if (subchannelPicker2 != null) {
                        if (subchannelPicker != null && j == this.FlutterError) {
                            failingClientStream = ColorUtilsCompanion(pickSubchannelArgsImpl, clientStreamTracerArr);
                            break;
                        }
                        j = this.FlutterError;
                        ClientTransport clientTransportColorUtilsCompanion = GrpcUtil.ColorUtilsCompanion(subchannelPicker2.ColorUtilsCompanion(pickSubchannelArgsImpl), Boolean.TRUE.equals(callOptions.ToggleMessage));
                        if (clientTransportColorUtilsCompanion != null) {
                            failingClientStream = clientTransportColorUtilsCompanion.ColorUtilsCompanion(pickSubchannelArgsImpl.ColorUtilsCompanion(), pickSubchannelArgsImpl.ColorUtils(), pickSubchannelArgsImpl.IsEnabledMessageCompanion(), clientStreamTracerArr);
                            break;
                        }
                        subchannelPicker = subchannelPicker2;
                    } else {
                        failingClientStream = ColorUtilsCompanion(pickSubchannelArgsImpl, clientStreamTracerArr);
                        break;
                    }
                }
            }
            return failingClientStream;
        } finally {
            this.ArtificialStackFrames.IsEnabledMessage();
        }
    }

    private PendingStream ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs, ClientStreamTracer[] clientStreamTracerArr) {
        PendingStream pendingStream = new PendingStream(this, pickSubchannelArgs, clientStreamTracerArr, (byte) 0);
        this.ToggleMessage.add(pendingStream);
        if (ColorUtilsCompanion() == 1) {
            this.ArtificialStackFrames.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(this.ToggleMessageCompanion, "runnable is null"));
        }
        return pendingStream;
    }

    @Override // io.grpc.internal.ClientTransport
    public final void ColorUtils(ClientTransport.PingCallback pingCallback, Executor executor) {
        throw new UnsupportedOperationException("This method is not expected to be called");
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final void IsEnabledMessage(final Status status) {
        Runnable runnable;
        synchronized (this.IsEnabledMessage) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                return;
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = status;
            this.ArtificialStackFrames.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.internal.DelayedClientTransport.4
                @Override // java.lang.Runnable
                public void run() {
                    DelayedClientTransport.this.ColorUtilsCompanion.IsEnabledMessageCompanion(status);
                }
            }, "runnable is null"));
            if (!FlutterError() && (runnable = this.Messages_gKt) != null) {
                this.ArtificialStackFrames.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(runnable, "runnable is null"));
                this.Messages_gKt = null;
            }
            this.ArtificialStackFrames.IsEnabledMessage();
        }
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final void FlutterError(Status status) {
        Collection<PendingStream> collection;
        Runnable runnable;
        IsEnabledMessage(status);
        synchronized (this.IsEnabledMessage) {
            collection = this.ToggleMessage;
            runnable = this.Messages_gKt;
            this.Messages_gKt = null;
            if (!collection.isEmpty()) {
                this.ToggleMessage = Collections.emptyList();
            }
        }
        if (runnable != null) {
            for (PendingStream pendingStream : collection) {
                Runnable runnableFlutterError = pendingStream.FlutterError(new FailingClientStream(status, ClientStreamListener.RpcProgress.REFUSED, pendingStream.ColorUtils));
                if (runnableFlutterError != null) {
                    runnableFlutterError.run();
                }
            }
            this.ArtificialStackFrames.execute(runnable);
        }
    }

    public final boolean FlutterError() {
        boolean zIsEmpty;
        synchronized (this.IsEnabledMessage) {
            zIsEmpty = this.ToggleMessage.isEmpty();
        }
        return !zIsEmpty;
    }

    private int ColorUtilsCompanion() {
        int size;
        synchronized (this.IsEnabledMessage) {
            size = this.ToggleMessage.size();
        }
        return size;
    }

    final void ColorUtils(@Nullable LoadBalancer.SubchannelPicker subchannelPicker) {
        Runnable runnable;
        synchronized (this.IsEnabledMessage) {
            this.IsEnabledMessageCompanion = subchannelPicker;
            this.FlutterError++;
            if (subchannelPicker != null && FlutterError()) {
                ArrayList<PendingStream> arrayList = new ArrayList(this.ToggleMessage);
                ArrayList arrayList2 = new ArrayList();
                for (PendingStream pendingStream : arrayList) {
                    LoadBalancer.PickResult pickResultColorUtilsCompanion = subchannelPicker.ColorUtilsCompanion(pendingStream.ColorUtilsCompanion);
                    CallOptions callOptionsIsEnabledMessageCompanion = pendingStream.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    ClientTransport clientTransportColorUtilsCompanion = GrpcUtil.ColorUtilsCompanion(pickResultColorUtilsCompanion, Boolean.TRUE.equals(callOptionsIsEnabledMessageCompanion.ToggleMessage));
                    if (clientTransportColorUtilsCompanion != null) {
                        Executor executor = this.ColorUtils;
                        if (callOptionsIsEnabledMessageCompanion.Messages_gKt != null) {
                            executor = callOptionsIsEnabledMessageCompanion.Messages_gKt;
                        }
                        Runnable runnableIsEnabledMessage = pendingStream.IsEnabledMessage(clientTransportColorUtilsCompanion);
                        if (runnableIsEnabledMessage != null) {
                            executor.execute(runnableIsEnabledMessage);
                        }
                        arrayList2.add(pendingStream);
                    }
                }
                synchronized (this.IsEnabledMessage) {
                    if (FlutterError()) {
                        this.ToggleMessage.removeAll(arrayList2);
                        if (this.ToggleMessage.isEmpty()) {
                            this.ToggleMessage = new LinkedHashSet();
                        }
                        if (!FlutterError()) {
                            this.ArtificialStackFrames.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(this.WakelockPlusApiCompanion, "runnable is null"));
                            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null && (runnable = this.Messages_gKt) != null) {
                                this.ArtificialStackFrames.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(runnable, "runnable is null"));
                                this.Messages_gKt = null;
                            }
                        }
                        this.ArtificialStackFrames.IsEnabledMessage();
                    }
                }
            }
        }
    }

    class PendingStream extends DelayedStream {
        private final ClientStreamTracer[] ColorUtils;
        private final LoadBalancer.PickSubchannelArgs ColorUtilsCompanion;
        private final Context IsEnabledMessageCompanion;

        /* synthetic */ PendingStream(DelayedClientTransport delayedClientTransport, LoadBalancer.PickSubchannelArgs pickSubchannelArgs, ClientStreamTracer[] clientStreamTracerArr, byte b) {
            this(pickSubchannelArgs, clientStreamTracerArr);
        }

        private PendingStream(LoadBalancer.PickSubchannelArgs pickSubchannelArgs, ClientStreamTracer[] clientStreamTracerArr) {
            this.IsEnabledMessageCompanion = Context.IsEnabledMessage();
            this.ColorUtilsCompanion = pickSubchannelArgs;
            this.ColorUtils = clientStreamTracerArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Runnable IsEnabledMessage(ClientTransport clientTransport) {
            Context contextFlutterError = this.IsEnabledMessageCompanion.FlutterError();
            try {
                ClientStream clientStreamColorUtilsCompanion = clientTransport.ColorUtilsCompanion(this.ColorUtilsCompanion.ColorUtilsCompanion(), this.ColorUtilsCompanion.ColorUtils(), this.ColorUtilsCompanion.IsEnabledMessageCompanion(), this.ColorUtils);
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(contextFlutterError);
                return FlutterError(clientStreamColorUtilsCompanion);
            } catch (Throwable th) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(contextFlutterError);
                throw th;
            }
        }

        @Override // io.grpc.internal.DelayedStream, io.grpc.internal.ClientStream
        public final void IsEnabledMessage(Status status) {
            super.IsEnabledMessage(status);
            synchronized (DelayedClientTransport.this.IsEnabledMessage) {
                if (DelayedClientTransport.this.Messages_gKt != null) {
                    boolean zRemove = DelayedClientTransport.this.ToggleMessage.remove(this);
                    if (!DelayedClientTransport.this.FlutterError() && zRemove) {
                        DelayedClientTransport.this.ArtificialStackFrames.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(DelayedClientTransport.this.WakelockPlusApiCompanion, "runnable is null"));
                        if (DelayedClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                            DelayedClientTransport.this.ArtificialStackFrames.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(DelayedClientTransport.this.Messages_gKt, "runnable is null"));
                            DelayedClientTransport.ColorUtils(DelayedClientTransport.this);
                        }
                    }
                }
            }
            DelayedClientTransport.this.ArtificialStackFrames.IsEnabledMessage();
        }

        @Override // io.grpc.internal.DelayedStream
        protected final void IsEnabledMessageCompanion(Status status) {
            for (ClientStreamTracer clientStreamTracer : this.ColorUtils) {
                clientStreamTracer.ColorUtilsCompanion(status);
            }
        }

        @Override // io.grpc.internal.DelayedStream, io.grpc.internal.ClientStream
        public final void ColorUtils(InsightBuilder insightBuilder) {
            if (Boolean.TRUE.equals(this.ColorUtilsCompanion.IsEnabledMessageCompanion().ToggleMessage)) {
                insightBuilder.FlutterError.add("wait_for_ready");
            }
            super.ColorUtils(insightBuilder);
        }
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        return this.WakelockPlusApi;
    }
}
