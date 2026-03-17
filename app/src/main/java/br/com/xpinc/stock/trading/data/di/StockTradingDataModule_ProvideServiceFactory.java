package br.com.xpinc.stock.trading.data.di;

import br.com.xpinc.stock.trading.data.StockTradingService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingDataModule_ProvideServiceFactory implements Factory<StockTradingService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private StockTradingDataModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private StockTradingService IsEnabledMessage() {
        StockTradingService stockTradingServiceIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
            int i3 = 42 / 0;
        } else {
            stockTradingServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
        }
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingServiceIsEnabledMessageCompanion;
    }

    public static StockTradingDataModule_ProvideServiceFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockTradingDataModule_ProvideServiceFactory stockTradingDataModule_ProvideServiceFactory = new StockTradingDataModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingDataModule_ProvideServiceFactory;
    }

    private static StockTradingService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingService stockTradingService = (StockTradingService) Preconditions.IsEnabledMessage(StockTradingDataModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingService;
    }
}
