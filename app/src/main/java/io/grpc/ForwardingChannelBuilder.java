package io.grpc;

import com.google.common.base.MoreObjects;
import io.grpc.ForwardingChannelBuilder;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ForwardingChannelBuilder<T extends ForwardingChannelBuilder<T>> extends ManagedChannelBuilder<T> {
    protected abstract ManagedChannelBuilder<?> IsEnabledMessage();

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannel ColorUtilsCompanion() {
        return IsEnabledMessage().ColorUtilsCompanion();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", IsEnabledMessage()).toString();
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final /* synthetic */ ManagedChannelBuilder ColorUtils(long j, TimeUnit timeUnit) {
        IsEnabledMessage().ColorUtils(j, timeUnit);
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final /* synthetic */ ManagedChannelBuilder ColorUtils() {
        IsEnabledMessage().ColorUtils();
        return this;
    }
}
