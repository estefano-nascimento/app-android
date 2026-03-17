package br.com.xpinc.stock.home.investment.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.stock.home.investment.domain.InvestmentAnalytics;
import br.com.xpinc.stock.home.investment.domain.InvestmentInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentViewModel_Factory implements Factory<InvestmentViewModel> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final Provider<AuthRepository> ColorUtils;
    private final Provider<InvestmentInteractor> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<InvestmentAnalytics> IsEnabledMessage;
    private final Provider<CrashReporter> IsEnabledMessageCompanion;
    private final Provider<Scheduler> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentViewModel investmentViewModelColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        return investmentViewModelColorUtilsCompanion;
    }

    private InvestmentViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<CrashReporter> provider3, Provider<InvestmentInteractor> provider4, Provider<AuthRepository> provider5, Provider<InvestmentAnalytics> provider6) {
        this.WakelockPlusApiCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtilsCompanion = provider4;
        this.ColorUtils = provider5;
        this.IsEnabledMessage = provider6;
    }

    private InvestmentViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        InvestmentViewModel investmentViewModel = new InvestmentViewModel(this.WakelockPlusApiCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessage + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return investmentViewModel;
    }

    public static InvestmentViewModel_Factory FlutterError(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<CrashReporter> provider3, Provider<InvestmentInteractor> provider4, Provider<AuthRepository> provider5, Provider<InvestmentAnalytics> provider6) {
        int i = 2 % 2;
        InvestmentViewModel_Factory investmentViewModel_Factory = new InvestmentViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = Messages_gKt + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return investmentViewModel_Factory;
    }
}
