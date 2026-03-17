package io.grpc;

import com.google.common.base.MoreObjects;
import io.grpc.ServerBuilder;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ForwardingServerBuilder<T extends ServerBuilder<T>> extends ServerBuilder<T> {
    protected abstract ServerBuilder<?> IsEnabledMessageCompanion();

    protected ForwardingServerBuilder() {
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", IsEnabledMessageCompanion()).toString();
    }
}
