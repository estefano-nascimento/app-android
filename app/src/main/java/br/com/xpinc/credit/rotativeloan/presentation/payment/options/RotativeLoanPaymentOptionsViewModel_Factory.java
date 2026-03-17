package br.com.xpinc.credit.rotativeloan.presentation.payment.options;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentOptionsRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.options.analytics.RotativeLoanPaymentOptionsAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentOptionsViewModel_Factory implements Factory<RotativeLoanPaymentOptionsViewModel> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<String> FlutterError;
    private final Provider<RotativeLoanPaymentOptionsRepository> IsEnabledMessage;
    private final Provider<RotativeLoanPaymentOptionsAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private RotativeLoanPaymentOptionsViewModel_Factory(Provider<String> provider, Provider<RotativeLoanPaymentOptionsRepository> provider2, Provider<RotativeLoanPaymentOptionsAnalytics> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.FlutterError = provider;
        this.IsEnabledMessage = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtilsCompanion = provider4;
        this.ColorUtils = provider5;
    }

    private RotativeLoanPaymentOptionsViewModel FlutterError() {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel = new RotativeLoanPaymentOptionsViewModel(this.FlutterError.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentOptionsViewModel;
    }

    public static RotativeLoanPaymentOptionsViewModel_Factory ColorUtils(Provider<String> provider, Provider<RotativeLoanPaymentOptionsRepository> provider2, Provider<RotativeLoanPaymentOptionsAnalytics> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsViewModel_Factory rotativeLoanPaymentOptionsViewModel_Factory = new RotativeLoanPaymentOptionsViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApi + 3;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanPaymentOptionsViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
