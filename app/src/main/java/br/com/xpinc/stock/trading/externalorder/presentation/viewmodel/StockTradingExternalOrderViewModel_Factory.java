package br.com.xpinc.stock.trading.externalorder.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.trading.data.StockTradingRepository;
import br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics;
import br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderUIModel;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingExternalOrderViewModel_Factory implements Factory<StockTradingExternalOrderViewModel> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final Provider<CrashReporter> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<StockTradingExternalOrderAnalytics> FlutterError;
    private final Provider<StockTradingExternalOrderUIModel> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<StockTradingRepository> Messages_gKt;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        StockTradingExternalOrderViewModel stockTradingExternalOrderViewModelColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingExternalOrderViewModelColorUtils = ColorUtils();
            int i3 = 16 / 0;
        } else {
            stockTradingExternalOrderViewModelColorUtils = ColorUtils();
        }
        int i4 = WakelockPlusApi + 23;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingExternalOrderViewModelColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingExternalOrderViewModel_Factory(Provider<StockTradingExternalOrderAnalytics> provider, Provider<StockTradingRepository> provider2, Provider<StockTradingExternalOrderUIModel> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5, Provider<CrashReporter> provider6) {
        this.FlutterError = provider;
        this.Messages_gKt = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtilsCompanion = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.ColorUtils = provider6;
    }

    private StockTradingExternalOrderViewModel ColorUtils() {
        int i = 2 % 2;
        StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel = new StockTradingExternalOrderViewModel(this.FlutterError.get(), this.Messages_gKt.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApi + 109;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return stockTradingExternalOrderViewModel;
    }

    public static StockTradingExternalOrderViewModel_Factory ColorUtils(Provider<StockTradingExternalOrderAnalytics> provider, Provider<StockTradingRepository> provider2, Provider<StockTradingExternalOrderUIModel> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5, Provider<CrashReporter> provider6) {
        int i = 2 % 2;
        StockTradingExternalOrderViewModel_Factory stockTradingExternalOrderViewModel_Factory = new StockTradingExternalOrderViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessage + 59;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingExternalOrderViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
