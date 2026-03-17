package io.grpc;

import io.grpc.ManagedChannelBuilder;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ManagedChannelBuilder<T extends ManagedChannelBuilder<T>> {
    public abstract ManagedChannel ColorUtilsCompanion();

    public static ManagedChannelBuilder<?> IsEnabledMessage(String str) {
        return ManagedChannelProvider.IsEnabledMessageCompanion().ColorUtilsCompanion(str);
    }

    public T ColorUtils() {
        throw new UnsupportedOperationException();
    }

    public T ColorUtils(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }
}
