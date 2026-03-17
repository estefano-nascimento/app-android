package br.com.xpinc.credit.rotativeloan.presentation.payment.resume;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentResumeRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanPaymentResumeAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentResumeViewModel_Factory implements Factory<RotativeLoanPaymentResumeViewModel> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<String> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<RotativeLoanPaymentResumeAnalytics> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;
    private final Provider<RotativeLoanPaymentResumeRepository> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private RotativeLoanPaymentResumeViewModel_Factory(Provider<String> provider, Provider<String> provider2, Provider<RotativeLoanPaymentResumeAnalytics> provider3, Provider<RotativeLoanPaymentResumeRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.ToggleMessageCompanion = provider4;
        this.ColorUtilsCompanion = provider5;
        this.FlutterError = provider6;
    }

    private RotativeLoanPaymentResumeViewModel FlutterError() {
        int i = 2 % 2;
        RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel = new RotativeLoanPaymentResumeViewModel(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 85 / 0;
        }
        return rotativeLoanPaymentResumeViewModel;
    }

    public static RotativeLoanPaymentResumeViewModel_Factory FlutterError(Provider<String> provider, Provider<String> provider2, Provider<RotativeLoanPaymentResumeAnalytics> provider3, Provider<RotativeLoanPaymentResumeRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        int i = 2 % 2;
        RotativeLoanPaymentResumeViewModel_Factory rotativeLoanPaymentResumeViewModel_Factory = new RotativeLoanPaymentResumeViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
        return rotativeLoanPaymentResumeViewModel_Factory;
    }
}
