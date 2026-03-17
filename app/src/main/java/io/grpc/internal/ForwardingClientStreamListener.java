package io.grpc.internal;

import com.google.common.base.MoreObjects;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.StreamListener;

/* JADX INFO: loaded from: classes5.dex */
abstract class ForwardingClientStreamListener implements ClientStreamListener {
    protected abstract ClientStreamListener IsEnabledMessage();

    ForwardingClientStreamListener() {
    }

    @Override // io.grpc.internal.ClientStreamListener
    public final void IsEnabledMessageCompanion(Metadata metadata) {
        IsEnabledMessage().IsEnabledMessageCompanion(metadata);
    }

    @Override // io.grpc.internal.ClientStreamListener
    public void ColorUtils(Status status, ClientStreamListener.RpcProgress rpcProgress, Metadata metadata) {
        IsEnabledMessage().ColorUtils(status, rpcProgress, metadata);
    }

    @Override // io.grpc.internal.StreamListener
    public final void ColorUtils(StreamListener.MessageProducer messageProducer) {
        IsEnabledMessage().ColorUtils(messageProducer);
    }

    @Override // io.grpc.internal.StreamListener
    public final void FlutterError() {
        IsEnabledMessage().FlutterError();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", IsEnabledMessage()).toString();
    }
}
