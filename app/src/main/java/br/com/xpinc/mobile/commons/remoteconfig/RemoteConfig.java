package br.com.xpinc.mobile.commons.remoteconfig;

import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigTracker;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigTracker;", "p1", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigTracker;)V", "IsEnabledMessageCompanion", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigTracker;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfig {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfigTracker FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessage;

    @Inject
    public RemoteConfig(FirebaseRemoteConfig firebaseRemoteConfig, RemoteConfigTracker remoteConfigTracker) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(remoteConfigTracker, "");
        this.IsEnabledMessage = firebaseRemoteConfig;
        this.FlutterError = remoteConfigTracker;
    }

    public final FirebaseRemoteConfig IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        FirebaseRemoteConfig firebaseRemoteConfig = this.IsEnabledMessage;
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return firebaseRemoteConfig;
    }
}
