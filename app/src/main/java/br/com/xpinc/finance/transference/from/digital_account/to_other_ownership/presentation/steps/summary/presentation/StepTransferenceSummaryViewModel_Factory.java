package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.analytics.IStepTransferenceSummaryAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.interactor.IStepTransferenceSummaryInteractor;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepTransferenceSummaryViewModel_Factory implements Factory<StepTransferenceSummaryViewModel> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Provider<IReporter> ColorUtils;
    private final Provider<IStepTransferenceSummaryInteractor> ColorUtilsCompanion;
    private final Provider<IStepTransferenceSummaryUIModel> FlutterError;
    private final Provider<SchedulerFacade> IsEnabledMessage;
    private final Provider<IStepTransferenceSummaryAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 53;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stepTransferenceSummaryViewModelColorUtilsCompanion;
    }

    private StepTransferenceSummaryViewModel_Factory(Provider<SchedulerFacade> provider, Provider<IStepTransferenceSummaryInteractor> provider2, Provider<IStepTransferenceSummaryAnalytics> provider3, Provider<IReporter> provider4, Provider<IStepTransferenceSummaryUIModel> provider5) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtils = provider4;
        this.FlutterError = provider5;
    }

    private StepTransferenceSummaryViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel = new StepTransferenceSummaryViewModel(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ToggleMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 84 / 0;
        }
        return stepTransferenceSummaryViewModel;
    }

    public static StepTransferenceSummaryViewModel_Factory ColorUtils(Provider<SchedulerFacade> provider, Provider<IStepTransferenceSummaryInteractor> provider2, Provider<IStepTransferenceSummaryAnalytics> provider3, Provider<IReporter> provider4, Provider<IStepTransferenceSummaryUIModel> provider5) {
        int i = 2 % 2;
        StepTransferenceSummaryViewModel_Factory stepTransferenceSummaryViewModel_Factory = new StepTransferenceSummaryViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = Messages_gKt + 35;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stepTransferenceSummaryViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
