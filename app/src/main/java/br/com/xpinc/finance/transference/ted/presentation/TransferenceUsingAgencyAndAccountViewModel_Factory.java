package br.com.xpinc.finance.transference.ted.presentation;

import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import br.com.xpinc.finance.transference.ted.domain.interactor.ITransferenceUsingAgencyAndAccountInteractor;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountViewModel_Factory implements Factory<TransferenceUsingAgencyAndAccountViewModel> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final Provider<ITransferenceUsingAgencyAndAccountInteractor> ColorUtils;
    private final Provider<FinanceAntifraudCommand> ColorUtilsCompanion;
    private final Provider<Boolean> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<IDigitalAccountFeatureToggle> IsEnabledMessageCompanion;
    private final Provider<SchedulerFacade> Messages_gKt;
    private final Provider<IReporter> ToggleMessage;
    private final Provider<ITransferenceUsingAgencyAndAccountUIModel> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModelFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return transferenceUsingAgencyAndAccountViewModelFlutterError;
    }

    private TransferenceUsingAgencyAndAccountViewModel_Factory(Provider<ITransferenceUsingAgencyAndAccountInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IReporter> provider3, Provider<ITransferenceUsingAgencyAndAccountUIModel> provider4, Provider<Boolean> provider5, Provider<FinanceAntifraudCommand> provider6, Provider<String> provider7, Provider<IDigitalAccountFeatureToggle> provider8) {
        this.ColorUtils = provider;
        this.Messages_gKt = provider2;
        this.ToggleMessage = provider3;
        this.WakelockPlusApiCompanion = provider4;
        this.FlutterError = provider5;
        this.ColorUtilsCompanion = provider6;
        this.IsEnabledMessage = provider7;
        this.IsEnabledMessageCompanion = provider8;
    }

    private TransferenceUsingAgencyAndAccountViewModel FlutterError() {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel = new TransferenceUsingAgencyAndAccountViewModel(this.ColorUtils.get(), this.Messages_gKt.get(), this.ToggleMessage.get(), this.WakelockPlusApiCompanion.get(), this.FlutterError.get().booleanValue(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 91 / 0;
        }
        return transferenceUsingAgencyAndAccountViewModel;
    }

    public static TransferenceUsingAgencyAndAccountViewModel_Factory IsEnabledMessage(Provider<ITransferenceUsingAgencyAndAccountInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IReporter> provider3, Provider<ITransferenceUsingAgencyAndAccountUIModel> provider4, Provider<Boolean> provider5, Provider<FinanceAntifraudCommand> provider6, Provider<String> provider7, Provider<IDigitalAccountFeatureToggle> provider8) {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountViewModel_Factory transferenceUsingAgencyAndAccountViewModel_Factory = new TransferenceUsingAgencyAndAccountViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceUsingAgencyAndAccountViewModel_Factory;
        }
        throw null;
    }
}
