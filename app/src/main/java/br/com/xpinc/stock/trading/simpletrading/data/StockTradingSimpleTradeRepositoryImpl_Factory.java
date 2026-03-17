package br.com.xpinc.stock.trading.simpletrading.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSimpleTradeRepositoryImpl_Factory implements Factory<StockTradingSimpleTradeRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<StockTradingSimpleTradeService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        StockTradingSimpleTradeRepositoryImpl stockTradingSimpleTradeRepositoryImplIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingSimpleTradeRepositoryImplIsEnabledMessage = IsEnabledMessage();
            int i3 = 99 / 0;
        } else {
            stockTradingSimpleTradeRepositoryImplIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessage + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return stockTradingSimpleTradeRepositoryImplIsEnabledMessage;
    }

    private StockTradingSimpleTradeRepositoryImpl_Factory(Provider<StockTradingSimpleTradeService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private StockTradingSimpleTradeRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingSimpleTradeRepositoryImpl stockTradingSimpleTradeRepositoryImpl = new StockTradingSimpleTradeRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSimpleTradeRepositoryImpl;
    }

    public static StockTradingSimpleTradeRepositoryImpl_Factory IsEnabledMessageCompanion(Provider<StockTradingSimpleTradeService> provider) {
        int i = 2 % 2;
        StockTradingSimpleTradeRepositoryImpl_Factory stockTradingSimpleTradeRepositoryImpl_Factory = new StockTradingSimpleTradeRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 4 / 0;
        }
        return stockTradingSimpleTradeRepositoryImpl_Factory;
    }
}
