package br.com.xpinc.stock.trading.basetrade.di;

import br.com.xpinc.stock.trading.basetrade.di.StockBaseTradeModule;
import br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBaseTradeModule_Companion_ProvideSimpleTradingServiceFactory implements Factory<StockTradingSimpleTradeService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Retrofit> ColorUtils;
    private final StockBaseTradeModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeService stockTradingSimpleTradeServiceFlutterError = FlutterError();
        int i4 = FlutterError + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingSimpleTradeServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingSimpleTradeService FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtils.get());
        }
        IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingSimpleTradeService IsEnabledMessageCompanion(StockBaseTradeModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (StockTradingSimpleTradeService) objIsEnabledMessage;
        }
        throw null;
    }
}
