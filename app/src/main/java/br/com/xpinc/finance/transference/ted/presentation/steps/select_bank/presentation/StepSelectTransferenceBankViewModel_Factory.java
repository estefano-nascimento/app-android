package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.IStepSelectTransferenceBankInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.IStepSelectTransferenceBankAnalytics;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepSelectTransferenceBankViewModel_Factory implements Factory<StepSelectTransferenceBankViewModel> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<IStepSelectTransferenceBankInteractor> ColorUtils;
    private final Provider<IStepSelectTransferenceBankUIModel> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<IStepSelectTransferenceBankAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stepSelectTransferenceBankViewModelIsEnabledMessageCompanion;
    }

    private StepSelectTransferenceBankViewModel_Factory(Provider<IStepSelectTransferenceBankInteractor> provider, Provider<IStepSelectTransferenceBankUIModel> provider2, Provider<SchedulerFacade> provider3, Provider<IReporter> provider4, Provider<IStepSelectTransferenceBankAnalytics> provider5) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessage = provider4;
        this.IsEnabledMessageCompanion = provider5;
    }

    private StepSelectTransferenceBankViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel = new StepSelectTransferenceBankViewModel(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stepSelectTransferenceBankViewModel;
    }

    public static StepSelectTransferenceBankViewModel_Factory IsEnabledMessage(Provider<IStepSelectTransferenceBankInteractor> provider, Provider<IStepSelectTransferenceBankUIModel> provider2, Provider<SchedulerFacade> provider3, Provider<IReporter> provider4, Provider<IStepSelectTransferenceBankAnalytics> provider5) {
        int i = 2 % 2;
        StepSelectTransferenceBankViewModel_Factory stepSelectTransferenceBankViewModel_Factory = new StepSelectTransferenceBankViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApiCompanion + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stepSelectTransferenceBankViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
