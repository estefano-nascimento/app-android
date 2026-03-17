package br.com.xpinc.pix.withdraw.places.presentation;

import br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.withdraw.places.domain.interactor.IPixWithdrawPlacesInteractor;
import br.com.xpinc.pix.withdraw.places.presentation.analytics.IPixWithdrawPlacesAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawPlacesViewModel_Factory implements Factory<PixWithdrawPlacesViewModel> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<IPixWithdrawPlacesInteractor> ColorUtils;
    private final Provider<DispatcherFacade> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;
    private final Provider<PixWithdrawSearchData> IsEnabledMessage;
    private final Provider<IPixWithdrawPlacesAnalytics> IsEnabledMessageCompanion;
    private final Provider<IPixWithdrawPlacesUIModel> ToggleMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawPlacesViewModel pixWithdrawPlacesViewModelColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pixWithdrawPlacesViewModelColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixWithdrawPlacesViewModel_Factory(Provider<IPixWithdrawPlacesInteractor> provider, Provider<IReporter> provider2, Provider<DispatcherFacade> provider3, Provider<IPixWithdrawPlacesUIModel> provider4, Provider<PixWithdrawSearchData> provider5, Provider<IPixWithdrawPlacesAnalytics> provider6) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
        this.ToggleMessage = provider4;
        this.IsEnabledMessage = provider5;
        this.IsEnabledMessageCompanion = provider6;
    }

    private PixWithdrawPlacesViewModel ColorUtils() {
        int i = 2 % 2;
        PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel = new PixWithdrawPlacesViewModel(this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ToggleMessage.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlacesViewModel;
    }

    public static PixWithdrawPlacesViewModel_Factory ColorUtils(Provider<IPixWithdrawPlacesInteractor> provider, Provider<IReporter> provider2, Provider<DispatcherFacade> provider3, Provider<IPixWithdrawPlacesUIModel> provider4, Provider<PixWithdrawSearchData> provider5, Provider<IPixWithdrawPlacesAnalytics> provider6) {
        int i = 2 % 2;
        PixWithdrawPlacesViewModel_Factory pixWithdrawPlacesViewModel_Factory = new PixWithdrawPlacesViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawPlacesViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
