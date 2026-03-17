package br.com.xpinc.stock.trading.termtrading.di;

import br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingTermTradeFragmentModule_ProvideServiceFactory implements Factory<StockTradingTermTradeService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingTermTradeFragmentModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private StockTradingTermTradeService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeService stockTradingTermTradeServiceIsEnabledMessage = IsEnabledMessage(this.FlutterError.get());
        int i4 = ColorUtils + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermTradeServiceIsEnabledMessage;
    }

    public static StockTradingTermTradeFragmentModule_ProvideServiceFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockTradingTermTradeFragmentModule_ProvideServiceFactory stockTradingTermTradeFragmentModule_ProvideServiceFactory = new StockTradingTermTradeFragmentModule_ProvideServiceFactory(provider);
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeFragmentModule_ProvideServiceFactory;
    }

    private static StockTradingTermTradeService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeService stockTradingTermTradeService = (StockTradingTermTradeService) Preconditions.IsEnabledMessage(StockTradingTermTradeFragmentModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 5 / 0;
        }
        return stockTradingTermTradeService;
    }
}
