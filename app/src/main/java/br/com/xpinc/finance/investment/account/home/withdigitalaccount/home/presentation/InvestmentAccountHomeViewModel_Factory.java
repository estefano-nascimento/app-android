package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics.IInvestmentHomeAccountAnalytics;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.interactor.IInvestmentAccountHomeInteractor;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeViewModel_Factory implements Factory<InvestmentAccountHomeViewModel> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<IInvestmentAccountHomeInteractor> ColorUtils;
    private final Provider<IInvestmentHomeAccountAnalytics> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeViewModel investmentAccountHomeViewModelFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentAccountHomeViewModelFlutterError;
        }
        throw null;
    }

    private InvestmentAccountHomeViewModel_Factory(Provider<IInvestmentAccountHomeInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IReporter> provider3, Provider<Resources> provider4, Provider<IInvestmentHomeAccountAnalytics> provider5) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private InvestmentAccountHomeViewModel FlutterError() {
        int i = 2 % 2;
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = new InvestmentAccountHomeViewModel(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountHomeViewModel_Factory IsEnabledMessage(Provider<IInvestmentAccountHomeInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IReporter> provider3, Provider<Resources> provider4, Provider<IInvestmentHomeAccountAnalytics> provider5) {
        int i = 2 % 2;
        InvestmentAccountHomeViewModel_Factory investmentAccountHomeViewModel_Factory = new InvestmentAccountHomeViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 61 / 0;
        }
        return investmentAccountHomeViewModel_Factory;
    }
}
