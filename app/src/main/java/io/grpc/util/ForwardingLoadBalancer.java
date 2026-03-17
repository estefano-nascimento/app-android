package io.grpc.util;

import com.google.common.base.MoreObjects;
import io.grpc.LoadBalancer;
import io.grpc.Status;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ForwardingLoadBalancer extends LoadBalancer {
    protected abstract LoadBalancer FlutterError();

    @Override // io.grpc.LoadBalancer
    public final void FlutterError(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        FlutterError().FlutterError(resolvedAddresses);
    }

    @Override // io.grpc.LoadBalancer
    public final void ColorUtilsCompanion(Status status) {
        FlutterError().ColorUtilsCompanion(status);
    }

    @Override // io.grpc.LoadBalancer
    public void IsEnabledMessageCompanion() {
        FlutterError().IsEnabledMessageCompanion();
    }

    @Override // io.grpc.LoadBalancer
    public final boolean ColorUtilsCompanion() {
        return FlutterError().ColorUtilsCompanion();
    }

    @Override // io.grpc.LoadBalancer
    public final void IsEnabledMessage() {
        FlutterError().IsEnabledMessage();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", FlutterError()).toString();
    }
}
