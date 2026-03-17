package br.com.xpinc.stock.services.list.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics;
import br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class TermViewModel_Factory implements Factory<TermViewModel> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<NewServicesTabLandingPageInteractor> ColorUtils;
    private final Provider<NewServicesTabAnalytics> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<RemoteConfigRepository> IsEnabledMessageCompanion;
    private final Provider<CrashReporter> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermViewModel termViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 9;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return termViewModelIsEnabledMessage;
    }

    private TermViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<NewServicesTabAnalytics> provider3, Provider<RemoteConfigRepository> provider4, Provider<NewServicesTabLandingPageInteractor> provider5, Provider<CrashReporter> provider6) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.ColorUtils = provider5;
        this.ToggleMessageCompanion = provider6;
    }

    private TermViewModel IsEnabledMessage() {
        int i = 2 % 2;
        TermViewModel termViewModel = new TermViewModel(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ToggleMessageCompanion.get());
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
        return termViewModel;
    }

    public static TermViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<NewServicesTabAnalytics> provider3, Provider<RemoteConfigRepository> provider4, Provider<NewServicesTabLandingPageInteractor> provider5, Provider<CrashReporter> provider6) {
        int i = 2 % 2;
        TermViewModel_Factory termViewModel_Factory = new TermViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessage + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return termViewModel_Factory;
    }
}
