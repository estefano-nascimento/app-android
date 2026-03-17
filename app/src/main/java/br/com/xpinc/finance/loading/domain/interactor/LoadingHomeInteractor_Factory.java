package br.com.xpinc.finance.loading.domain.interactor;

import br.com.xpinc.finance.loading.data.repository.ILoadingHomeRepository;
import br.com.xpinc.finance.loading.domain.usecase.INavigationUseCase;
import br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.InfoDigitalAccountProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LoadingHomeInteractor_Factory implements Factory<LoadingHomeInteractor> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ILoadingHomeRepository> ColorUtils;
    private final Provider<InfoDigitalAccountProvider> ColorUtilsCompanion;
    private final Provider<INavigationUseCase> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LoadingHomeInteractor loadingHomeInteractorFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return loadingHomeInteractorFlutterError;
    }

    private LoadingHomeInteractor_Factory(Provider<ILoadingHomeRepository> provider, Provider<InfoDigitalAccountProvider> provider2, Provider<INavigationUseCase> provider3) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
    }

    private LoadingHomeInteractor FlutterError() {
        int i = 2 % 2;
        LoadingHomeInteractor loadingHomeInteractor = new LoadingHomeInteractor(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return loadingHomeInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static LoadingHomeInteractor_Factory IsEnabledMessage(Provider<ILoadingHomeRepository> provider, Provider<InfoDigitalAccountProvider> provider2, Provider<INavigationUseCase> provider3) {
        int i = 2 % 2;
        LoadingHomeInteractor_Factory loadingHomeInteractor_Factory = new LoadingHomeInteractor_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return loadingHomeInteractor_Factory;
    }
}
