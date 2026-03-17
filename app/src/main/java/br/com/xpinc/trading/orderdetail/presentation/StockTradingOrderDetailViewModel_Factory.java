package br.com.xpinc.trading.orderdetail.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailViewModel_Factory implements Factory<StockTradingOrderDetailViewModel> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<StockTradingOrderDetailInteractor> ColorUtils;
    private final Provider<BehaviorSubject<Quote>> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<StockTradingOrderDetailAnalytics> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<IReporter> ToggleMessage;
    private final Provider<String> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 97;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return stockTradingOrderDetailViewModelIsEnabledMessageCompanion;
    }

    private StockTradingOrderDetailViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<BehaviorSubject<Quote>> provider4, Provider<StockTradingOrderDetailAnalytics> provider5, Provider<StockTradingOrderDetailInteractor> provider6, Provider<String> provider7) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.ToggleMessage = provider3;
        this.ColorUtilsCompanion = provider4;
        this.IsEnabledMessage = provider5;
        this.ColorUtils = provider6;
        this.WakelockPlusApi = provider7;
    }

    private StockTradingOrderDetailViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = new StockTradingOrderDetailViewModel(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ToggleMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.WakelockPlusApi.get());
        int i2 = ToggleMessageCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailViewModel;
    }

    public static StockTradingOrderDetailViewModel_Factory FlutterError(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<BehaviorSubject<Quote>> provider4, Provider<StockTradingOrderDetailAnalytics> provider5, Provider<StockTradingOrderDetailInteractor> provider6, Provider<String> provider7) {
        int i = 2 % 2;
        StockTradingOrderDetailViewModel_Factory stockTradingOrderDetailViewModel_Factory = new StockTradingOrderDetailViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = Messages_gKt + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailViewModel_Factory;
    }
}
