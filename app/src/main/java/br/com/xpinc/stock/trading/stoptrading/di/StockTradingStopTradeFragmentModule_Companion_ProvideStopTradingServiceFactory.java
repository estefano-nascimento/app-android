package br.com.xpinc.stock.trading.stoptrading.di;

import br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeService;
import br.com.xpinc.stock.trading.stoptrading.di.StockTradingStopTradeFragmentModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingStopTradeFragmentModule_Companion_ProvideStopTradingServiceFactory implements Factory<StockTradingStopTradeService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockTradingStopTradeFragmentModule.Companion ColorUtils;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        StockTradingStopTradeService stockTradingStopTradeServiceIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingStopTradeServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 25 / 0;
        } else {
            stockTradingStopTradeServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeServiceIsEnabledMessageCompanion;
    }

    private StockTradingStopTradeService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        }
        ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingStopTradeService ColorUtilsCompanion(StockTradingStopTradeFragmentModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeService stockTradingStopTradeService = (StockTradingStopTradeService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeService;
    }
}
