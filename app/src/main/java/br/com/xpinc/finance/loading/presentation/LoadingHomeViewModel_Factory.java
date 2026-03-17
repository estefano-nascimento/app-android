package br.com.xpinc.finance.loading.presentation;

import br.com.xpinc.finance.loading.domain.interactor.ILoadingHomeInteractor;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LoadingHomeViewModel_Factory implements Factory<LoadingHomeViewModel> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> FlutterError;
    private final Provider<ILoadingHomeInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LoadingHomeViewModel_Factory(Provider<SchedulerFacade> provider, Provider<IReporter> provider2, Provider<ILoadingHomeInteractor> provider3) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private LoadingHomeViewModel FlutterError() {
        int i = 2 % 2;
        LoadingHomeViewModel loadingHomeViewModel = new LoadingHomeViewModel(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return loadingHomeViewModel;
    }

    public static LoadingHomeViewModel_Factory ColorUtils(Provider<SchedulerFacade> provider, Provider<IReporter> provider2, Provider<ILoadingHomeInteractor> provider3) {
        int i = 2 % 2;
        LoadingHomeViewModel_Factory loadingHomeViewModel_Factory = new LoadingHomeViewModel_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return loadingHomeViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
