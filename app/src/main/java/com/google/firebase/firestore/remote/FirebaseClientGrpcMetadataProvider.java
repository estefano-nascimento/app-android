package com.google.firebase.firestore.remote;

import com.google.firebase.FirebaseOptions;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.inject.Provider;
import com.google.firebase.platforminfo.UserAgentPublisher;
import io.grpc.Metadata;

/* JADX INFO: loaded from: classes10.dex */
public class FirebaseClientGrpcMetadataProvider implements GrpcMetadataProvider {
    private static final String HEART_BEAT_TAG = "fire-fst";
    private final FirebaseOptions firebaseOptions;
    private final Provider<HeartBeatInfo> heartBeatInfoProvider;
    private final Provider<UserAgentPublisher> userAgentPublisherProvider;
    private static final Metadata.Key<String> HEART_BEAT_HEADER = Metadata.Key.ColorUtilsCompanion("x-firebase-client-log-type", Metadata.ColorUtilsCompanion);
    private static final Metadata.Key<String> USER_AGENT_HEADER = Metadata.Key.ColorUtilsCompanion("x-firebase-client", Metadata.ColorUtilsCompanion);
    private static final Metadata.Key<String> GMP_APP_ID_HEADER = Metadata.Key.ColorUtilsCompanion("x-firebase-gmpid", Metadata.ColorUtilsCompanion);

    public FirebaseClientGrpcMetadataProvider(Provider<UserAgentPublisher> provider, Provider<HeartBeatInfo> provider2, FirebaseOptions firebaseOptions) {
        this.userAgentPublisherProvider = provider;
        this.heartBeatInfoProvider = provider2;
        this.firebaseOptions = firebaseOptions;
    }

    @Override // com.google.firebase.firestore.remote.GrpcMetadataProvider
    public void updateMetadata(Metadata metadata) {
        if (this.heartBeatInfoProvider.get() == null || this.userAgentPublisherProvider.get() == null) {
            return;
        }
        int code = this.heartBeatInfoProvider.get().getHeartBeatCode(HEART_BEAT_TAG).getCode();
        if (code != 0) {
            metadata.FlutterError(HEART_BEAT_HEADER, Integer.toString(code));
        }
        metadata.FlutterError(USER_AGENT_HEADER, this.userAgentPublisherProvider.get().getUserAgent());
        maybeAddGmpAppId(metadata);
    }

    private void maybeAddGmpAppId(Metadata metadata) {
        FirebaseOptions firebaseOptions = this.firebaseOptions;
        if (firebaseOptions == null) {
            return;
        }
        String applicationId = firebaseOptions.getApplicationId();
        if (applicationId.length() != 0) {
            metadata.FlutterError(GMP_APP_ID_HEADER, applicationId);
        }
    }
}
