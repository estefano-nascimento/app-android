package br.com.xpinc.mobile.commons.network.data;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkRemoteConfigImpl_Factory implements Factory<NetworkRemoteConfigImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<FirebaseRemoteConfig> FlutterError;
    private final Provider<SelectedEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private NetworkRemoteConfigImpl_Factory(Provider<FirebaseRemoteConfig> provider, Provider<SelectedEnvironment> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private NetworkRemoteConfigImpl IsEnabledMessage() {
        int i = 2 % 2;
        NetworkRemoteConfigImpl networkRemoteConfigImpl = new NetworkRemoteConfigImpl(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return networkRemoteConfigImpl;
    }

    public static NetworkRemoteConfigImpl_Factory ColorUtilsCompanion(Provider<FirebaseRemoteConfig> provider, Provider<SelectedEnvironment> provider2) {
        int i = 2 % 2;
        NetworkRemoteConfigImpl_Factory networkRemoteConfigImpl_Factory = new NetworkRemoteConfigImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return networkRemoteConfigImpl_Factory;
    }
}
