package br.com.xpinc.credit.rotativeloan.presentation.payment.partial;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentPartialRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics.RotativeLoanPaymentPartialAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentPartialViewModel_Factory implements Factory<RotativeLoanPaymentPartialViewModel> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<RotativeLoanPaymentPartialAnalytics> ColorUtilsCompanion;
    private final Provider<String> FlutterError;
    private final Provider<RotativeLoanPaymentPartialRepository> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = Messages_gKt + 47;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanPaymentPartialViewModelIsEnabledMessageCompanion;
    }

    private RotativeLoanPaymentPartialViewModel_Factory(Provider<String> provider, Provider<RotativeLoanPaymentPartialRepository> provider2, Provider<RotativeLoanPaymentPartialAnalytics> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.FlutterError = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtilsCompanion = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessageCompanion = provider5;
    }

    private RotativeLoanPaymentPartialViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel = new RotativeLoanPaymentPartialViewModel(this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessageCompanion + 107;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 39 / 0;
        }
        return rotativeLoanPaymentPartialViewModel;
    }

    public static RotativeLoanPaymentPartialViewModel_Factory ColorUtils(Provider<String> provider, Provider<RotativeLoanPaymentPartialRepository> provider2, Provider<RotativeLoanPaymentPartialAnalytics> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        RotativeLoanPaymentPartialViewModel_Factory rotativeLoanPaymentPartialViewModel_Factory = new RotativeLoanPaymentPartialViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentPartialViewModel_Factory;
    }
}
