package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceValueViewModel_Factory implements Factory<StepInputTransferenceValueViewModel> {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final Provider<SchedulerFacade> ColorUtils;
    private final Provider<IDateHelper> ColorUtilsCompanion;
    private final Provider<IInputTransferenceValueInteractor> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<IInputTransferenceValueAnalytics> IsEnabledMessageCompanion;
    private final Provider<IStepInputTransferenceValueUIModel> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StepInputTransferenceValueViewModel_Factory(Provider<SchedulerFacade> provider, Provider<IInputTransferenceValueInteractor> provider2, Provider<IReporter> provider3, Provider<IStepInputTransferenceValueUIModel> provider4, Provider<IDateHelper> provider5, Provider<IInputTransferenceValueAnalytics> provider6) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
        this.WakelockPlusApi = provider4;
        this.ColorUtilsCompanion = provider5;
        this.IsEnabledMessageCompanion = provider6;
    }

    private StepInputTransferenceValueViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = new StepInputTransferenceValueViewModel(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.WakelockPlusApi.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessage + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stepInputTransferenceValueViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StepInputTransferenceValueViewModel_Factory ColorUtils(Provider<SchedulerFacade> provider, Provider<IInputTransferenceValueInteractor> provider2, Provider<IReporter> provider3, Provider<IStepInputTransferenceValueUIModel> provider4, Provider<IDateHelper> provider5, Provider<IInputTransferenceValueAnalytics> provider6) {
        int i = 2 % 2;
        StepInputTransferenceValueViewModel_Factory stepInputTransferenceValueViewModel_Factory = new StepInputTransferenceValueViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return stepInputTransferenceValueViewModel_Factory;
    }
}
