package io.grpc.internal;

import io.grpc.CompressorRegistry;
import io.grpc.DecompressorRegistry;
import io.grpc.HandlerRegistry;
import io.grpc.ServerBuilder;
import io.grpc.ServerMethodDefinition;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerImplBuilder extends ServerBuilder<ServerImplBuilder> {
    private static final Logger WakelockPlusApi = Logger.getLogger(ServerImplBuilder.class.getName());
    private static final ObjectPool<? extends Executor> IsEnabledMessageCompanion = SharedResourcePool.FlutterError(GrpcUtil.ArtificialStackFrames);
    private static final HandlerRegistry ColorUtilsCompanion = new DefaultFallbackRegistry(0);
    private static final DecompressorRegistry ColorUtils = DecompressorRegistry.FlutterError();
    private static final CompressorRegistry FlutterError = CompressorRegistry.IsEnabledMessage();
    private static final long IsEnabledMessage = TimeUnit.SECONDS.toMillis(120);

    public interface ClientTransportServersBuilder {
    }

    static final class DefaultFallbackRegistry extends HandlerRegistry {
        @Override // io.grpc.HandlerRegistry
        @Nullable
        public final ServerMethodDefinition<?, ?> IsEnabledMessageCompanion(String str) {
            return null;
        }

        private DefaultFallbackRegistry() {
        }

        /* synthetic */ DefaultFallbackRegistry(byte b) {
            this();
        }
    }
}
