package io.grpc;

import com.google.common.base.MoreObjects;
import io.grpc.ClientCall;

/* JADX INFO: loaded from: classes10.dex */
abstract class PartialForwardingClientCallListener<RespT> extends ClientCall.Listener<RespT> {
    protected abstract ClientCall.Listener<?> IsEnabledMessageCompanion();

    PartialForwardingClientCallListener() {
    }

    @Override // io.grpc.ClientCall.Listener
    public void onHeaders(Metadata metadata) {
        IsEnabledMessageCompanion().onHeaders(metadata);
    }

    @Override // io.grpc.ClientCall.Listener
    public void onClose(Status status, Metadata metadata) {
        IsEnabledMessageCompanion().onClose(status, metadata);
    }

    @Override // io.grpc.ClientCall.Listener
    public void onReady() {
        IsEnabledMessageCompanion().onReady();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", IsEnabledMessageCompanion()).toString();
    }
}
