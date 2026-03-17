package br.com.xpinc.stock.trading.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingRepositoryImpl_Factory implements Factory<StockTradingRepositoryImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockTradingService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingRepositoryImpl stockTradingRepositoryImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingRepositoryImplFlutterError;
        }
        throw null;
    }

    private StockTradingRepositoryImpl_Factory(Provider<StockTradingService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private StockTradingRepositoryImpl FlutterError() {
        int i = 2 % 2;
        StockTradingRepositoryImpl stockTradingRepositoryImpl = new StockTradingRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return stockTradingRepositoryImpl;
    }

    public static StockTradingRepositoryImpl_Factory FlutterError(Provider<StockTradingService> provider) {
        int i = 2 % 2;
        StockTradingRepositoryImpl_Factory stockTradingRepositoryImpl_Factory = new StockTradingRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingRepositoryImpl_Factory;
        }
        throw null;
    }
}
