package io.grpc.internal;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.CallOptions;
import io.grpc.LoadBalancer;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;

/* JADX INFO: loaded from: classes5.dex */
public final class PickSubchannelArgsImpl extends LoadBalancer.PickSubchannelArgs {
    private final Metadata ColorUtils;
    private final MethodDescriptor<?, ?> IsEnabledMessage;
    private final CallOptions IsEnabledMessageCompanion;

    public PickSubchannelArgsImpl(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions) {
        this.IsEnabledMessage = (MethodDescriptor) Preconditions.checkNotNull(methodDescriptor, "method");
        this.ColorUtils = (Metadata) Preconditions.checkNotNull(metadata, "headers");
        this.IsEnabledMessageCompanion = (CallOptions) Preconditions.checkNotNull(callOptions, "callOptions");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PickSubchannelArgsImpl pickSubchannelArgsImpl = (PickSubchannelArgsImpl) obj;
        return Objects.equal(this.IsEnabledMessageCompanion, pickSubchannelArgsImpl.IsEnabledMessageCompanion) && Objects.equal(this.ColorUtils, pickSubchannelArgsImpl.ColorUtils) && Objects.equal(this.IsEnabledMessage, pickSubchannelArgsImpl.IsEnabledMessage);
    }

    public final int hashCode() {
        return Objects.hashCode(this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[method=");
        sb.append(this.IsEnabledMessage);
        sb.append(" headers=");
        sb.append(this.ColorUtils);
        sb.append(" callOptions=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("]");
        return sb.toString();
    }

    @Override // io.grpc.LoadBalancer.PickSubchannelArgs
    public final MethodDescriptor<?, ?> ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    @Override // io.grpc.LoadBalancer.PickSubchannelArgs
    public final Metadata ColorUtils() {
        return this.ColorUtils;
    }

    @Override // io.grpc.LoadBalancer.PickSubchannelArgs
    public final CallOptions IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
