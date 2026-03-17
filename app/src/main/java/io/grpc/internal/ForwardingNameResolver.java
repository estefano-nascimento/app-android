package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import io.grpc.NameResolver;

/* JADX INFO: loaded from: classes5.dex */
abstract class ForwardingNameResolver extends NameResolver {
    private final NameResolver ColorUtils;

    ForwardingNameResolver(NameResolver nameResolver) {
        Preconditions.checkNotNull(nameResolver, "delegate can not be null");
        this.ColorUtils = nameResolver;
    }

    @Override // io.grpc.NameResolver
    public String ColorUtilsCompanion() {
        return this.ColorUtils.ColorUtilsCompanion();
    }

    @Override // io.grpc.NameResolver
    @Deprecated
    public final void IsEnabledMessage(NameResolver.Listener listener) {
        this.ColorUtils.IsEnabledMessage(listener);
    }

    @Override // io.grpc.NameResolver
    public final void IsEnabledMessageCompanion(NameResolver.Listener2 listener2) {
        this.ColorUtils.IsEnabledMessageCompanion(listener2);
    }

    @Override // io.grpc.NameResolver
    public final void IsEnabledMessage() {
        this.ColorUtils.IsEnabledMessage();
    }

    @Override // io.grpc.NameResolver
    public final void FlutterError() {
        this.ColorUtils.FlutterError();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", this.ColorUtils).toString();
    }
}
