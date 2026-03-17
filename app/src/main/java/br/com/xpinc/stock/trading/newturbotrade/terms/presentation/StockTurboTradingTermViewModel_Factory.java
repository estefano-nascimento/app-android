package br.com.xpinc.stock.trading.newturbotrade.terms.presentation;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepository;
import br.com.xpinc.stock.trading.newturbotrade.terms.domain.StockTurboTradingTermAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingTermViewModel_Factory implements Factory<StockTurboTradingTermViewModel> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final Provider<String> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<CrashReporter> FlutterError;
    private final Provider<StockTurboTradingTermAnalytics> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<StockTurboTradingTermRepository> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingTermViewModel stockTurboTradingTermViewModelColorUtils = ColorUtils();
        int i4 = ToggleMessage + 99;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTurboTradingTermViewModelColorUtils;
        }
        throw null;
    }

    private StockTurboTradingTermViewModel_Factory(Provider<StockTurboTradingTermRepository> provider, Provider<StockTurboTradingTermAnalytics> provider2, Provider<CrashReporter> provider3, Provider<String> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        this.WakelockPlusApiCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.FlutterError = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.ColorUtilsCompanion = provider6;
    }

    private StockTurboTradingTermViewModel ColorUtils() {
        int i = 2 % 2;
        StockTurboTradingTermViewModel stockTurboTradingTermViewModel = new StockTurboTradingTermViewModel(this.WakelockPlusApiCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApi + 3;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTurboTradingTermViewModel;
        }
        throw null;
    }

    public static StockTurboTradingTermViewModel_Factory FlutterError(Provider<StockTurboTradingTermRepository> provider, Provider<StockTurboTradingTermAnalytics> provider2, Provider<CrashReporter> provider3, Provider<String> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        int i = 2 % 2;
        StockTurboTradingTermViewModel_Factory stockTurboTradingTermViewModel_Factory = new StockTurboTradingTermViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessage + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradingTermViewModel_Factory;
    }
}
