package br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanDeactivationReasonRepository;
import br.com.xpinc.credit.rotativeloan.domain.usecase.RotativeLoanDeactivationReasonErrorUseCase;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics.RotativeLoanDeactivationReasonAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanDeactivationReasonViewModel_Factory implements Factory<RotativeLoanDeactivationReasonViewModel> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<RotativeLoanDeactivationReasonRepository> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<RotativeLoanDeactivationReasonAnalytics> IsEnabledMessage;
    private final Provider<RotativeLoanDeactivationReasonErrorUseCase> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModelColorUtils = ColorUtils();
        int i4 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanDeactivationReasonViewModelColorUtils;
    }

    private RotativeLoanDeactivationReasonViewModel_Factory(Provider<RotativeLoanDeactivationReasonAnalytics> provider, Provider<RotativeLoanDeactivationReasonRepository> provider2, Provider<RotativeLoanDeactivationReasonErrorUseCase> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtils = provider4;
        this.FlutterError = provider5;
    }

    private RotativeLoanDeactivationReasonViewModel ColorUtils() {
        int i = 2 % 2;
        RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel = new RotativeLoanDeactivationReasonViewModel(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = WakelockPlusApiCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanDeactivationReasonViewModel;
    }

    public static RotativeLoanDeactivationReasonViewModel_Factory FlutterError(Provider<RotativeLoanDeactivationReasonAnalytics> provider, Provider<RotativeLoanDeactivationReasonRepository> provider2, Provider<RotativeLoanDeactivationReasonErrorUseCase> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        RotativeLoanDeactivationReasonViewModel_Factory rotativeLoanDeactivationReasonViewModel_Factory = new RotativeLoanDeactivationReasonViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 13 / 0;
        }
        return rotativeLoanDeactivationReasonViewModel_Factory;
    }
}
