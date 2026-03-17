package br.com.xpinc.stock.trading.order.domain;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.data.StockTradingRepository;
import br.com.xpinc.stock.trading.order.data.StockTradingOrderRepository;
import br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderInteractorImpl_Factory implements Factory<StockTradingOrderInteractorImpl> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<StockTradingOrderRepository> ColorUtils;
    private final Provider<StockTradingSSEOrderRepository> ColorUtilsCompanion;
    private final Provider<StockTradingRepository> FlutterError;
    private final Provider<RemoteConfigRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderInteractorImpl stockTradingOrderInteractorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 91;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
        return stockTradingOrderInteractorImplIsEnabledMessageCompanion;
    }

    private StockTradingOrderInteractorImpl_Factory(Provider<StockTradingOrderRepository> provider, Provider<StockTradingSSEOrderRepository> provider2, Provider<StockTradingRepository> provider3, Provider<RemoteConfigRepository> provider4) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessageCompanion = provider4;
    }

    private StockTradingOrderInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockTradingOrderInteractorImpl stockTradingOrderInteractorImpl = new StockTradingOrderInteractorImpl(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingOrderInteractorImpl_Factory FlutterError(Provider<StockTradingOrderRepository> provider, Provider<StockTradingSSEOrderRepository> provider2, Provider<StockTradingRepository> provider3, Provider<RemoteConfigRepository> provider4) {
        int i = 2 % 2;
        StockTradingOrderInteractorImpl_Factory stockTradingOrderInteractorImpl_Factory = new StockTradingOrderInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessage + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderInteractorImpl_Factory;
    }
}
