package io.grpc;

import com.google.common.base.MoreObjects;
import io.grpc.ServerCall;

/* JADX INFO: loaded from: classes10.dex */
abstract class PartialForwardingServerCallListener<ReqT> extends ServerCall.Listener<ReqT> {
    protected abstract ServerCall.Listener<?> IsEnabledMessage();

    PartialForwardingServerCallListener() {
    }

    @Override // io.grpc.ServerCall.Listener
    public void IsEnabledMessageCompanion() {
        IsEnabledMessage().IsEnabledMessageCompanion();
    }

    @Override // io.grpc.ServerCall.Listener
    public void ColorUtilsCompanion() {
        IsEnabledMessage().ColorUtilsCompanion();
    }

    @Override // io.grpc.ServerCall.Listener
    public void ColorUtils() {
        IsEnabledMessage().ColorUtils();
    }

    @Override // io.grpc.ServerCall.Listener
    public void FlutterError() {
        IsEnabledMessage().FlutterError();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", IsEnabledMessage()).toString();
    }
}
