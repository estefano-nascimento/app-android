package io.grpc.okhttp;

import io.grpc.InternalServiceProviders;
import io.grpc.ManagedChannelBuilder;
import io.grpc.ManagedChannelProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class OkHttpChannelProvider extends ManagedChannelProvider {
    @Override // io.grpc.ManagedChannelProvider
    public final boolean FlutterError() {
        return true;
    }

    @Override // io.grpc.ManagedChannelProvider
    public final int ColorUtilsCompanion() {
        return InternalServiceProviders.IsEnabledMessage(getClass().getClassLoader()) ? 8 : 3;
    }

    @Override // io.grpc.ManagedChannelProvider
    public final /* synthetic */ ManagedChannelBuilder ColorUtilsCompanion(String str) {
        return OkHttpChannelBuilder.forTarget(str);
    }
}
