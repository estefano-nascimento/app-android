package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveInteractor;
import br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveLogFactory;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IUUIDGenerationStrategy;
import br.com.xpinc.finance.logger.IFinanceUILogger;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BiometryRegistrationIncentiveViewModel_Factory implements Factory<BiometryRegistrationIncentiveViewModel> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IFinanceUILogger> ColorUtils;
    private final Provider<IBiometryRegistrationIncentiveLogFactory> ColorUtilsCompanion;
    private final Provider<FinanceAntifraudCommand> FlutterError;
    private final Provider<DispatcherFacade> IsEnabledMessage;
    private final Provider<IBiometryRegistrationIncentiveInteractor> IsEnabledMessageCompanion;
    private final Provider<IBiometryRegistrationIncentiveUIModel> ToggleMessage;
    private final Provider<IUUIDGenerationStrategy> ToggleMessageCompanion;
    private final Provider<IReporter> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return biometryRegistrationIncentiveViewModelColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BiometryRegistrationIncentiveViewModel_Factory(Provider<IBiometryRegistrationIncentiveUIModel> provider, Provider<IBiometryRegistrationIncentiveInteractor> provider2, Provider<IReporter> provider3, Provider<DispatcherFacade> provider4, Provider<FinanceAntifraudCommand> provider5, Provider<IBiometryRegistrationIncentiveLogFactory> provider6, Provider<IFinanceUILogger> provider7, Provider<IUUIDGenerationStrategy> provider8) {
        this.ToggleMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.WakelockPlusApi = provider3;
        this.IsEnabledMessage = provider4;
        this.FlutterError = provider5;
        this.ColorUtilsCompanion = provider6;
        this.ColorUtils = provider7;
        this.ToggleMessageCompanion = provider8;
    }

    private BiometryRegistrationIncentiveViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = new BiometryRegistrationIncentiveViewModel(this.ToggleMessage.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.ToggleMessageCompanion.get());
        int i2 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveViewModel;
    }

    public static BiometryRegistrationIncentiveViewModel_Factory IsEnabledMessage(Provider<IBiometryRegistrationIncentiveUIModel> provider, Provider<IBiometryRegistrationIncentiveInteractor> provider2, Provider<IReporter> provider3, Provider<DispatcherFacade> provider4, Provider<FinanceAntifraudCommand> provider5, Provider<IBiometryRegistrationIncentiveLogFactory> provider6, Provider<IFinanceUILogger> provider7, Provider<IUUIDGenerationStrategy> provider8) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel_Factory biometryRegistrationIncentiveViewModel_Factory = new BiometryRegistrationIncentiveViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = WakelockPlusApiCompanion + 23;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return biometryRegistrationIncentiveViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
