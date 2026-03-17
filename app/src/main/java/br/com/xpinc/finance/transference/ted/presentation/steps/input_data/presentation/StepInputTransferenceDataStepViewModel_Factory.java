package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.analytics.IInputTransferenceDataAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.IInputTransferenceDataInteractor;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceDataStepViewModel_Factory implements Factory<StepInputTransferenceDataStepViewModel> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    private final Provider<SchedulerFacade> ColorUtils;
    private final Provider<IReporter> FlutterError;
    private final Provider<IInputTransferenceDataInteractor> IsEnabledMessage;
    private final Provider<IInputTransferenceDataAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 33;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return stepInputTransferenceDataStepViewModelIsEnabledMessageCompanion;
    }

    private StepInputTransferenceDataStepViewModel_Factory(Provider<IInputTransferenceDataInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IInputTransferenceDataAnalytics> provider3, Provider<IReporter> provider4) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.FlutterError = provider4;
    }

    private StepInputTransferenceDataStepViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel = new StepInputTransferenceDataStepViewModel(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stepInputTransferenceDataStepViewModel;
    }

    public static StepInputTransferenceDataStepViewModel_Factory FlutterError(Provider<IInputTransferenceDataInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IInputTransferenceDataAnalytics> provider3, Provider<IReporter> provider4) {
        int i = 2 % 2;
        StepInputTransferenceDataStepViewModel_Factory stepInputTransferenceDataStepViewModel_Factory = new StepInputTransferenceDataStepViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = ToggleMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stepInputTransferenceDataStepViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
