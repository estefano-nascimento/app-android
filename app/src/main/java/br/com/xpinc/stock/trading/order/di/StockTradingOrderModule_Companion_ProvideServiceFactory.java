package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.stock.trading.order.data.StockTradingOrderService;
import br.com.xpinc.stock.trading.order.di.StockTradingOrderModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingOrderModule_Companion_ProvideServiceFactory implements Factory<StockTradingOrderService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> FlutterError;
    private final StockTradingOrderModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        StockTradingOrderService stockTradingOrderServiceColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingOrderServiceColorUtils = ColorUtils();
            int i3 = 1 / 0;
        } else {
            stockTradingOrderServiceColorUtils = ColorUtils();
        }
        int i4 = ColorUtils + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingOrderService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderService stockTradingOrderServiceIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingOrderServiceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingOrderService IsEnabledMessage(StockTradingOrderModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderService stockTradingOrderService = (StockTradingOrderService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderService;
    }
}
