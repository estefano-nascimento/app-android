package br.com.xpinc.stock.home.footerlinks.presentation.viewmodel;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.home.footerlinks.domain.FooterLinksAnalytics;
import br.com.xpinc.stock.home.footerlinks.domain.FooterLinksInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FooterLinksViewModel_Factory implements Factory<FooterLinksViewModel> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<XpIncBrandsRepository> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<FooterLinksAnalytics> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<FooterLinksInteractor> IsEnabledMessageCompanion;
    private final Provider<CrashReporter> Messages_gKt;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private FooterLinksViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<FooterLinksInteractor> provider3, Provider<CrashReporter> provider4, Provider<FooterLinksAnalytics> provider5, Provider<XpIncBrandsRepository> provider6) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.Messages_gKt = provider4;
        this.FlutterError = provider5;
        this.ColorUtils = provider6;
    }

    private FooterLinksViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        FooterLinksViewModel footerLinksViewModel = new FooterLinksViewModel(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.Messages_gKt.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return footerLinksViewModel;
    }

    public static FooterLinksViewModel_Factory IsEnabledMessage(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<FooterLinksInteractor> provider3, Provider<CrashReporter> provider4, Provider<FooterLinksAnalytics> provider5, Provider<XpIncBrandsRepository> provider6) {
        int i = 2 % 2;
        FooterLinksViewModel_Factory footerLinksViewModel_Factory = new FooterLinksViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return footerLinksViewModel_Factory;
    }
}
