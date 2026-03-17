package br.com.xpinc.riskgenius.summary.presentation;

import br.com.xpinc.riskgenius.summary.domain.GetSummaryUseCase;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PortfolioRiskSummaryWidgetViewModel_Factory implements Factory<PortfolioRiskSummaryWidgetViewModel> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<GetSummaryUseCase> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PortfolioRiskSummaryWidgetViewModel portfolioRiskSummaryWidgetViewModelIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return portfolioRiskSummaryWidgetViewModelIsEnabledMessage;
    }

    private PortfolioRiskSummaryWidgetViewModel_Factory(Provider<GetSummaryUseCase> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.FlutterError = provider3;
    }

    private PortfolioRiskSummaryWidgetViewModel IsEnabledMessage() {
        int i = 2 % 2;
        PortfolioRiskSummaryWidgetViewModel portfolioRiskSummaryWidgetViewModel = new PortfolioRiskSummaryWidgetViewModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return portfolioRiskSummaryWidgetViewModel;
    }

    public static PortfolioRiskSummaryWidgetViewModel_Factory ColorUtilsCompanion(Provider<GetSummaryUseCase> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3) {
        int i = 2 % 2;
        PortfolioRiskSummaryWidgetViewModel_Factory portfolioRiskSummaryWidgetViewModel_Factory = new PortfolioRiskSummaryWidgetViewModel_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return portfolioRiskSummaryWidgetViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
