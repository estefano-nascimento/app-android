package io.grpc.inprocess;

import io.grpc.ServerBuilder;
import io.grpc.internal.AbstractServerImplBuilder;
import io.grpc.internal.ServerImplBuilder;

/* JADX INFO: loaded from: classes10.dex */
public final class InProcessServerBuilder extends AbstractServerImplBuilder<InProcessServerBuilder> {
    private final ServerImplBuilder IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: io.grpc.inprocess.InProcessServerBuilder$1InProcessClientTransportServersBuilder, reason: invalid class name */
    final class C1InProcessClientTransportServersBuilder implements ServerImplBuilder.ClientTransportServersBuilder {
    }

    @Override // io.grpc.internal.AbstractServerImplBuilder
    public final ServerBuilder<?> ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
