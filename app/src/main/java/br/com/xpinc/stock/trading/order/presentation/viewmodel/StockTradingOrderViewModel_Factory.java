package br.com.xpinc.stock.trading.order.presentation.viewmodel;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics;
import br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderInteractor;
import br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics;
import br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderViewModel_Factory implements Factory<StockTradingOrderViewModel> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private final Provider<StockTradingOrderAnalytics> ColorUtils;
    private final Provider<StockTradingExternalOrderInteractor> ColorUtilsCompanion;
    private final Provider<StockTradingExternalOrderAnalytics> FlutterError;
    private final Provider<StockTradingOrderInteractor> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<RemoteConfigRepository> Messages_gKt;
    private final Provider<IReporter> ToggleMessageCompanion;
    private final Provider<Scheduler> WakelockPlusApi;
    private final Provider<PublishSubject<Boolean>> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingOrderViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<PublishSubject<Boolean>> provider3, Provider<StockTradingOrderInteractor> provider4, Provider<StockTradingExternalOrderInteractor> provider5, Provider<StockTradingOrderAnalytics> provider6, Provider<StockTradingExternalOrderAnalytics> provider7, Provider<RemoteConfigRepository> provider8, Provider<IReporter> provider9) {
        this.WakelockPlusApi = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.WakelockPlusApiCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtilsCompanion = provider5;
        this.ColorUtils = provider6;
        this.FlutterError = provider7;
        this.Messages_gKt = provider8;
        this.ToggleMessageCompanion = provider9;
    }

    private StockTradingOrderViewModel ColorUtils() {
        int i = 2 % 2;
        StockTradingOrderViewModel stockTradingOrderViewModel = new StockTradingOrderViewModel(this.WakelockPlusApi.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.Messages_gKt.get(), this.ToggleMessageCompanion.get());
        int i2 = ToggleMessage + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return stockTradingOrderViewModel;
    }

    public static StockTradingOrderViewModel_Factory FlutterError(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<PublishSubject<Boolean>> provider3, Provider<StockTradingOrderInteractor> provider4, Provider<StockTradingExternalOrderInteractor> provider5, Provider<StockTradingOrderAnalytics> provider6, Provider<StockTradingExternalOrderAnalytics> provider7, Provider<RemoteConfigRepository> provider8, Provider<IReporter> provider9) {
        int i = 2 % 2;
        StockTradingOrderViewModel_Factory stockTradingOrderViewModel_Factory = new StockTradingOrderViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderViewModel_Factory;
    }
}
