package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.analytics.IInvestmentAccountHomeWithoutActivationAnalytics;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor.IInvestmentAccountHomeWithoutActivationInteractor;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeWithoutActivationViewModel_Factory implements Factory<InvestmentAccountHomeWithoutActivationViewModel> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final Provider<SchedulerFacade> ColorUtils;
    private final Provider<IRunningAppStrategy> ColorUtilsCompanion;
    private final Provider<String> FlutterError;
    private final Provider<IInvestmentAccountHomeWithoutActivationInteractor> IsEnabledMessage;
    private final Provider<IInvestmentAccountHomeWithoutActivationAnalytics> IsEnabledMessageCompanion;
    private final Provider<IInvestmentAccountHomeWithoutActivationUIModel> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModelColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        return investmentAccountHomeWithoutActivationViewModelColorUtils;
    }

    private InvestmentAccountHomeWithoutActivationViewModel_Factory(Provider<IInvestmentAccountHomeWithoutActivationInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IInvestmentAccountHomeWithoutActivationAnalytics> provider3, Provider<IInvestmentAccountHomeWithoutActivationUIModel> provider4, Provider<String> provider5, Provider<IRunningAppStrategy> provider6) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.WakelockPlusApi = provider4;
        this.FlutterError = provider5;
        this.ColorUtilsCompanion = provider6;
    }

    private InvestmentAccountHomeWithoutActivationViewModel ColorUtils() {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationViewModel investmentAccountHomeWithoutActivationViewModel = new InvestmentAccountHomeWithoutActivationViewModel(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApi.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessage + 83;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeWithoutActivationViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountHomeWithoutActivationViewModel_Factory ColorUtils(Provider<IInvestmentAccountHomeWithoutActivationInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IInvestmentAccountHomeWithoutActivationAnalytics> provider3, Provider<IInvestmentAccountHomeWithoutActivationUIModel> provider4, Provider<String> provider5, Provider<IRunningAppStrategy> provider6) {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationViewModel_Factory investmentAccountHomeWithoutActivationViewModel_Factory = new InvestmentAccountHomeWithoutActivationViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = Messages_gKt + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomeWithoutActivationViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
