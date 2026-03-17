package br.com.xpinc.stock.services.list.domain;

import br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractor;
import br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesTabLandingPageInteractorImpl_Factory implements Factory<NewServicesTabLandingPageInteractorImpl> {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<RemoteConfigRepository> ColorUtils;
    private final Provider<OtpProviderInteractor> ColorUtilsCompanion;
    private final Provider<AntifraudInteractor> FlutterError;
    private final Provider<NewServicesTabLandingPageRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImplIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApi + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return newServicesTabLandingPageInteractorImplIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private NewServicesTabLandingPageInteractorImpl_Factory(Provider<NewServicesTabLandingPageRepository> provider, Provider<OtpProviderInteractor> provider2, Provider<AntifraudInteractor> provider3, Provider<RemoteConfigRepository> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
        this.ColorUtils = provider4;
    }

    private NewServicesTabLandingPageInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImpl = new NewServicesTabLandingPageInteractorImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 107;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return newServicesTabLandingPageInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static NewServicesTabLandingPageInteractorImpl_Factory ColorUtilsCompanion(Provider<NewServicesTabLandingPageRepository> provider, Provider<OtpProviderInteractor> provider2, Provider<AntifraudInteractor> provider3, Provider<RemoteConfigRepository> provider4) {
        int i = 2 % 2;
        NewServicesTabLandingPageInteractorImpl_Factory newServicesTabLandingPageInteractorImpl_Factory = new NewServicesTabLandingPageInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = WakelockPlusApi + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabLandingPageInteractorImpl_Factory;
    }
}
