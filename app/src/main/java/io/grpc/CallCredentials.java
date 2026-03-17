package io.grpc;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CallCredentials {

    public static abstract class MetadataApplier {
        public abstract void ColorUtilsCompanion(Metadata metadata);

        public abstract void IsEnabledMessageCompanion(Status status);
    }

    public static abstract class RequestInfo {
    }

    public abstract void applyRequestMetadata(RequestInfo requestInfo, Executor executor, MetadataApplier metadataApplier);

    public abstract void thisUsesUnstableApi();
}
