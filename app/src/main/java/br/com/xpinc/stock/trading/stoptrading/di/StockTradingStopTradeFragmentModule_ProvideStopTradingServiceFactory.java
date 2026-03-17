package br.com.xpinc.stock.trading.stoptrading.di;

import br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingStopTradeFragmentModule_ProvideStopTradingServiceFactory implements Factory<StockTradingStopTradeService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeService stockTradingStopTradeServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeServiceIsEnabledMessage;
    }

    private StockTradingStopTradeFragmentModule_ProvideStopTradingServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockTradingStopTradeService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeService stockTradingStopTradeServiceFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeServiceFlutterError;
    }

    public static StockTradingStopTradeFragmentModule_ProvideStopTradingServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockTradingStopTradeFragmentModule_ProvideStopTradingServiceFactory stockTradingStopTradeFragmentModule_ProvideStopTradingServiceFactory = new StockTradingStopTradeFragmentModule_ProvideStopTradingServiceFactory(provider);
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
        return stockTradingStopTradeFragmentModule_ProvideStopTradingServiceFactory;
    }

    private static StockTradingStopTradeService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(StockTradingStopTradeFragmentModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        StockTradingStopTradeService stockTradingStopTradeService = (StockTradingStopTradeService) objIsEnabledMessage;
        int i4 = ColorUtils + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeService;
    }
}
