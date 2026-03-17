package br.com.xpinc.trading.orderdetail.presentation.viewmodel;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingDetailViewModel_Factory implements Factory<StockTradingDetailViewModel> {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private final Provider<StockTradingOrderDetailAnalytics> ColorUtils;
    private final Provider<StockTradingOrderDetailInteractor> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<StockTradingOrderDetailUIModel> IsEnabledMessageCompanion;
    private final Provider<IReporter> WakelockPlusApi;
    private final Provider<BehaviorSubject<Quote>> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        StockTradingDetailViewModel stockTradingDetailViewModelIsEnabledMessage = IsEnabledMessage();
        int i3 = Messages_gKt + 25;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingDetailViewModelIsEnabledMessage;
    }

    private StockTradingDetailViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<BehaviorSubject<Quote>> provider4, Provider<StockTradingOrderDetailUIModel> provider5, Provider<StockTradingOrderDetailAnalytics> provider6, Provider<StockTradingOrderDetailInteractor> provider7) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.WakelockPlusApi = provider3;
        this.WakelockPlusApiCompanion = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.ColorUtils = provider6;
        this.ColorUtilsCompanion = provider7;
    }

    private StockTradingDetailViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingDetailViewModel stockTradingDetailViewModel = new StockTradingDetailViewModel(this.IsEnabledMessage.get(), this.FlutterError.get(), this.WakelockPlusApi.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = Messages_gKt + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 12 / 0;
        }
        return stockTradingDetailViewModel;
    }

    public static StockTradingDetailViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<BehaviorSubject<Quote>> provider4, Provider<StockTradingOrderDetailUIModel> provider5, Provider<StockTradingOrderDetailAnalytics> provider6, Provider<StockTradingOrderDetailInteractor> provider7) {
        int i = 2 % 2;
        StockTradingDetailViewModel_Factory stockTradingDetailViewModel_Factory = new StockTradingDetailViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessage + 33;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingDetailViewModel_Factory;
        }
        throw null;
    }
}
