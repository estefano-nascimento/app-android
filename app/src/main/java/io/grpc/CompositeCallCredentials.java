package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.CallCredentials;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class CompositeCallCredentials extends CallCredentials {
    private final CallCredentials ColorUtilsCompanion;
    private final CallCredentials IsEnabledMessageCompanion;

    @Override // io.grpc.CallCredentials
    public final void thisUsesUnstableApi() {
    }

    public CompositeCallCredentials(CallCredentials callCredentials, CallCredentials callCredentials2) {
        this.IsEnabledMessageCompanion = (CallCredentials) Preconditions.checkNotNull(callCredentials, "creds1");
        this.ColorUtilsCompanion = (CallCredentials) Preconditions.checkNotNull(callCredentials2, "creds2");
    }

    @Override // io.grpc.CallCredentials
    public final void applyRequestMetadata(CallCredentials.RequestInfo requestInfo, Executor executor, CallCredentials.MetadataApplier metadataApplier) {
        this.IsEnabledMessageCompanion.applyRequestMetadata(requestInfo, executor, new WrappingMetadataApplier(requestInfo, executor, metadataApplier, Context.IsEnabledMessage()));
    }

    final class WrappingMetadataApplier extends CallCredentials.MetadataApplier {
        private final Context ColorUtils;
        private final CallCredentials.MetadataApplier ColorUtilsCompanion;
        private final CallCredentials.RequestInfo IsEnabledMessage;
        private final Executor IsEnabledMessageCompanion;

        public WrappingMetadataApplier(CallCredentials.RequestInfo requestInfo, Executor executor, CallCredentials.MetadataApplier metadataApplier, Context context) {
            this.IsEnabledMessage = requestInfo;
            this.IsEnabledMessageCompanion = executor;
            this.ColorUtilsCompanion = (CallCredentials.MetadataApplier) Preconditions.checkNotNull(metadataApplier, "delegate");
            this.ColorUtils = (Context) Preconditions.checkNotNull(context, "context");
        }

        @Override // io.grpc.CallCredentials.MetadataApplier
        public final void ColorUtilsCompanion(Metadata metadata) {
            Preconditions.checkNotNull(metadata, "headers");
            Context contextFlutterError = this.ColorUtils.FlutterError();
            try {
                CompositeCallCredentials.this.ColorUtilsCompanion.applyRequestMetadata(this.IsEnabledMessage, this.IsEnabledMessageCompanion, new CombiningMetadataApplier(this.ColorUtilsCompanion, metadata));
            } finally {
                this.ColorUtils.IsEnabledMessageCompanion(contextFlutterError);
            }
        }

        @Override // io.grpc.CallCredentials.MetadataApplier
        public final void IsEnabledMessageCompanion(Status status) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(status);
        }
    }

    static final class CombiningMetadataApplier extends CallCredentials.MetadataApplier {
        private final Metadata FlutterError;
        private final CallCredentials.MetadataApplier IsEnabledMessageCompanion;

        public CombiningMetadataApplier(CallCredentials.MetadataApplier metadataApplier, Metadata metadata) {
            this.IsEnabledMessageCompanion = metadataApplier;
            this.FlutterError = metadata;
        }

        @Override // io.grpc.CallCredentials.MetadataApplier
        public final void ColorUtilsCompanion(Metadata metadata) {
            Preconditions.checkNotNull(metadata, "headers");
            Metadata metadata2 = new Metadata();
            metadata2.IsEnabledMessage(this.FlutterError);
            metadata2.IsEnabledMessage(metadata);
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(metadata2);
        }

        @Override // io.grpc.CallCredentials.MetadataApplier
        public final void IsEnabledMessageCompanion(Status status) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(status);
        }
    }
}
