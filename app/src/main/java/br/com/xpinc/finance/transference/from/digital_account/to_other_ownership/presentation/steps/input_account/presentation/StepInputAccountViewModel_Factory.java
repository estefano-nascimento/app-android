package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.analytics.IStepInputAccountAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.interactor.IAccountDetailsInteractor;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputAccountViewModel_Factory implements Factory<StepInputAccountViewModel> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final Provider<IReporter> ColorUtils;
    private final Provider<IUsingXPAccountTransferenceBuilder> ColorUtilsCompanion;
    private final Provider<IAccountDetailsInteractor> FlutterError;
    private final Provider<IStepInputAccountAnalytics> IsEnabledMessage;
    private final Provider<SchedulerFacade> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StepInputAccountViewModel stepInputAccountViewModelFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 1;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stepInputAccountViewModelFlutterError;
    }

    private StepInputAccountViewModel_Factory(Provider<SchedulerFacade> provider, Provider<IReporter> provider2, Provider<IAccountDetailsInteractor> provider3, Provider<IUsingXPAccountTransferenceBuilder> provider4, Provider<IStepInputAccountAnalytics> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
        this.ColorUtilsCompanion = provider4;
        this.IsEnabledMessage = provider5;
    }

    private StepInputAccountViewModel FlutterError() {
        int i = 2 % 2;
        StepInputAccountViewModel stepInputAccountViewModel = new StepInputAccountViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApi + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return stepInputAccountViewModel;
    }

    public static StepInputAccountViewModel_Factory ColorUtilsCompanion(Provider<SchedulerFacade> provider, Provider<IReporter> provider2, Provider<IAccountDetailsInteractor> provider3, Provider<IUsingXPAccountTransferenceBuilder> provider4, Provider<IStepInputAccountAnalytics> provider5) {
        int i = 2 % 2;
        StepInputAccountViewModel_Factory stepInputAccountViewModel_Factory = new StepInputAccountViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApi + 13;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return stepInputAccountViewModel_Factory;
        }
        throw null;
    }
}
