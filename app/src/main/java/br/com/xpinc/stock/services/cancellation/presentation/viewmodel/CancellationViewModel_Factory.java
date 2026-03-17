package br.com.xpinc.stock.services.cancellation.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.cancellation.domain.CancellationAnalytics;
import br.com.xpinc.stock.services.cancellation.domain.CancellationInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationViewModel_Factory implements Factory<CancellationViewModel> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<CancellationAnalytics> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<CancellationInteractor> IsEnabledMessage;
    private final Provider<RemoteConfigRepository> IsEnabledMessageCompanion;
    private final Provider<CrashReporter> Messages_gKt;
    private final Provider<Integer> ToggleMessageCompanion;
    private final Provider<String> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CancellationViewModel cancellationViewModelColorUtils = ColorUtils();
        int i4 = ToggleMessage + 117;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return cancellationViewModelColorUtils;
        }
        throw null;
    }

    private CancellationViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<Integer> provider3, Provider<String> provider4, Provider<CancellationAnalytics> provider5, Provider<CancellationInteractor> provider6, Provider<RemoteConfigRepository> provider7, Provider<CrashReporter> provider8) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.ToggleMessageCompanion = provider3;
        this.WakelockPlusApi = provider4;
        this.ColorUtils = provider5;
        this.IsEnabledMessage = provider6;
        this.IsEnabledMessageCompanion = provider7;
        this.Messages_gKt = provider8;
    }

    private CancellationViewModel ColorUtils() {
        int i = 2 % 2;
        CancellationViewModel cancellationViewModel = new CancellationViewModel(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ToggleMessageCompanion.get().intValue(), this.WakelockPlusApi.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.Messages_gKt.get());
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return cancellationViewModel;
    }

    public static CancellationViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<Integer> provider3, Provider<String> provider4, Provider<CancellationAnalytics> provider5, Provider<CancellationInteractor> provider6, Provider<RemoteConfigRepository> provider7, Provider<CrashReporter> provider8) {
        int i = 2 % 2;
        CancellationViewModel_Factory cancellationViewModel_Factory = new CancellationViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = ToggleMessage + 93;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return cancellationViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
