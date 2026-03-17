package br.com.xpinc.stock.trading.externalorder.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingExternalOrderRepositoryImpl_Factory implements Factory<StockTradingExternalOrderRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<StockTradingExternalOrderService> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        StockTradingExternalOrderRepositoryImpl stockTradingExternalOrderRepositoryImplColorUtils = ColorUtils();
        int i3 = ColorUtils + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingExternalOrderRepositoryImplColorUtils;
        }
        throw null;
    }

    private StockTradingExternalOrderRepositoryImpl_Factory(Provider<StockTradingExternalOrderService> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockTradingExternalOrderRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        StockTradingExternalOrderRepositoryImpl stockTradingExternalOrderRepositoryImpl = new StockTradingExternalOrderRepositoryImpl(this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingExternalOrderRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingExternalOrderRepositoryImpl_Factory ColorUtils(Provider<StockTradingExternalOrderService> provider) {
        int i = 2 % 2;
        StockTradingExternalOrderRepositoryImpl_Factory stockTradingExternalOrderRepositoryImpl_Factory = new StockTradingExternalOrderRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingExternalOrderRepositoryImpl_Factory;
    }
}
