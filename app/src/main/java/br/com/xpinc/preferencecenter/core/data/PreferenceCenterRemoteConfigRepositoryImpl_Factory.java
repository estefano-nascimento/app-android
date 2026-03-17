package br.com.xpinc.preferencecenter.core.data;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PreferenceCenterRemoteConfigRepositoryImpl_Factory implements Factory<PreferenceCenterRemoteConfigRepositoryImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<FirebaseRemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PreferenceCenterRemoteConfigRepositoryImpl_Factory(Provider<FirebaseRemoteConfig> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private PreferenceCenterRemoteConfigRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        PreferenceCenterRemoteConfigRepositoryImpl preferenceCenterRemoteConfigRepositoryImpl = new PreferenceCenterRemoteConfigRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterRemoteConfigRepositoryImpl;
    }

    public static PreferenceCenterRemoteConfigRepositoryImpl_Factory ColorUtilsCompanion(Provider<FirebaseRemoteConfig> provider) {
        int i = 2 % 2;
        PreferenceCenterRemoteConfigRepositoryImpl_Factory preferenceCenterRemoteConfigRepositoryImpl_Factory = new PreferenceCenterRemoteConfigRepositoryImpl_Factory(provider);
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterRemoteConfigRepositoryImpl_Factory;
    }
}
