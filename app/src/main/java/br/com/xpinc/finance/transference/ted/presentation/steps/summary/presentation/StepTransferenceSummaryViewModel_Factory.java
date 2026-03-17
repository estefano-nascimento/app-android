package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.analytics.ITransferenceSummaryAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.ITransferenceSummaryInteractor;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepTransferenceSummaryViewModel_Factory implements Factory<StepTransferenceSummaryViewModel> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<ITransferenceSummaryInteractor> ColorUtils;
    private final Provider<IStepTransferenceSummaryUIModel> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<ITransferenceSummaryAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stepTransferenceSummaryViewModelColorUtilsCompanion;
    }

    private StepTransferenceSummaryViewModel_Factory(Provider<ITransferenceSummaryInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IStepTransferenceSummaryUIModel> provider3, Provider<IReporter> provider4, Provider<ITransferenceSummaryAnalytics> provider5) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.IsEnabledMessageCompanion = provider5;
    }

    private StepTransferenceSummaryViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel = new StepTransferenceSummaryViewModel(this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 29;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 81 / 0;
        }
        return stepTransferenceSummaryViewModel;
    }

    public static StepTransferenceSummaryViewModel_Factory IsEnabledMessage(Provider<ITransferenceSummaryInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IStepTransferenceSummaryUIModel> provider3, Provider<IReporter> provider4, Provider<ITransferenceSummaryAnalytics> provider5) {
        int i = 2 % 2;
        StepTransferenceSummaryViewModel_Factory stepTransferenceSummaryViewModel_Factory = new StepTransferenceSummaryViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 115;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return stepTransferenceSummaryViewModel_Factory;
        }
        throw null;
    }
}
