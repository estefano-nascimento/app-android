package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderModule_ProvideSSEServiceFactory implements Factory<StockTradingSSEOrderService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSSEOrderService stockTradingSSEOrderServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingSSEOrderServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private StockTradingOrderModule_ProvideSSEServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockTradingSSEOrderService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSSEOrderService stockTradingSSEOrderServiceColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSSEOrderServiceColorUtilsCompanion;
    }

    public static StockTradingOrderModule_ProvideSSEServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockTradingOrderModule_ProvideSSEServiceFactory stockTradingOrderModule_ProvideSSEServiceFactory = new StockTradingOrderModule_ProvideSSEServiceFactory(provider);
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingOrderModule_ProvideSSEServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingSSEOrderService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(StockTradingOrderModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        StockTradingSSEOrderService stockTradingSSEOrderService = (StockTradingSSEOrderService) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingSSEOrderService;
        }
        throw null;
    }
}
