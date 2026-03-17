package br.com.xpinc.stock.home.content.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.home.content.domain.ContentAnalytics;
import br.com.xpinc.stock.home.content.domain.ContentInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentViewModel_Factory implements Factory<ContentViewModel> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<CrashReporter> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<ContentInteractor> IsEnabledMessage;
    private final Provider<ContentAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContentViewModel contentViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return contentViewModelColorUtilsCompanion;
    }

    private ContentViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<ContentInteractor> provider3, Provider<CrashReporter> provider4, Provider<ContentAnalytics> provider5) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessageCompanion = provider5;
    }

    private ContentViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        ContentViewModel contentViewModel = new ContentViewModel(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return contentViewModel;
    }

    public static ContentViewModel_Factory ColorUtils(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<ContentInteractor> provider3, Provider<CrashReporter> provider4, Provider<ContentAnalytics> provider5) {
        int i = 2 % 2;
        ContentViewModel_Factory contentViewModel_Factory = new ContentViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return contentViewModel_Factory;
        }
        throw null;
    }
}
