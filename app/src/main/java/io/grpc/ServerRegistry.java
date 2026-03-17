package io.grpc;

import io.grpc.ServiceProviders;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerRegistry {
    private static final Logger ColorUtils = Logger.getLogger(ServerRegistry.class.getName());
    private final LinkedHashSet<ServerProvider> ColorUtilsCompanion = new LinkedHashSet<>();
    private List<ServerProvider> IsEnabledMessage = Collections.emptyList();

    public static final class ProviderNotFoundException extends RuntimeException {
    }

    /* JADX INFO: renamed from: io.grpc.ServerRegistry$1, reason: invalid class name */
    class AnonymousClass1 implements Comparator<ServerProvider> {
        @Override // java.util.Comparator
        public /* synthetic */ int compare(ServerProvider serverProvider, ServerProvider serverProvider2) {
            return serverProvider.FlutterError() - serverProvider2.FlutterError();
        }
    }

    static final class ServerPriorityAccessor implements ServiceProviders.PriorityAccessor<ServerProvider> {
        private ServerPriorityAccessor() {
        }

        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final /* synthetic */ boolean ColorUtils(ServerProvider serverProvider) {
            return serverProvider.ColorUtilsCompanion();
        }

        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final /* bridge */ /* synthetic */ int FlutterError(ServerProvider serverProvider) {
            return serverProvider.FlutterError();
        }
    }
}
