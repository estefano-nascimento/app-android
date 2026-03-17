package br.com.xpinc.stock.trading.simpletrading.domain;

import br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSimpleTradeInteractorImpl_Factory implements Factory<StockTradingSimpleTradeInteractorImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockTradingSimpleTradeRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeInteractorImpl stockTradingSimpleTradeInteractorImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSimpleTradeInteractorImplFlutterError;
    }

    private StockTradingSimpleTradeInteractorImpl_Factory(Provider<StockTradingSimpleTradeRepository> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private StockTradingSimpleTradeInteractorImpl FlutterError() {
        int i = 2 % 2;
        StockTradingSimpleTradeInteractorImpl stockTradingSimpleTradeInteractorImpl = new StockTradingSimpleTradeInteractorImpl(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSimpleTradeInteractorImpl;
    }

    public static StockTradingSimpleTradeInteractorImpl_Factory ColorUtilsCompanion(Provider<StockTradingSimpleTradeRepository> provider) {
        int i = 2 % 2;
        StockTradingSimpleTradeInteractorImpl_Factory stockTradingSimpleTradeInteractorImpl_Factory = new StockTradingSimpleTradeInteractorImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingSimpleTradeInteractorImpl_Factory;
        }
        throw null;
    }
}
