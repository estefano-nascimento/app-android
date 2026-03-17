package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanAutomaticPaymentRepository;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics.RotativeLoanAutomaticPaymentAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanAutomaticPaymentViewModel_Factory implements Factory<RotativeLoanAutomaticPaymentViewModel> {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<RotativeLoanAutomaticPaymentRepository> IsEnabledMessage;
    private final Provider<RotativeLoanAutomaticPaymentAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModelFlutterError = FlutterError();
        int i4 = ColorUtils + 65;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanAutomaticPaymentViewModelFlutterError;
    }

    private RotativeLoanAutomaticPaymentViewModel_Factory(Provider<RotativeLoanAutomaticPaymentRepository> provider, Provider<RotativeLoanAutomaticPaymentAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtilsCompanion = provider3;
        this.FlutterError = provider4;
    }

    private RotativeLoanAutomaticPaymentViewModel FlutterError() {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel = new RotativeLoanAutomaticPaymentViewModel(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 87;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
        return rotativeLoanAutomaticPaymentViewModel;
    }

    public static RotativeLoanAutomaticPaymentViewModel_Factory IsEnabledMessageCompanion(Provider<RotativeLoanAutomaticPaymentRepository> provider, Provider<RotativeLoanAutomaticPaymentAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentViewModel_Factory rotativeLoanAutomaticPaymentViewModel_Factory = new RotativeLoanAutomaticPaymentViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtils + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanAutomaticPaymentViewModel_Factory;
    }
}
