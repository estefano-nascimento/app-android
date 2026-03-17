package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.ExchangeAveragePriceService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class DataSourceModule_ProvideExchangeAveragePriceServiceFactory implements Factory<ExchangeAveragePriceService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private DataSourceModule_ProvideExchangeAveragePriceServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private ExchangeAveragePriceService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.FlutterError.get());
        }
        IsEnabledMessage(this.FlutterError.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DataSourceModule_ProvideExchangeAveragePriceServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        DataSourceModule_ProvideExchangeAveragePriceServiceFactory dataSourceModule_ProvideExchangeAveragePriceServiceFactory = new DataSourceModule_ProvideExchangeAveragePriceServiceFactory(provider);
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return dataSourceModule_ProvideExchangeAveragePriceServiceFactory;
        }
        throw null;
    }

    private static ExchangeAveragePriceService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ExchangeAveragePriceService exchangeAveragePriceService = (ExchangeAveragePriceService) Preconditions.IsEnabledMessage(DataSourceModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchangeAveragePriceService;
    }
}
