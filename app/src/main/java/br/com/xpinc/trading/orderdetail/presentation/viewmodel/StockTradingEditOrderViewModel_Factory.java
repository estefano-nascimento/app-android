package br.com.xpinc.trading.orderdetail.presentation.viewmodel;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingEditOrderViewModel_Factory implements Factory<StockTradingEditOrderViewModel> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Provider<StockTradingOrderDetailUIModel> ColorUtils;
    private final Provider<StockTradingOrderDetailAnalytics> ColorUtilsCompanion;
    private final Provider<StockTradingOrderDetailInteractor> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<IReporter> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockTradingEditOrderViewModel stockTradingEditOrderViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 3;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingEditOrderViewModelIsEnabledMessageCompanion;
    }

    private StockTradingEditOrderViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<StockTradingOrderDetailUIModel> provider4, Provider<StockTradingOrderDetailAnalytics> provider5, Provider<StockTradingOrderDetailInteractor> provider6) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.WakelockPlusApiCompanion = provider3;
        this.ColorUtils = provider4;
        this.ColorUtilsCompanion = provider5;
        this.FlutterError = provider6;
    }

    private StockTradingEditOrderViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockTradingEditOrderViewModel stockTradingEditOrderViewModel = new StockTradingEditOrderViewModel(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessageCompanion + 45;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingEditOrderViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingEditOrderViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<IReporter> provider3, Provider<StockTradingOrderDetailUIModel> provider4, Provider<StockTradingOrderDetailAnalytics> provider5, Provider<StockTradingOrderDetailInteractor> provider6) {
        int i = 2 % 2;
        StockTradingEditOrderViewModel_Factory stockTradingEditOrderViewModel_Factory = new StockTradingEditOrderViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = Messages_gKt + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingEditOrderViewModel_Factory;
    }
}
