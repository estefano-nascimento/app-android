package br.com.xpinc.stock.trading.termtrading.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingTermTradeRepositoryImpl_Factory implements Factory<StockTradingTermTradeRepositoryImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockTradingTermTradeService> ColorUtils;
    private final Provider<SharedPreferences> ColorUtilsCompanion;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeRepositoryImpl stockTradingTermTradeRepositoryImplIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return stockTradingTermTradeRepositoryImplIsEnabledMessage;
    }

    private StockTradingTermTradeRepositoryImpl_Factory(Provider<StockTradingTermTradeService> provider, Provider<SharedPreferences> provider2, Provider<CustomerCache> provider3) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private StockTradingTermTradeRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingTermTradeRepositoryImpl stockTradingTermTradeRepositoryImpl = new StockTradingTermTradeRepositoryImpl(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingTermTradeRepositoryImpl;
        }
        throw null;
    }

    public static StockTradingTermTradeRepositoryImpl_Factory FlutterError(Provider<StockTradingTermTradeService> provider, Provider<SharedPreferences> provider2, Provider<CustomerCache> provider3) {
        int i = 2 % 2;
        StockTradingTermTradeRepositoryImpl_Factory stockTradingTermTradeRepositoryImpl_Factory = new StockTradingTermTradeRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingTermTradeRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
