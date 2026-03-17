package io.grpc.inprocess;

import io.grpc.ChannelLogger;
import io.grpc.ManagedChannelBuilder;
import io.grpc.internal.AbstractManagedChannelImplBuilder;
import io.grpc.internal.ClientTransportFactory;
import io.grpc.internal.ConnectionClientTransport;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.ManagedChannelImplBuilder;
import io.grpc.internal.SharedResourceHolder;
import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class InProcessChannelBuilder extends AbstractManagedChannelImplBuilder<InProcessChannelBuilder> {
    boolean ColorUtils;
    private final ManagedChannelImplBuilder ColorUtilsCompanion;
    ScheduledExecutorService FlutterError;
    int IsEnabledMessageCompanion;

    @Override // io.grpc.internal.AbstractManagedChannelImplBuilder, io.grpc.ManagedChannelBuilder
    public final /* bridge */ /* synthetic */ ManagedChannelBuilder ColorUtils() {
        return this;
    }

    @Override // io.grpc.internal.AbstractManagedChannelImplBuilder, io.grpc.ManagedChannelBuilder
    public final /* bridge */ /* synthetic */ ManagedChannelBuilder ColorUtils(long j, TimeUnit timeUnit) {
        return this;
    }

    @Override // io.grpc.internal.AbstractManagedChannelImplBuilder
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final /* bridge */ /* synthetic */ AbstractManagedChannelImplBuilder ColorUtils(long j, TimeUnit timeUnit) {
        return this;
    }

    @Override // io.grpc.internal.AbstractManagedChannelImplBuilder
    /* JADX INFO: renamed from: FlutterError */
    public final /* bridge */ /* synthetic */ AbstractManagedChannelImplBuilder ColorUtils() {
        return this;
    }

    static final class InProcessClientTransportFactory implements ClientTransportFactory {
        private boolean ColorUtils;
        private final int ColorUtilsCompanion;
        private final boolean FlutterError;
        private final ScheduledExecutorService IsEnabledMessage;
        private final boolean IsEnabledMessageCompanion;

        /* synthetic */ InProcessClientTransportFactory(ScheduledExecutorService scheduledExecutorService, int i, boolean z, byte b) {
            this(scheduledExecutorService, i, z);
        }

        private InProcessClientTransportFactory(@Nullable ScheduledExecutorService scheduledExecutorService, int i, boolean z) {
            boolean z2 = scheduledExecutorService == null;
            this.FlutterError = z2;
            this.IsEnabledMessage = z2 ? (ScheduledExecutorService) SharedResourceHolder.IsEnabledMessageCompanion(GrpcUtil._BOUNDARY) : scheduledExecutorService;
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessageCompanion = z;
        }

        @Override // io.grpc.internal.ClientTransportFactory
        public final ConnectionClientTransport IsEnabledMessage(SocketAddress socketAddress, ClientTransportFactory.ClientTransportOptions clientTransportOptions, ChannelLogger channelLogger) {
            if (this.ColorUtils) {
                throw new IllegalStateException("The transport factory is closed.");
            }
            return new InProcessTransport(socketAddress, this.ColorUtilsCompanion, clientTransportOptions.FlutterError, clientTransportOptions.IsEnabledMessage, clientTransportOptions.IsEnabledMessageCompanion, this.IsEnabledMessageCompanion);
        }

        @Override // io.grpc.internal.ClientTransportFactory, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            if (this.FlutterError) {
                SharedResourceHolder.ColorUtils(GrpcUtil._BOUNDARY, this.IsEnabledMessage);
            }
        }

        @Override // io.grpc.internal.ClientTransportFactory
        public final ScheduledExecutorService IsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    /* JADX INFO: renamed from: io.grpc.inprocess.InProcessChannelBuilder$1InProcessChannelTransportFactoryBuilder, reason: invalid class name */
    final class C1InProcessChannelTransportFactoryBuilder implements ManagedChannelImplBuilder.ClientTransportFactoryBuilder {
        final /* synthetic */ InProcessChannelBuilder ColorUtilsCompanion;

        @Override // io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder
        public final ClientTransportFactory IsEnabledMessage() {
            InProcessChannelBuilder inProcessChannelBuilder = this.ColorUtilsCompanion;
            return new InProcessClientTransportFactory(inProcessChannelBuilder.FlutterError, inProcessChannelBuilder.IsEnabledMessageCompanion, inProcessChannelBuilder.ColorUtils, (byte) 0);
        }
    }

    @Override // io.grpc.internal.AbstractManagedChannelImplBuilder
    public final ManagedChannelBuilder<?> IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }
}
