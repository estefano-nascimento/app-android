package io.grpc;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ManagedChannelProvider {

    /* JADX INFO: loaded from: classes10.dex */
    public static final class NewChannelBuilderResult {
    }

    protected abstract int ColorUtilsCompanion();

    protected abstract ManagedChannelBuilder<?> ColorUtilsCompanion(String str);

    protected abstract boolean FlutterError();

    public static ManagedChannelProvider IsEnabledMessageCompanion() {
        List<ManagedChannelProvider> listColorUtils = ManagedChannelRegistry.IsEnabledMessage().ColorUtils();
        ManagedChannelProvider managedChannelProvider = listColorUtils.isEmpty() ? null : listColorUtils.get(0);
        if (managedChannelProvider != null) {
            return managedChannelProvider;
        }
        throw new ProviderNotFoundException("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact");
    }

    public static final class ProviderNotFoundException extends RuntimeException {
        public ProviderNotFoundException(String str) {
            super(str);
        }
    }
}
