package br.com.xpinc.trading.orderdetail.domain;

import android.content.res.Resources;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailInteractorImpl_Factory implements Factory<StockTradingOrderDetailInteractorImpl> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<Resources> ColorUtils;
    private final Provider<StockTradingOrderDetailRepository> ColorUtilsCompanion;
    private final Provider<ExchangeQuoteDataSource> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<RemoteConfigRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailInteractorImpl stockTradingOrderDetailInteractorImplColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return stockTradingOrderDetailInteractorImplColorUtils;
    }

    private StockTradingOrderDetailInteractorImpl_Factory(Provider<StockTradingOrderDetailRepository> provider, Provider<ExchangeQuoteDataSource> provider2, Provider<RemoteConfigRepository> provider3, Provider<Resources> provider4, Provider<String> provider5) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessage = provider5;
    }

    private StockTradingOrderDetailInteractorImpl ColorUtils() {
        int i = 2 % 2;
        StockTradingOrderDetailInteractorImpl stockTradingOrderDetailInteractorImpl = new StockTradingOrderDetailInteractorImpl(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingOrderDetailInteractorImpl;
        }
        throw null;
    }

    public static StockTradingOrderDetailInteractorImpl_Factory ColorUtils(Provider<StockTradingOrderDetailRepository> provider, Provider<ExchangeQuoteDataSource> provider2, Provider<RemoteConfigRepository> provider3, Provider<Resources> provider4, Provider<String> provider5) {
        int i = 2 % 2;
        StockTradingOrderDetailInteractorImpl_Factory stockTradingOrderDetailInteractorImpl_Factory = new StockTradingOrderDetailInteractorImpl_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailInteractorImpl_Factory;
    }
}
