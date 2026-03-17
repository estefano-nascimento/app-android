package br.com.xpinc.mobile.commons.remoteconfig;

import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigTracker;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RemoteConfig_Factory implements Factory<RemoteConfig> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RemoteConfigTracker> ColorUtilsCompanion;
    private final Provider<FirebaseRemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfig remoteConfigIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return remoteConfigIsEnabledMessage;
    }

    private RemoteConfig IsEnabledMessage() {
        int i = 2 % 2;
        RemoteConfig remoteConfig = new RemoteConfig(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
        return remoteConfig;
    }
}
