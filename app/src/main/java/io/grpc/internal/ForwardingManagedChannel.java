package io.grpc.internal;

import com.google.common.base.MoreObjects;
import io.grpc.CallOptions;
import io.grpc.ClientCall;
import io.grpc.ConnectivityState;
import io.grpc.ManagedChannel;
import io.grpc.MethodDescriptor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
abstract class ForwardingManagedChannel extends ManagedChannel {
    private final ManagedChannel ColorUtils;

    ForwardingManagedChannel(ManagedChannel managedChannel) {
        this.ColorUtils = managedChannel;
    }

    @Override // io.grpc.ManagedChannel
    public ManagedChannel IsEnabledMessageCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // io.grpc.ManagedChannel
    public ManagedChannel IsEnabledMessage() {
        return this.ColorUtils.IsEnabledMessage();
    }

    @Override // io.grpc.ManagedChannel
    public final boolean ColorUtils(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.ColorUtils.ColorUtils(j, timeUnit);
    }

    @Override // io.grpc.Channel
    public final <RequestT, ResponseT> ClientCall<RequestT, ResponseT> ColorUtils(MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
        return this.ColorUtils.ColorUtils(methodDescriptor, callOptions);
    }

    @Override // io.grpc.Channel
    public final String FlutterError() {
        return this.ColorUtils.FlutterError();
    }

    @Override // io.grpc.ManagedChannel
    public final ConnectivityState IsEnabledMessage(boolean z) {
        return this.ColorUtils.IsEnabledMessage(z);
    }

    @Override // io.grpc.ManagedChannel
    public final void IsEnabledMessage(ConnectivityState connectivityState, Runnable runnable) {
        this.ColorUtils.IsEnabledMessage(connectivityState, runnable);
    }

    @Override // io.grpc.ManagedChannel
    public final void ColorUtilsCompanion() {
        this.ColorUtils.ColorUtilsCompanion();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", this.ColorUtils).toString();
    }
}
