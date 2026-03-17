package br.com.xpinc.finance.loading.data.repository;

import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IIsFlutterHomeEnabledFeatureToggle;
import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LoadingHomeRepository_Factory implements Factory<LoadingHomeRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IIsFlutterHomeEnabledFeatureToggle> ColorUtils;
    private final Provider<FirebaseRemoteConfig> FlutterError;
    private final Provider<IDigitalAccountRequestHandler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LoadingHomeRepository_Factory(Provider<IDigitalAccountRequestHandler> provider, Provider<FirebaseRemoteConfig> provider2, Provider<IIsFlutterHomeEnabledFeatureToggle> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
    }

    private LoadingHomeRepository ColorUtils() {
        int i = 2 % 2;
        LoadingHomeRepository loadingHomeRepository = new LoadingHomeRepository(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return loadingHomeRepository;
    }

    public static LoadingHomeRepository_Factory ColorUtils(Provider<IDigitalAccountRequestHandler> provider, Provider<FirebaseRemoteConfig> provider2, Provider<IIsFlutterHomeEnabledFeatureToggle> provider3) {
        int i = 2 % 2;
        LoadingHomeRepository_Factory loadingHomeRepository_Factory = new LoadingHomeRepository_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return loadingHomeRepository_Factory;
    }
}
