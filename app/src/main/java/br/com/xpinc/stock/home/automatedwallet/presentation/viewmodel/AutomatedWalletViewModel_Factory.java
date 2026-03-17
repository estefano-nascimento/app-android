package br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalytics;
import br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AutomatedWalletViewModel_Factory implements Factory<AutomatedWalletViewModel> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<CrashReporter> ColorUtilsCompanion;
    private final Provider<AutomatedWalletAnalytics> FlutterError;
    private final Provider<AutomatedWalletInteractor> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletViewModel automatedWalletViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return automatedWalletViewModelIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AutomatedWalletViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<AutomatedWalletInteractor> provider3, Provider<CrashReporter> provider4, Provider<AutomatedWalletAnalytics> provider5) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtilsCompanion = provider4;
        this.FlutterError = provider5;
    }

    private AutomatedWalletViewModel IsEnabledMessage() {
        int i = 2 % 2;
        AutomatedWalletViewModel automatedWalletViewModel = new AutomatedWalletViewModel(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = WakelockPlusApi + 9;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 3 / 0;
        }
        return automatedWalletViewModel;
    }

    public static AutomatedWalletViewModel_Factory ColorUtils(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<AutomatedWalletInteractor> provider3, Provider<CrashReporter> provider4, Provider<AutomatedWalletAnalytics> provider5) {
        int i = 2 % 2;
        AutomatedWalletViewModel_Factory automatedWalletViewModel_Factory = new AutomatedWalletViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = Messages_gKt + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return automatedWalletViewModel_Factory;
    }
}
