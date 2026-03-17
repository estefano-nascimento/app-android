package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.transference.new_experience.ISummaryTEDScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceValueViewModel_Factory implements Factory<StepInputTransferenceValueViewModel> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<IInputTransferenceValueInteractor> ColorUtils;
    private final Provider<IOverdraftFeatureToggle> ColorUtilsCompanion;
    private final Provider<IDateHelper> FlutterError;
    private final Provider<IInputTransferenceValueAnalytics> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;
    private final Provider<IStepInputTransferenceValueUIModel> Messages_gKt;
    private final Provider<ISummaryTEDScreenInFlutterFeatureToggle> WakelockPlusApi;
    private final Provider<SchedulerFacade> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessage + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stepInputTransferenceValueViewModelColorUtilsCompanion;
        }
        throw null;
    }

    private StepInputTransferenceValueViewModel_Factory(Provider<SchedulerFacade> provider, Provider<IInputTransferenceValueInteractor> provider2, Provider<IReporter> provider3, Provider<IStepInputTransferenceValueUIModel> provider4, Provider<IDateHelper> provider5, Provider<IInputTransferenceValueAnalytics> provider6, Provider<IOverdraftFeatureToggle> provider7, Provider<ISummaryTEDScreenInFlutterFeatureToggle> provider8) {
        this.WakelockPlusApiCompanion = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.Messages_gKt = provider4;
        this.FlutterError = provider5;
        this.IsEnabledMessage = provider6;
        this.ColorUtilsCompanion = provider7;
        this.WakelockPlusApi = provider8;
    }

    private StepInputTransferenceValueViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = new StepInputTransferenceValueViewModel(this.WakelockPlusApiCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.Messages_gKt.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApi.get());
        int i2 = ToggleMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 9 / 0;
        }
        return stepInputTransferenceValueViewModel;
    }

    public static StepInputTransferenceValueViewModel_Factory ColorUtils(Provider<SchedulerFacade> provider, Provider<IInputTransferenceValueInteractor> provider2, Provider<IReporter> provider3, Provider<IStepInputTransferenceValueUIModel> provider4, Provider<IDateHelper> provider5, Provider<IInputTransferenceValueAnalytics> provider6, Provider<IOverdraftFeatureToggle> provider7, Provider<ISummaryTEDScreenInFlutterFeatureToggle> provider8) {
        int i = 2 % 2;
        StepInputTransferenceValueViewModel_Factory stepInputTransferenceValueViewModel_Factory = new StepInputTransferenceValueViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = ToggleMessageCompanion + 35;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stepInputTransferenceValueViewModel_Factory;
        }
        throw null;
    }
}
