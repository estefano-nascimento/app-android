package br.com.xpinc.credit.rotativeloan.presentation.contracts.home;

import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsHomeRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalytics;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsHomeViewModel_Factory implements Factory<RotativeLoanContractsHomeViewModel> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<ICache> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<RotativeLoanContractsHomeAnalytics> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<RotativeLoanContractsHomeRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private RotativeLoanContractsHomeViewModel_Factory(Provider<RotativeLoanContractsHomeRepository> provider, Provider<RotativeLoanContractsHomeAnalytics> provider2, Provider<ICache> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
        this.ColorUtilsCompanion = provider4;
        this.IsEnabledMessage = provider5;
    }

    private RotativeLoanContractsHomeViewModel IsEnabledMessage() {
        int i = 2 % 2;
        RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModel = new RotativeLoanContractsHomeViewModel(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessage + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsHomeViewModel;
    }

    public static RotativeLoanContractsHomeViewModel_Factory IsEnabledMessage(Provider<RotativeLoanContractsHomeRepository> provider, Provider<RotativeLoanContractsHomeAnalytics> provider2, Provider<ICache> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        RotativeLoanContractsHomeViewModel_Factory rotativeLoanContractsHomeViewModel_Factory = new RotativeLoanContractsHomeViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApi + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsHomeViewModel_Factory;
    }
}
