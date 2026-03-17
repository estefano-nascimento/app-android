package br.com.xpinc.credit.rotativeloan.presentation.contracts.details;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsDetailsRepository;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.analytics.RotativeLoanContractsDetailsAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsDetailsViewModel_Factory implements Factory<RotativeLoanContractsDetailsViewModel> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<String> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<RotativeLoanContractsDetailsAnalytics> IsEnabledMessage;
    private final Provider<RotativeLoanContractsDetailsRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModelColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsDetailsViewModelColorUtils;
    }

    private RotativeLoanContractsDetailsViewModel_Factory(Provider<String> provider, Provider<RotativeLoanContractsDetailsRepository> provider2, Provider<RotativeLoanContractsDetailsAnalytics> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.FlutterError = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private RotativeLoanContractsDetailsViewModel ColorUtils() {
        int i = 2 % 2;
        RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModel = new RotativeLoanContractsDetailsViewModel(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsDetailsViewModel;
    }

    public static RotativeLoanContractsDetailsViewModel_Factory ColorUtils(Provider<String> provider, Provider<RotativeLoanContractsDetailsRepository> provider2, Provider<RotativeLoanContractsDetailsAnalytics> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        RotativeLoanContractsDetailsViewModel_Factory rotativeLoanContractsDetailsViewModel_Factory = new RotativeLoanContractsDetailsViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessage + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsDetailsViewModel_Factory;
    }
}
