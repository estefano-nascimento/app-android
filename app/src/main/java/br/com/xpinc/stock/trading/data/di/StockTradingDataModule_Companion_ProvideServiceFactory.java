package br.com.xpinc.stock.trading.data.di;

import br.com.xpinc.stock.trading.data.StockTradingService;
import br.com.xpinc.stock.trading.data.di.StockTradingDataModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingDataModule_Companion_ProvideServiceFactory implements Factory<StockTradingService> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final StockTradingDataModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private StockTradingService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
            throw null;
        }
        StockTradingService stockTradingServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return stockTradingServiceColorUtilsCompanion;
        }
        throw null;
    }

    private static StockTradingService ColorUtilsCompanion(StockTradingDataModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingService stockTradingService = (StockTradingService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingService;
        }
        throw null;
    }
}
