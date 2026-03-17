package io.grpc.internal;

import com.google.common.base.MoreObjects;
import io.grpc.ServerBuilder;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractServerImplBuilder<T extends ServerBuilder<T>> extends ServerBuilder<T> {
    protected abstract ServerBuilder<?> ColorUtilsCompanion();

    protected AbstractServerImplBuilder() {
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", ColorUtilsCompanion()).toString();
    }
}
