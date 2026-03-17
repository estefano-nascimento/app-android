package br.com.xpinc.riskgenius.scheduledterm.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.scheduledterm.domain.GetScheduledTermUseCase;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PortfolioRiskScheduledTermWidgetViewModel_Factory implements Factory<PortfolioRiskScheduledTermWidgetViewModel> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<GetScheduledTermUseCase> ColorUtils;
    private final Provider<Scheduler> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        PortfolioRiskScheduledTermWidgetViewModel portfolioRiskScheduledTermWidgetViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 99;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return portfolioRiskScheduledTermWidgetViewModelIsEnabledMessageCompanion;
    }

    private PortfolioRiskScheduledTermWidgetViewModel_Factory(Provider<GetScheduledTermUseCase> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<IReporter> provider4) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessage = provider4;
    }

    private PortfolioRiskScheduledTermWidgetViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PortfolioRiskScheduledTermWidgetViewModel portfolioRiskScheduledTermWidgetViewModel = new PortfolioRiskScheduledTermWidgetViewModel(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return portfolioRiskScheduledTermWidgetViewModel;
    }

    public static PortfolioRiskScheduledTermWidgetViewModel_Factory ColorUtilsCompanion(Provider<GetScheduledTermUseCase> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<IReporter> provider4) {
        int i = 2 % 2;
        PortfolioRiskScheduledTermWidgetViewModel_Factory portfolioRiskScheduledTermWidgetViewModel_Factory = new PortfolioRiskScheduledTermWidgetViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = WakelockPlusApi + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return portfolioRiskScheduledTermWidgetViewModel_Factory;
    }
}
