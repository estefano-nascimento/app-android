package br.com.xpinc.stock.trading.warranty.di;

import br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingWarrantyModule_ProvideWarrantyServiceFactory implements Factory<StockTradingWarrantyService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        StockTradingWarrantyService stockTradingWarrantyServiceIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 51;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingWarrantyServiceIsEnabledMessage;
        }
        throw null;
    }

    private StockTradingWarrantyModule_ProvideWarrantyServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockTradingWarrantyService IsEnabledMessage() {
        StockTradingWarrantyService stockTradingWarrantyServiceFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingWarrantyServiceFlutterError = FlutterError(this.ColorUtilsCompanion.get());
            int i3 = 16 / 0;
        } else {
            stockTradingWarrantyServiceFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        }
        int i4 = FlutterError + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingWarrantyServiceFlutterError;
    }

    public static StockTradingWarrantyModule_ProvideWarrantyServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockTradingWarrantyModule_ProvideWarrantyServiceFactory stockTradingWarrantyModule_ProvideWarrantyServiceFactory = new StockTradingWarrantyModule_ProvideWarrantyServiceFactory(provider);
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingWarrantyModule_ProvideWarrantyServiceFactory;
        }
        throw null;
    }

    private static StockTradingWarrantyService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingWarrantyService stockTradingWarrantyService = (StockTradingWarrantyService) Preconditions.IsEnabledMessage(StockTradingWarrantyModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingWarrantyService;
    }
}
