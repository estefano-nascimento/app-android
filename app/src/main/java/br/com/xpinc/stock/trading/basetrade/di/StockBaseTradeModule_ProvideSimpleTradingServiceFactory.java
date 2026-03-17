package br.com.xpinc.stock.trading.basetrade.di;

import br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeModule_ProvideSimpleTradingServiceFactory implements Factory<StockTradingSimpleTradeService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeService stockTradingSimpleTradeServiceColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return stockTradingSimpleTradeServiceColorUtils;
    }

    private StockBaseTradeModule_ProvideSimpleTradingServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockTradingSimpleTradeService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(this.ColorUtilsCompanion.get());
            throw null;
        }
        StockTradingSimpleTradeService stockTradingSimpleTradeServiceFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingSimpleTradeServiceFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static StockBaseTradeModule_ProvideSimpleTradingServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockBaseTradeModule_ProvideSimpleTradingServiceFactory stockBaseTradeModule_ProvideSimpleTradingServiceFactory = new StockBaseTradeModule_ProvideSimpleTradingServiceFactory(provider);
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return stockBaseTradeModule_ProvideSimpleTradingServiceFactory;
        }
        throw null;
    }

    private static StockTradingSimpleTradeService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeService stockTradingSimpleTradeService = (StockTradingSimpleTradeService) Preconditions.IsEnabledMessage(StockBaseTradeModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return stockTradingSimpleTradeService;
        }
        throw null;
    }
}
