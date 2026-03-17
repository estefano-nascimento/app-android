package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.stock.trading.order.data.StockTradingOrderService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderModule_ProvideServiceFactory implements Factory<StockTradingOrderService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderService stockTradingOrderServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderServiceIsEnabledMessageCompanion;
    }

    private StockTradingOrderModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private StockTradingOrderService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderService stockTradingOrderServiceColorUtils = ColorUtils(this.IsEnabledMessage.get());
        int i4 = FlutterError + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderServiceColorUtils;
    }

    public static StockTradingOrderModule_ProvideServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockTradingOrderModule_ProvideServiceFactory stockTradingOrderModule_ProvideServiceFactory = new StockTradingOrderModule_ProvideServiceFactory(provider);
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderModule_ProvideServiceFactory;
    }

    private static StockTradingOrderService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderService stockTradingOrderService = (StockTradingOrderService) Preconditions.IsEnabledMessage(StockTradingOrderModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return stockTradingOrderService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
