package io.grpc.internal;

import com.google.common.base.MoreObjects;
import io.grpc.ClientStreamTracer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ForwardingClientStreamTracer extends ClientStreamTracer {
    protected abstract ClientStreamTracer ColorUtilsCompanion();

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", ColorUtilsCompanion()).toString();
    }
}
