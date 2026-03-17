package io.grpc;

import io.grpc.Metadata;

/* JADX INFO: loaded from: classes5.dex */
public final class InternalStatus {
    public static final Metadata.Key<String> IsEnabledMessageCompanion = Status.ToggleMessageCompanion;
    public static final Metadata.Key<Status> IsEnabledMessage = Status.ColorUtils;

    private InternalStatus() {
    }

    public static final StatusRuntimeException IsEnabledMessageCompanion(Status status) {
        return new StatusRuntimeException(status, null, false);
    }
}
