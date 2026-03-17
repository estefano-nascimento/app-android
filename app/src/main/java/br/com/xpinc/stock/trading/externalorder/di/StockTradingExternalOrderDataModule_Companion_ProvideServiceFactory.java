package br.com.xpinc.stock.trading.externalorder.di;

import br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderService;
import br.com.xpinc.stock.trading.externalorder.di.StockTradingExternalOrderDataModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingExternalOrderDataModule_Companion_ProvideServiceFactory implements Factory<StockTradingExternalOrderService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockTradingExternalOrderDataModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private StockTradingExternalOrderService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderService stockTradingExternalOrderServiceFlutterError = FlutterError(this.ColorUtilsCompanion, this.FlutterError.get());
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingExternalOrderServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingExternalOrderService FlutterError(StockTradingExternalOrderDataModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderService stockTradingExternalOrderService = (StockTradingExternalOrderService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingExternalOrderService;
    }
}
