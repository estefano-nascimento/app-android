package br.com.xpinc.stock.trading.stoptrading.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingStopTradeRepositoryImpl_Factory implements Factory<StockTradingStopTradeRepositoryImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StockTradingStopTradeService> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<SharedPreferences> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        StockTradingStopTradeRepositoryImpl stockTradingStopTradeRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingStopTradeRepositoryImplIsEnabledMessage;
    }

    private StockTradingStopTradeRepositoryImpl_Factory(Provider<StockTradingStopTradeService> provider, Provider<SharedPreferences> provider2, Provider<CustomerCache> provider3) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtilsCompanion = provider3;
    }

    private StockTradingStopTradeRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingStopTradeRepositoryImpl stockTradingStopTradeRepositoryImpl = new StockTradingStopTradeRepositoryImpl(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingStopTradeRepositoryImpl;
    }

    public static StockTradingStopTradeRepositoryImpl_Factory ColorUtils(Provider<StockTradingStopTradeService> provider, Provider<SharedPreferences> provider2, Provider<CustomerCache> provider3) {
        int i = 2 % 2;
        StockTradingStopTradeRepositoryImpl_Factory stockTradingStopTradeRepositoryImpl_Factory = new StockTradingStopTradeRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 83 / 0;
        }
        return stockTradingStopTradeRepositoryImpl_Factory;
    }
}
