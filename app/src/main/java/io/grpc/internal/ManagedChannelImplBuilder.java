package io.grpc.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.BinaryLog;
import io.grpc.CallCredentials;
import io.grpc.ChannelCredentials;
import io.grpc.ClientInterceptor;
import io.grpc.CompressorRegistry;
import io.grpc.DecompressorRegistry;
import io.grpc.EquivalentAddressGroup;
import io.grpc.InternalChannelz;
import io.grpc.InternalGlobalInterceptors;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.NameResolver;
import io.grpc.NameResolverRegistry;
import io.grpc.ProxyDetector;
import io.grpc.internal.ExponentialBackoffPolicy;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagedChannelImplBuilder extends ManagedChannelBuilder<ManagedChannelImplBuilder> {
    boolean ArtificialStackFrames;

    @Nullable
    BinaryLog ColorUtils;

    @Nullable
    final CallCredentials ColorUtilsCompanion;
    int CoroutineDebuggingKt;
    NameResolver.Factory ICustomTabsCallback;
    boolean ICustomTabsCallbackDefault;
    ObjectPool<? extends Executor> ICustomTabsCallbackStub;
    long ICustomTabsCallbackStubProxy;

    @Nullable
    ProxyDetector ICustomTabsCallback_Parcel;
    long ICustomTabsService;
    final NameResolverRegistry ICustomTabsServiceDefault;
    final String ICustomTabsServiceStub;

    @Nullable
    String ICustomTabsServiceStubProxy;
    boolean ICustomTabsService_Parcel;
    private final List<ClientInterceptor> IEngagementSignalsCallbackStub;

    @Nullable
    private final SocketAddress IEngagementSignalsCallback_Parcel;
    private final ClientTransportFactoryBuilder IPostMessageServiceDefault;
    private boolean IPostMessageServiceStub;
    private boolean IPostMessageServiceStubProxy;
    private boolean IPostMessageService_Parcel;
    private boolean ITrustedWebActivityCallback;
    private boolean ITrustedWebActivityCallbackDefault;
    private boolean ITrustedWebActivityServiceDefault;

    @Nullable
    String IsEnabledMessageCompanion;
    CompressorRegistry Messages_gKt;
    InternalChannelz ToggleMessage;

    @Nullable
    final ChannelCredentials ToggleMessageCompanion;
    DecompressorRegistry WakelockPlusApi;
    long WakelockPlusApiCodec;
    final ChannelBuilderDefaultPortProvider WakelockPlusApiCompanion;
    ObjectPool<? extends Executor> WakelockPlusApiCompanionExternalSyntheticLambda0;
    String WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Nullable
    Map<String, ?> WakelockPlusApiCompanioncodec2;
    int _BOUNDARY;
    int _CREATION;
    private static final Logger IPostMessageService = Logger.getLogger(ManagedChannelImplBuilder.class.getName());
    static final long IsEnabledMessage = TimeUnit.MINUTES.toMillis(30);
    static final long FlutterError = TimeUnit.SECONDS.toMillis(1);
    private static final ObjectPool<? extends Executor> IEngagementSignalsCallbackStubProxy = SharedResourcePool.FlutterError(GrpcUtil.ArtificialStackFrames);
    private static final DecompressorRegistry IEngagementSignalsCallback = DecompressorRegistry.FlutterError();
    private static final CompressorRegistry IEngagementSignalsCallbackDefault = CompressorRegistry.IsEnabledMessage();

    public interface ChannelBuilderDefaultPortProvider {
        int ColorUtilsCompanion();
    }

    public interface ClientTransportFactoryBuilder {
        ClientTransportFactory IsEnabledMessage();
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class UnsupportedClientTransportFactoryBuilder implements ClientTransportFactoryBuilder {
        @Override // io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder
        public final ClientTransportFactory IsEnabledMessage() {
            throw new UnsupportedOperationException();
        }
    }

    static final class ManagedChannelDefaultPortProvider implements ChannelBuilderDefaultPortProvider {
        @Override // io.grpc.internal.ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider
        public final int ColorUtilsCompanion() {
            return 443;
        }

        private ManagedChannelDefaultPortProvider() {
        }

        /* synthetic */ ManagedChannelDefaultPortProvider(byte b) {
            this();
        }
    }

    public ManagedChannelImplBuilder(String str, ClientTransportFactoryBuilder clientTransportFactoryBuilder, @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider) {
        this(str, clientTransportFactoryBuilder, channelBuilderDefaultPortProvider, (byte) 0);
    }

    private ManagedChannelImplBuilder(String str, ClientTransportFactoryBuilder clientTransportFactoryBuilder, @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider, byte b) {
        ObjectPool<? extends Executor> objectPool = IEngagementSignalsCallbackStubProxy;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = objectPool;
        this.ICustomTabsCallbackStub = objectPool;
        this.IEngagementSignalsCallbackStub = new ArrayList();
        NameResolverRegistry nameResolverRegistryColorUtilsCompanion = NameResolverRegistry.ColorUtilsCompanion();
        this.ICustomTabsServiceDefault = nameResolverRegistryColorUtilsCompanion;
        this.ICustomTabsCallback = nameResolverRegistryColorUtilsCompanion.IsEnabledMessageCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = "pick_first";
        this.WakelockPlusApi = IEngagementSignalsCallback;
        this.Messages_gKt = IEngagementSignalsCallbackDefault;
        this.WakelockPlusApiCodec = IsEnabledMessage;
        this._BOUNDARY = 5;
        this.CoroutineDebuggingKt = 5;
        this.ICustomTabsService = 16777216L;
        this.ICustomTabsCallbackStubProxy = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        this.ICustomTabsService_Parcel = true;
        this.ToggleMessage = InternalChannelz.ColorUtils();
        this.ICustomTabsCallbackDefault = true;
        this.ITrustedWebActivityCallback = true;
        this.ITrustedWebActivityCallbackDefault = true;
        this.IPostMessageServiceStub = true;
        byte b2 = 0;
        this.IPostMessageServiceStubProxy = false;
        this.IPostMessageService_Parcel = true;
        this.ITrustedWebActivityServiceDefault = true;
        this.ICustomTabsServiceStub = (String) Preconditions.checkNotNull(str, "target");
        this.ToggleMessageCompanion = null;
        this.ColorUtilsCompanion = null;
        this.IPostMessageServiceDefault = (ClientTransportFactoryBuilder) Preconditions.checkNotNull(clientTransportFactoryBuilder, "clientTransportFactoryBuilder");
        this.IEngagementSignalsCallback_Parcel = null;
        if (channelBuilderDefaultPortProvider != null) {
            this.WakelockPlusApiCompanion = channelBuilderDefaultPortProvider;
        } else {
            this.WakelockPlusApiCompanion = new ManagedChannelDefaultPortProvider(b2);
        }
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannel ColorUtilsCompanion() {
        return new ManagedChannelOrphanWrapper(new ManagedChannelImpl(this, this.IPostMessageServiceDefault.IsEnabledMessage(), new ExponentialBackoffPolicy.Provider(), SharedResourcePool.FlutterError(GrpcUtil.ArtificialStackFrames), GrpcUtil.WakelockPlusApiCodec, IsEnabledMessageCompanion(), TimeProvider.FlutterError));
    }

    private List<ClientInterceptor> IsEnabledMessageCompanion() {
        boolean z;
        ClientInterceptor clientInterceptor;
        ArrayList arrayList = new ArrayList(this.IEngagementSignalsCallbackStub);
        List<ClientInterceptor> listIsEnabledMessage = InternalGlobalInterceptors.IsEnabledMessage();
        if (listIsEnabledMessage != null) {
            arrayList.addAll(listIsEnabledMessage);
            z = true;
        } else {
            z = false;
        }
        ClientInterceptor clientInterceptor2 = null;
        if (!z && this.ITrustedWebActivityCallback) {
            try {
                clientInterceptor = (ClientInterceptor) Class.forName("io.grpc.census.InternalCensusStatsAccessor").getDeclaredMethod("getClientInterceptor", Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE).invoke(null, Boolean.valueOf(this.ITrustedWebActivityCallbackDefault), Boolean.valueOf(this.IPostMessageServiceStub), Boolean.valueOf(this.IPostMessageServiceStubProxy), Boolean.valueOf(this.IPostMessageService_Parcel));
            } catch (ClassNotFoundException e) {
                IPostMessageService.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
                clientInterceptor = null;
            } catch (IllegalAccessException e2) {
                IPostMessageService.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
                clientInterceptor = null;
            } catch (NoSuchMethodException e3) {
                IPostMessageService.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
                clientInterceptor = null;
            } catch (InvocationTargetException e4) {
                IPostMessageService.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
                clientInterceptor = null;
            }
            if (clientInterceptor != null) {
                arrayList.add(0, clientInterceptor);
            }
        }
        if (!z && this.ITrustedWebActivityServiceDefault) {
            try {
                clientInterceptor2 = (ClientInterceptor) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", new Class[0]).invoke(null, new Object[0]);
            } catch (ClassNotFoundException e5) {
                IPostMessageService.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
            } catch (IllegalAccessException e6) {
                IPostMessageService.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
            } catch (NoSuchMethodException e7) {
                IPostMessageService.log(Level.FINE, "Unable to apply census stats", (Throwable) e7);
            } catch (InvocationTargetException e8) {
                IPostMessageService.log(Level.FINE, "Unable to apply census stats", (Throwable) e8);
            }
            if (clientInterceptor2 != null) {
                arrayList.add(0, clientInterceptor2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class DirectAddressNameResolverFactory extends NameResolver.Factory {
        final String ColorUtils;
        final SocketAddress ColorUtilsCompanion;

        @Override // io.grpc.NameResolver.Factory
        public final NameResolver ColorUtilsCompanion(URI uri, NameResolver.Args args) {
            return new NameResolver() { // from class: io.grpc.internal.ManagedChannelImplBuilder.DirectAddressNameResolverFactory.1
                @Override // io.grpc.NameResolver
                public final void IsEnabledMessage() {
                }

                @Override // io.grpc.NameResolver
                public final String ColorUtilsCompanion() {
                    return DirectAddressNameResolverFactory.this.ColorUtils;
                }

                @Override // io.grpc.NameResolver
                public final void IsEnabledMessageCompanion(NameResolver.Listener2 listener2) {
                    NameResolver.ResolutionResult.Builder builderIsEnabledMessageCompanion = NameResolver.ResolutionResult.IsEnabledMessageCompanion();
                    builderIsEnabledMessageCompanion.ColorUtilsCompanion = Collections.singletonList(new EquivalentAddressGroup(DirectAddressNameResolverFactory.this.ColorUtilsCompanion));
                    builderIsEnabledMessageCompanion.IsEnabledMessage = Attributes.FlutterError;
                    listener2.FlutterError(new NameResolver.ResolutionResult(builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessage, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion));
                }
            };
        }

        @Override // io.grpc.NameResolver.Factory
        public final String ColorUtils() {
            return "directaddress";
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class FixedPortProvider implements ChannelBuilderDefaultPortProvider {
        private final int ColorUtils;

        @Override // io.grpc.internal.ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider
        public final int ColorUtilsCompanion() {
            return this.ColorUtils;
        }
    }
}
