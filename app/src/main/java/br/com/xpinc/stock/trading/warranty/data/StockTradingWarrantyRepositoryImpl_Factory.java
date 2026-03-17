package br.com.xpinc.stock.trading.warranty.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingWarrantyRepositoryImpl_Factory implements Factory<StockTradingWarrantyRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<StockTradingWarrantyService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingWarrantyRepositoryImpl stockTradingWarrantyRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingWarrantyRepositoryImplIsEnabledMessage;
    }

    private StockTradingWarrantyRepositoryImpl_Factory(Provider<StockTradingWarrantyService> provider) {
        this.IsEnabledMessage = provider;
    }

    private StockTradingWarrantyRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingWarrantyRepositoryImpl stockTradingWarrantyRepositoryImpl = new StockTradingWarrantyRepositoryImpl(this.IsEnabledMessage.get());
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 91 / 0;
        }
        return stockTradingWarrantyRepositoryImpl;
    }

    public static StockTradingWarrantyRepositoryImpl_Factory ColorUtilsCompanion(Provider<StockTradingWarrantyService> provider) {
        int i = 2 % 2;
        StockTradingWarrantyRepositoryImpl_Factory stockTradingWarrantyRepositoryImpl_Factory = new StockTradingWarrantyRepositoryImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingWarrantyRepositoryImpl_Factory;
        }
        throw null;
    }
}
