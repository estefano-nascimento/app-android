package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderService;
import br.com.xpinc.stock.trading.order.di.StockTradingOrderModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingOrderModule_Companion_ProvideSSEServiceFactory implements Factory<StockTradingSSEOrderService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final StockTradingOrderModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSSEOrderService stockTradingSSEOrderServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
        return stockTradingSSEOrderServiceColorUtilsCompanion;
    }

    private StockTradingSSEOrderService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSSEOrderService stockTradingSSEOrderServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSSEOrderServiceIsEnabledMessageCompanion;
    }

    private static StockTradingSSEOrderService IsEnabledMessageCompanion(StockTradingOrderModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSSEOrderService stockTradingSSEOrderService = (StockTradingSSEOrderService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSSEOrderService;
    }
}
