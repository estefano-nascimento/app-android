package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.ExchangeBffService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class DataSourceModule_ProvideExchangeBffConsolidatorServiceFactory implements Factory<ExchangeBffService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ExchangeBffService exchangeBffServiceFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return exchangeBffServiceFlutterError;
    }

    private DataSourceModule_ProvideExchangeBffConsolidatorServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private ExchangeBffService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.ColorUtils.get());
            throw null;
        }
        ExchangeBffService exchangeBffServiceColorUtils = ColorUtils(this.ColorUtils.get());
        int i3 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return exchangeBffServiceColorUtils;
    }

    public static DataSourceModule_ProvideExchangeBffConsolidatorServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        DataSourceModule_ProvideExchangeBffConsolidatorServiceFactory dataSourceModule_ProvideExchangeBffConsolidatorServiceFactory = new DataSourceModule_ProvideExchangeBffConsolidatorServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return dataSourceModule_ProvideExchangeBffConsolidatorServiceFactory;
        }
        throw null;
    }

    private static ExchangeBffService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeBffService exchangeBffService = (ExchangeBffService) Preconditions.IsEnabledMessage(DataSourceModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return exchangeBffService;
        }
        throw null;
    }
}
