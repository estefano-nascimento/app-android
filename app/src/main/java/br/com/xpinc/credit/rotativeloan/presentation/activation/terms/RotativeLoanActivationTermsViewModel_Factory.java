package br.com.xpinc.credit.rotativeloan.presentation.activation.terms;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationTermsRepository;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics.RotativeLoanActivationTermsAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationTermsViewModel_Factory implements Factory<RotativeLoanActivationTermsViewModel> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<RotativeLoanActivationTermsRepository> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<RotativeLoanActivationTermsAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private RotativeLoanActivationTermsViewModel_Factory(Provider<RotativeLoanActivationTermsRepository> provider, Provider<RotativeLoanActivationTermsAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessage = provider4;
    }

    private RotativeLoanActivationTermsViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel = new RotativeLoanActivationTermsViewModel(this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanActivationTermsViewModel;
        }
        throw null;
    }

    public static RotativeLoanActivationTermsViewModel_Factory IsEnabledMessage(Provider<RotativeLoanActivationTermsRepository> provider, Provider<RotativeLoanActivationTermsAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        int i = 2 % 2;
        RotativeLoanActivationTermsViewModel_Factory rotativeLoanActivationTermsViewModel_Factory = new RotativeLoanActivationTermsViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 105;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
        return rotativeLoanActivationTermsViewModel_Factory;
    }
}
