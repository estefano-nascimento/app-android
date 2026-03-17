package br.com.xpinc.mobile.commons.remoteconfig;

import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigCache;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteConfigLifecycleObserver_Factory implements Factory<RemoteConfigLifecycleObserver> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IReporter> ColorUtils;
    private final Provider<FirebaseRemoteConfig> FlutterError;
    private final Provider<RemoteConfigCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        RemoteConfigLifecycleObserver remoteConfigLifecycleObserverIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 84 / 0;
        }
        return remoteConfigLifecycleObserverIsEnabledMessage;
    }

    private RemoteConfigLifecycleObserver_Factory(Provider<FirebaseRemoteConfig> provider, Provider<RemoteConfigCache> provider2, Provider<IReporter> provider3) {
        this.FlutterError = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
    }

    private RemoteConfigLifecycleObserver IsEnabledMessage() {
        int i = 2 % 2;
        RemoteConfigLifecycleObserver remoteConfigLifecycleObserver = new RemoteConfigLifecycleObserver(this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return remoteConfigLifecycleObserver;
    }

    public static RemoteConfigLifecycleObserver_Factory IsEnabledMessage(Provider<FirebaseRemoteConfig> provider, Provider<RemoteConfigCache> provider2, Provider<IReporter> provider3) {
        int i = 2 % 2;
        RemoteConfigLifecycleObserver_Factory remoteConfigLifecycleObserver_Factory = new RemoteConfigLifecycleObserver_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return remoteConfigLifecycleObserver_Factory;
    }
}
