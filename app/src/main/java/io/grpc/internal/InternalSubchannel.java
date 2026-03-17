package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.ChannelLogger;
import io.grpc.ClientStreamTracer;
import io.grpc.ConnectivityState;
import io.grpc.ConnectivityStateInfo;
import io.grpc.EquivalentAddressGroup;
import io.grpc.HttpConnectProxiedSocketAddress;
import io.grpc.InternalChannelz;
import io.grpc.InternalInstrumented;
import io.grpc.InternalLogId;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import io.grpc.internal.BackoffPolicy;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.ClientTransportFactory;
import io.grpc.internal.ManagedClientTransport;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class InternalSubchannel implements InternalInstrumented<InternalChannelz.ChannelStats>, TransportProvider {
    private final InternalChannelz ArtificialStackFrames;
    final String ColorUtils;

    @Nullable
    volatile ManagedClientTransport ColorUtilsCompanion;

    @Nullable
    private SynchronizationContext.ScheduledHandle CoroutineDebuggingKt;
    final SynchronizationContext FlutterError;
    private final ScheduledExecutorService ICustomTabsCallback;

    @Nullable
    private ConnectionClientTransport ICustomTabsCallbackDefault;

    @Nullable
    private ManagedClientTransport ICustomTabsCallbackStub;
    private final ClientTransportFactory ICustomTabsCallbackStubProxy;
    private Status ICustomTabsService;
    private final String ICustomTabsServiceDefault;
    volatile List<EquivalentAddressGroup> IsEnabledMessage;
    private final Callback Messages_gKt;
    private final Index ToggleMessage;
    private final BackoffPolicy.Provider ToggleMessageCompanion;
    private final CallTracer WakelockPlusApi;
    private final ChannelLogger WakelockPlusApiCompanion;
    private final Stopwatch WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ChannelTracer WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final InternalLogId WakelockPlusApiCompanioncodec2;
    private BackoffPolicy _BOUNDARY;

    @Nullable
    private SynchronizationContext.ScheduledHandle _CREATION;
    private final Collection<ConnectionClientTransport> ICustomTabsCallback_Parcel = new ArrayList();
    private final InUseStateAggregator<ConnectionClientTransport> WakelockPlusApiCodec = new InUseStateAggregator<ConnectionClientTransport>() { // from class: io.grpc.internal.InternalSubchannel.1
        @Override // io.grpc.internal.InUseStateAggregator
        protected final void IsEnabledMessage() {
            InternalSubchannel.this.Messages_gKt.FlutterError(InternalSubchannel.this);
        }

        @Override // io.grpc.internal.InUseStateAggregator
        protected final void ColorUtils() {
            InternalSubchannel.this.Messages_gKt.ColorUtils(InternalSubchannel.this);
        }
    };
    volatile ConnectivityStateInfo IsEnabledMessageCompanion = ConnectivityStateInfo.IsEnabledMessageCompanion(ConnectivityState.IDLE);

    static /* synthetic */ void ColorUtils(InternalSubchannel internalSubchannel, ConnectivityState connectivityState) {
        Preconditions.checkState(Thread.currentThread() == internalSubchannel.FlutterError.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        internalSubchannel.ColorUtilsCompanion(ConnectivityStateInfo.IsEnabledMessageCompanion(connectivityState));
    }

    static /* synthetic */ void ColorUtils(InternalSubchannel internalSubchannel, final ConnectionClientTransport connectionClientTransport, final boolean z) {
        internalSubchannel.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.7
            @Override // java.lang.Runnable
            public void run() {
                InternalSubchannel.this.WakelockPlusApiCodec.IsEnabledMessageCompanion(connectionClientTransport, z);
            }
        });
    }

    static /* synthetic */ ConnectionClientTransport ColorUtilsCompanion(InternalSubchannel internalSubchannel) {
        internalSubchannel.ICustomTabsCallbackDefault = null;
        return null;
    }

    static /* synthetic */ void CoroutineDebuggingKt(InternalSubchannel internalSubchannel) {
        HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress;
        byte b = 0;
        Preconditions.checkState(Thread.currentThread() == internalSubchannel.FlutterError.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        Preconditions.checkState(internalSubchannel.CoroutineDebuggingKt == null, "Should have no reconnectTask scheduled");
        Index index = internalSubchannel.ToggleMessage;
        if (index.ColorUtilsCompanion == 0 && index.IsEnabledMessageCompanion == 0) {
            internalSubchannel.WakelockPlusApiCompanionExternalSyntheticLambda0.reset().start();
        }
        SocketAddress socketAddressFlutterError = internalSubchannel.ToggleMessage.FlutterError();
        if (socketAddressFlutterError instanceof HttpConnectProxiedSocketAddress) {
            HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress2 = (HttpConnectProxiedSocketAddress) socketAddressFlutterError;
            httpConnectProxiedSocketAddress = httpConnectProxiedSocketAddress2;
            socketAddressFlutterError = httpConnectProxiedSocketAddress2.FlutterError;
        } else {
            httpConnectProxiedSocketAddress = null;
        }
        Index index2 = internalSubchannel.ToggleMessage;
        Attributes attributes = index2.FlutterError.get(index2.ColorUtilsCompanion).ColorUtilsCompanion;
        String str = (String) attributes.IsEnabledMessage.get(EquivalentAddressGroup.IsEnabledMessageCompanion);
        ClientTransportFactory.ClientTransportOptions clientTransportOptions = new ClientTransportFactory.ClientTransportOptions();
        if (str == null) {
            str = internalSubchannel.ColorUtils;
        }
        clientTransportOptions.FlutterError = (String) Preconditions.checkNotNull(str, "authority");
        Preconditions.checkNotNull(attributes, "eagAttributes");
        clientTransportOptions.IsEnabledMessageCompanion = attributes;
        clientTransportOptions.IsEnabledMessage = internalSubchannel.ICustomTabsServiceDefault;
        clientTransportOptions.ColorUtils = httpConnectProxiedSocketAddress;
        TransportLogger transportLogger = new TransportLogger();
        transportLogger.ColorUtilsCompanion = internalSubchannel.WakelockPlusApiCompanioncodec2;
        CallTracingTransport callTracingTransport = new CallTracingTransport(internalSubchannel.ICustomTabsCallbackStubProxy.IsEnabledMessage(socketAddressFlutterError, clientTransportOptions, transportLogger), internalSubchannel.WakelockPlusApi, b);
        transportLogger.ColorUtilsCompanion = callTracingTransport.ColorUtils();
        InternalChannelz.ColorUtilsCompanion(internalSubchannel.ArtificialStackFrames.FlutterError, callTracingTransport);
        internalSubchannel.ICustomTabsCallbackDefault = callTracingTransport;
        internalSubchannel.ICustomTabsCallback_Parcel.add(callTracingTransport);
        Runnable runnableIsEnabledMessageCompanion = callTracingTransport.IsEnabledMessageCompanion(internalSubchannel.new TransportListener(callTracingTransport, socketAddressFlutterError));
        if (runnableIsEnabledMessageCompanion != null) {
            internalSubchannel.FlutterError.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(runnableIsEnabledMessageCompanion, "runnable is null"));
        }
        internalSubchannel.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Started transport {0}", transportLogger.ColorUtilsCompanion);
    }

    static /* synthetic */ void ICustomTabsServiceDefault(InternalSubchannel internalSubchannel) {
        Preconditions.checkState(Thread.currentThread() == internalSubchannel.FlutterError.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        SynchronizationContext.ScheduledHandle scheduledHandle = internalSubchannel.CoroutineDebuggingKt;
        if (scheduledHandle != null) {
            scheduledHandle.IsEnabledMessage.ColorUtils = true;
            scheduledHandle.ColorUtils.cancel(false);
            internalSubchannel.CoroutineDebuggingKt = null;
            internalSubchannel._BOUNDARY = null;
        }
    }

    static /* synthetic */ void IsEnabledMessageCompanion(InternalSubchannel internalSubchannel, Status status) {
        Preconditions.checkState(Thread.currentThread() == internalSubchannel.FlutterError.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        internalSubchannel.ColorUtilsCompanion(ConnectivityStateInfo.FlutterError(status));
        if (internalSubchannel._BOUNDARY == null) {
            internalSubchannel._BOUNDARY = internalSubchannel.ToggleMessageCompanion.IsEnabledMessageCompanion();
        }
        long jColorUtils = internalSubchannel._BOUNDARY.ColorUtils() - internalSubchannel.WakelockPlusApiCompanionExternalSyntheticLambda0.elapsed(TimeUnit.NANOSECONDS);
        internalSubchannel.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", IsEnabledMessage(status), Long.valueOf(jColorUtils));
        Preconditions.checkState(internalSubchannel.CoroutineDebuggingKt == null, "previous reconnectTask is not done");
        internalSubchannel.CoroutineDebuggingKt = internalSubchannel.FlutterError.ColorUtils(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.1EndOfCurrentBackoff
            @Override // java.lang.Runnable
            public void run() {
                InternalSubchannel._BOUNDARY(InternalSubchannel.this);
                InternalSubchannel.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "CONNECTING after backoff");
                InternalSubchannel.ColorUtils(InternalSubchannel.this, ConnectivityState.CONNECTING);
                InternalSubchannel.CoroutineDebuggingKt(InternalSubchannel.this);
            }
        }, jColorUtils, TimeUnit.NANOSECONDS, internalSubchannel.ICustomTabsCallback);
    }

    static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(InternalSubchannel internalSubchannel) {
        internalSubchannel.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.6
            @Override // java.lang.Runnable
            public void run() {
                InternalSubchannel.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Terminated");
                InternalSubchannel.this.Messages_gKt.IsEnabledMessage(InternalSubchannel.this);
            }
        });
    }

    static /* synthetic */ SynchronizationContext.ScheduledHandle _BOUNDARY(InternalSubchannel internalSubchannel) {
        internalSubchannel.CoroutineDebuggingKt = null;
        return null;
    }

    static /* synthetic */ BackoffPolicy _CREATION(InternalSubchannel internalSubchannel) {
        internalSubchannel._BOUNDARY = null;
        return null;
    }

    InternalSubchannel(List<EquivalentAddressGroup> list, String str, String str2, BackoffPolicy.Provider provider, ClientTransportFactory clientTransportFactory, ScheduledExecutorService scheduledExecutorService, Supplier<Stopwatch> supplier, SynchronizationContext synchronizationContext, Callback callback, InternalChannelz internalChannelz, CallTracer callTracer, ChannelTracer channelTracer, InternalLogId internalLogId, ChannelLogger channelLogger) {
        Preconditions.checkNotNull(list, "addressGroups");
        Preconditions.checkArgument(!list.isEmpty(), "addressGroups is empty");
        Iterator<EquivalentAddressGroup> it = list.iterator();
        while (it.hasNext()) {
            Preconditions.checkNotNull(it.next(), "addressGroups contains null entry");
        }
        List<EquivalentAddressGroup> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.IsEnabledMessage = listUnmodifiableList;
        this.ToggleMessage = new Index(listUnmodifiableList);
        this.ColorUtils = str;
        this.ICustomTabsServiceDefault = str2;
        this.ToggleMessageCompanion = provider;
        this.ICustomTabsCallbackStubProxy = clientTransportFactory;
        this.ICustomTabsCallback = scheduledExecutorService;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = supplier.get();
        this.FlutterError = synchronizationContext;
        this.Messages_gKt = callback;
        this.ArtificialStackFrames = internalChannelz;
        this.WakelockPlusApi = callTracer;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (ChannelTracer) Preconditions.checkNotNull(channelTracer, "channelTracer");
        this.WakelockPlusApiCompanioncodec2 = (InternalLogId) Preconditions.checkNotNull(internalLogId, "logId");
        this.WakelockPlusApiCompanion = (ChannelLogger) Preconditions.checkNotNull(channelLogger, "channelLogger");
    }

    /* JADX INFO: renamed from: io.grpc.internal.InternalSubchannel$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == ConnectivityState.IDLE) {
                InternalSubchannel.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "CONNECTING as requested");
                InternalSubchannel.ColorUtils(InternalSubchannel.this, ConnectivityState.CONNECTING);
                InternalSubchannel.CoroutineDebuggingKt(InternalSubchannel.this);
            }
        }
    }

    @Override // io.grpc.internal.TransportProvider
    public final ClientTransport FlutterError() {
        ManagedClientTransport managedClientTransport = this.ColorUtilsCompanion;
        if (managedClientTransport != null) {
            return managedClientTransport;
        }
        this.FlutterError.execute(new AnonymousClass2());
        return null;
    }

    /* JADX INFO: renamed from: io.grpc.internal.InternalSubchannel$5, reason: invalid class name */
    class AnonymousClass5 implements Runnable {
        final /* synthetic */ Status ColorUtilsCompanion;

        AnonymousClass5(Status status) {
            this.ColorUtilsCompanion = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == ConnectivityState.SHUTDOWN) {
                return;
            }
            InternalSubchannel.this.ICustomTabsService = this.ColorUtilsCompanion;
            ManagedClientTransport managedClientTransport = InternalSubchannel.this.ColorUtilsCompanion;
            ConnectionClientTransport connectionClientTransport = InternalSubchannel.this.ICustomTabsCallbackDefault;
            InternalSubchannel.this.ColorUtilsCompanion = null;
            InternalSubchannel.ColorUtilsCompanion(InternalSubchannel.this);
            InternalSubchannel.ColorUtils(InternalSubchannel.this, ConnectivityState.SHUTDOWN);
            Index index = InternalSubchannel.this.ToggleMessage;
            index.ColorUtilsCompanion = 0;
            index.IsEnabledMessageCompanion = 0;
            if (InternalSubchannel.this.ICustomTabsCallback_Parcel.isEmpty()) {
                InternalSubchannel.WakelockPlusApiCompanionExternalSyntheticLambda0(InternalSubchannel.this);
            }
            InternalSubchannel.ICustomTabsServiceDefault(InternalSubchannel.this);
            if (InternalSubchannel.this._CREATION != null) {
                SynchronizationContext.ScheduledHandle scheduledHandle = InternalSubchannel.this._CREATION;
                scheduledHandle.IsEnabledMessage.ColorUtils = true;
                scheduledHandle.ColorUtils.cancel(false);
                InternalSubchannel.this.ICustomTabsCallbackStub.IsEnabledMessage(this.ColorUtilsCompanion);
                InternalSubchannel.this._CREATION = null;
                InternalSubchannel.this.ICustomTabsCallbackStub = null;
            }
            if (managedClientTransport != null) {
                managedClientTransport.IsEnabledMessage(this.ColorUtilsCompanion);
            }
            if (connectionClientTransport != null) {
                connectionClientTransport.IsEnabledMessage(this.ColorUtilsCompanion);
            }
        }
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("logId", this.WakelockPlusApiCompanioncodec2.ColorUtils).add("addressGroups", this.IsEnabledMessage).toString();
    }

    final void ColorUtils(final Status status) {
        this.FlutterError.execute(new AnonymousClass5(status));
        this.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.8
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = new ArrayList(InternalSubchannel.this.ICustomTabsCallback_Parcel).iterator();
                while (it.hasNext()) {
                    ((ManagedClientTransport) it.next()).FlutterError(status);
                }
            }
        });
    }

    /* JADX INFO: renamed from: io.grpc.internal.InternalSubchannel$9, reason: invalid class name */
    class AnonymousClass9 implements Runnable {
        final /* synthetic */ InternalSubchannel ColorUtils;
        final /* synthetic */ SettableFuture IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            InternalChannelz.ChannelStats.Builder builder = new InternalChannelz.ChannelStats.Builder();
            List<EquivalentAddressGroup> list = this.ColorUtils.ToggleMessage.FlutterError;
            ArrayList arrayList = new ArrayList(this.ColorUtils.ICustomTabsCallback_Parcel);
            builder.ToggleMessage = list.toString();
            builder.WakelockPlusApi = this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
            Preconditions.checkState(builder.ToggleMessageCompanion.isEmpty());
            builder.WakelockPlusApiCompanion = Collections.unmodifiableList((List) Preconditions.checkNotNull(arrayList));
            this.ColorUtils.WakelockPlusApi.IsEnabledMessageCompanion(builder);
            this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(builder);
            this.IsEnabledMessage.set(builder.FlutterError());
        }
    }

    static void IsEnabledMessage(List<?> list, String str) {
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            Preconditions.checkNotNull(it.next(), str);
        }
    }

    class TransportListener implements ManagedClientTransport.Listener {
        final ConnectionClientTransport ColorUtilsCompanion;
        boolean FlutterError = false;
        final SocketAddress IsEnabledMessageCompanion;

        TransportListener(ConnectionClientTransport connectionClientTransport, SocketAddress socketAddress) {
            this.ColorUtilsCompanion = connectionClientTransport;
            this.IsEnabledMessageCompanion = socketAddress;
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void ColorUtils() {
            InternalSubchannel.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "READY");
            InternalSubchannel.this.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.TransportListener.1
                @Override // java.lang.Runnable
                public void run() {
                    InternalSubchannel._CREATION(InternalSubchannel.this);
                    if (InternalSubchannel.this.ICustomTabsService != null) {
                        Preconditions.checkState(InternalSubchannel.this.ColorUtilsCompanion == null, "Unexpected non-null activeTransport");
                        TransportListener.this.ColorUtilsCompanion.IsEnabledMessage(InternalSubchannel.this.ICustomTabsService);
                    } else if (InternalSubchannel.this.ICustomTabsCallbackDefault == TransportListener.this.ColorUtilsCompanion) {
                        InternalSubchannel.this.ColorUtilsCompanion = TransportListener.this.ColorUtilsCompanion;
                        InternalSubchannel.ColorUtilsCompanion(InternalSubchannel.this);
                        InternalSubchannel.ColorUtils(InternalSubchannel.this, ConnectivityState.READY);
                    }
                }
            });
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void IsEnabledMessageCompanion(boolean z) {
            InternalSubchannel.ColorUtils(InternalSubchannel.this, this.ColorUtilsCompanion, z);
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void IsEnabledMessageCompanion(final Status status) {
            InternalSubchannel.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "{0} SHUTDOWN with {1}", this.ColorUtilsCompanion.ColorUtils(), InternalSubchannel.IsEnabledMessage(status));
            this.FlutterError = true;
            InternalSubchannel.this.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.TransportListener.2
                @Override // java.lang.Runnable
                public void run() {
                    if (InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == ConnectivityState.SHUTDOWN) {
                        return;
                    }
                    if (InternalSubchannel.this.ColorUtilsCompanion == TransportListener.this.ColorUtilsCompanion) {
                        InternalSubchannel.this.ColorUtilsCompanion = null;
                        Index index = InternalSubchannel.this.ToggleMessage;
                        index.ColorUtilsCompanion = 0;
                        index.IsEnabledMessageCompanion = 0;
                        InternalSubchannel.ColorUtils(InternalSubchannel.this, ConnectivityState.IDLE);
                        return;
                    }
                    if (InternalSubchannel.this.ICustomTabsCallbackDefault == TransportListener.this.ColorUtilsCompanion) {
                        Preconditions.checkState(InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == ConnectivityState.CONNECTING, "Expected state is CONNECTING, actual state is %s", InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion);
                        Index index2 = InternalSubchannel.this.ToggleMessage;
                        EquivalentAddressGroup equivalentAddressGroup = index2.FlutterError.get(index2.ColorUtilsCompanion);
                        int i = index2.IsEnabledMessageCompanion + 1;
                        index2.IsEnabledMessageCompanion = i;
                        if (i >= equivalentAddressGroup.ColorUtils.size()) {
                            index2.ColorUtilsCompanion++;
                            index2.IsEnabledMessageCompanion = 0;
                        }
                        Index index3 = InternalSubchannel.this.ToggleMessage;
                        if (index3.ColorUtilsCompanion >= index3.FlutterError.size()) {
                            InternalSubchannel.ColorUtilsCompanion(InternalSubchannel.this);
                            Index index4 = InternalSubchannel.this.ToggleMessage;
                            index4.ColorUtilsCompanion = 0;
                            index4.IsEnabledMessageCompanion = 0;
                            InternalSubchannel.IsEnabledMessageCompanion(InternalSubchannel.this, status);
                            return;
                        }
                        InternalSubchannel.CoroutineDebuggingKt(InternalSubchannel.this);
                    }
                }
            });
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void FlutterError() {
            Preconditions.checkState(this.FlutterError, "transportShutdown() must be called before transportTerminated().");
            InternalSubchannel.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "{0} Terminated", this.ColorUtilsCompanion.ColorUtils());
            InternalChannelz.IsEnabledMessage(InternalSubchannel.this.ArtificialStackFrames.FlutterError, this.ColorUtilsCompanion);
            InternalSubchannel.ColorUtils(InternalSubchannel.this, this.ColorUtilsCompanion, false);
            InternalSubchannel.this.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.TransportListener.3
                @Override // java.lang.Runnable
                public void run() {
                    InternalSubchannel.this.ICustomTabsCallback_Parcel.remove(TransportListener.this.ColorUtilsCompanion);
                    if (InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == ConnectivityState.SHUTDOWN && InternalSubchannel.this.ICustomTabsCallback_Parcel.isEmpty()) {
                        InternalSubchannel.WakelockPlusApiCompanionExternalSyntheticLambda0(InternalSubchannel.this);
                    }
                }
            });
        }
    }

    static abstract class Callback {
        void ColorUtils(ConnectivityStateInfo connectivityStateInfo) {
        }

        void ColorUtils(InternalSubchannel internalSubchannel) {
        }

        void FlutterError(InternalSubchannel internalSubchannel) {
        }

        void IsEnabledMessage(InternalSubchannel internalSubchannel) {
        }

        Callback() {
        }
    }

    static final class CallTracingTransport extends ForwardingConnectionClientTransport {
        private final CallTracer ColorUtils;
        private final ConnectionClientTransport ColorUtilsCompanion;

        /* synthetic */ CallTracingTransport(ConnectionClientTransport connectionClientTransport, CallTracer callTracer, byte b) {
            this(connectionClientTransport, callTracer);
        }

        private CallTracingTransport(ConnectionClientTransport connectionClientTransport, CallTracer callTracer) {
            this.ColorUtilsCompanion = connectionClientTransport;
            this.ColorUtils = callTracer;
        }

        @Override // io.grpc.internal.ForwardingConnectionClientTransport, io.grpc.internal.ClientTransport
        public final ClientStream ColorUtilsCompanion(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) {
            final ClientStream clientStreamColorUtilsCompanion = super.ColorUtilsCompanion(methodDescriptor, metadata, callOptions, clientStreamTracerArr);
            return new ForwardingClientStream() { // from class: io.grpc.internal.InternalSubchannel.CallTracingTransport.1
                @Override // io.grpc.internal.ForwardingClientStream, io.grpc.internal.ClientStream
                public final void FlutterError(final ClientStreamListener clientStreamListener) {
                    CallTracer callTracer = CallTracingTransport.this.ColorUtils;
                    callTracer.FlutterError.FlutterError();
                    callTracer.ColorUtils = callTracer.WakelockPlusApi.ColorUtils();
                    super.FlutterError(new ForwardingClientStreamListener() { // from class: io.grpc.internal.InternalSubchannel.CallTracingTransport.1.1
                        @Override // io.grpc.internal.ForwardingClientStreamListener, io.grpc.internal.ClientStreamListener
                        public final void ColorUtils(Status status, ClientStreamListener.RpcProgress rpcProgress, Metadata metadata2) {
                            CallTracer callTracer2 = CallTracingTransport.this.ColorUtils;
                            if (Status.Code.OK == status.ICustomTabsCallbackStub) {
                                callTracer2.ColorUtilsCompanion.FlutterError();
                            } else {
                                callTracer2.IsEnabledMessage.FlutterError();
                            }
                            super.ColorUtils(status, rpcProgress, metadata2);
                        }

                        @Override // io.grpc.internal.ForwardingClientStreamListener
                        protected final ClientStreamListener IsEnabledMessage() {
                            return clientStreamListener;
                        }
                    });
                }

                @Override // io.grpc.internal.ForwardingClientStream
                protected final ClientStream ToggleMessage() {
                    return clientStreamColorUtilsCompanion;
                }
            };
        }

        @Override // io.grpc.internal.ForwardingConnectionClientTransport
        protected final ConnectionClientTransport IsEnabledMessage() {
            return this.ColorUtilsCompanion;
        }
    }

    static final class Index {
        int ColorUtilsCompanion;
        List<EquivalentAddressGroup> FlutterError;
        int IsEnabledMessageCompanion;

        public Index(List<EquivalentAddressGroup> list) {
            this.FlutterError = list;
        }

        public final SocketAddress FlutterError() {
            return this.FlutterError.get(this.ColorUtilsCompanion).ColorUtils.get(this.IsEnabledMessageCompanion);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String IsEnabledMessage(Status status) {
        StringBuilder sb = new StringBuilder();
        sb.append(status.ICustomTabsCallbackStub);
        if (status.ICustomTabsServiceDefault != null) {
            sb.append("(");
            sb.append(status.ICustomTabsServiceDefault);
            sb.append(")");
        }
        if (status.ICustomTabsCallback != null) {
            sb.append("[");
            sb.append(status.ICustomTabsCallback);
            sb.append("]");
        }
        return sb.toString();
    }

    static final class TransportLogger extends ChannelLogger {
        InternalLogId ColorUtilsCompanion;

        TransportLogger() {
        }

        @Override // io.grpc.ChannelLogger
        public final void IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel channelLogLevel, String str) {
            ChannelLoggerImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, channelLogLevel, str);
        }

        @Override // io.grpc.ChannelLogger
        public final void IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel channelLogLevel, String str, Object... objArr) {
            ChannelLoggerImpl.ColorUtils(this.ColorUtilsCompanion, channelLogLevel, str, objArr);
        }
    }

    private void ColorUtilsCompanion(ConnectivityStateInfo connectivityStateInfo) {
        Preconditions.checkState(Thread.currentThread() == this.FlutterError.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion != connectivityStateInfo.IsEnabledMessageCompanion) {
            boolean z = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion != ConnectivityState.SHUTDOWN;
            StringBuilder sb = new StringBuilder("Cannot transition out of SHUTDOWN to ");
            sb.append(connectivityStateInfo);
            Preconditions.checkState(z, sb.toString());
            this.IsEnabledMessageCompanion = connectivityStateInfo;
            this.Messages_gKt.ColorUtils(connectivityStateInfo);
        }
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        return this.WakelockPlusApiCompanioncodec2;
    }
}
