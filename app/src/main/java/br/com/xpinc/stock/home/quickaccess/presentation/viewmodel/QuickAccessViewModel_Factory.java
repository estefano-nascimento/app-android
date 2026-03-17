package br.com.xpinc.stock.home.quickaccess.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalytics;
import br.com.xpinc.stock.home.quickaccess.domain.QuickAccessInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickAccessViewModel_Factory implements Factory<QuickAccessViewModel> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<CrashReporter> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<QuickAccessInteractor> FlutterError;
    private final Provider<QuickAccessAnalytics> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessViewModel quickAccessViewModelFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanion + 79;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessViewModelFlutterError;
    }

    private QuickAccessViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<QuickAccessInteractor> provider3, Provider<CrashReporter> provider4, Provider<QuickAccessAnalytics> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessage = provider5;
    }

    private QuickAccessViewModel FlutterError() {
        int i = 2 % 2;
        QuickAccessViewModel quickAccessViewModel = new QuickAccessViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return quickAccessViewModel;
        }
        throw null;
    }

    public static QuickAccessViewModel_Factory IsEnabledMessage(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<QuickAccessInteractor> provider3, Provider<CrashReporter> provider4, Provider<QuickAccessAnalytics> provider5) {
        int i = 2 % 2;
        QuickAccessViewModel_Factory quickAccessViewModel_Factory = new QuickAccessViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApiCompanion + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return quickAccessViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
