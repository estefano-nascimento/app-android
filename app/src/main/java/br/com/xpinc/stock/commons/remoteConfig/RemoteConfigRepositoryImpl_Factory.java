package br.com.xpinc.stock.commons.remoteConfig;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteConfigRepositoryImpl_Factory implements Factory<RemoteConfigRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<FirebaseRemoteConfig> ColorUtilsCompanion;
    private final Provider<Moshi> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        RemoteConfigRepositoryImpl remoteConfigRepositoryImplColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            remoteConfigRepositoryImplColorUtils = ColorUtils();
            int i3 = 48 / 0;
        } else {
            remoteConfigRepositoryImplColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessageCompanion + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return remoteConfigRepositoryImplColorUtils;
    }

    private RemoteConfigRepositoryImpl_Factory(Provider<FirebaseRemoteConfig> provider, Provider<Moshi> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private RemoteConfigRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        RemoteConfigRepositoryImpl remoteConfigRepositoryImpl = new RemoteConfigRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return remoteConfigRepositoryImpl;
    }

    public static RemoteConfigRepositoryImpl_Factory IsEnabledMessage(Provider<FirebaseRemoteConfig> provider, Provider<Moshi> provider2) {
        int i = 2 % 2;
        RemoteConfigRepositoryImpl_Factory remoteConfigRepositoryImpl_Factory = new RemoteConfigRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return remoteConfigRepositoryImpl_Factory;
    }
}
