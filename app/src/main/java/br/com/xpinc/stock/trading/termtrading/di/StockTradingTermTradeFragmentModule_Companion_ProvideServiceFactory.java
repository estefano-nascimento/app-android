package br.com.xpinc.stock.trading.termtrading.di;

import br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService;
import br.com.xpinc.stock.trading.termtrading.di.StockTradingTermTradeFragmentModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingTermTradeFragmentModule_Companion_ProvideServiceFactory implements Factory<StockTradingTermTradeService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> FlutterError;
    private final StockTradingTermTradeFragmentModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        StockTradingTermTradeService stockTradingTermTradeServiceIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            stockTradingTermTradeServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 4 / 0;
        } else {
            stockTradingTermTradeServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return stockTradingTermTradeServiceIsEnabledMessageCompanion;
    }

    private StockTradingTermTradeService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeService stockTradingTermTradeServiceFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i4 = ColorUtils + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return stockTradingTermTradeServiceFlutterError;
    }

    private static StockTradingTermTradeService FlutterError(StockTradingTermTradeFragmentModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeService stockTradingTermTradeService = (StockTradingTermTradeService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return stockTradingTermTradeService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
