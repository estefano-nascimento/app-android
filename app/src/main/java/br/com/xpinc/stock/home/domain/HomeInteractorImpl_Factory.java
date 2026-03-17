package br.com.xpinc.stock.home.domain;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.home.data.HomeRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class HomeInteractorImpl_Factory implements Factory<HomeInteractorImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<RemoteConfigRepository> FlutterError;
    private final Provider<HomeRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        HomeInteractorImpl homeInteractorImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return homeInteractorImplFlutterError;
    }

    private HomeInteractorImpl_Factory(Provider<HomeRepository> provider, Provider<RemoteConfigRepository> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
    }

    private HomeInteractorImpl FlutterError() {
        int i = 2 % 2;
        HomeInteractorImpl homeInteractorImpl = new HomeInteractorImpl(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 32 / 0;
        }
        return homeInteractorImpl;
    }

    public static HomeInteractorImpl_Factory ColorUtilsCompanion(Provider<HomeRepository> provider, Provider<RemoteConfigRepository> provider2) {
        int i = 2 % 2;
        HomeInteractorImpl_Factory homeInteractorImpl_Factory = new HomeInteractorImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return homeInteractorImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
