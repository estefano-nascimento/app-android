package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class DataSourceModule_ProvideExchangeSecurityListServiceFactory implements Factory<ExchangeSecurityListService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeSecurityListService exchangeSecurityListServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return exchangeSecurityListServiceColorUtilsCompanion;
    }

    private DataSourceModule_ProvideExchangeSecurityListServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private ExchangeSecurityListService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExchangeSecurityListService exchangeSecurityListServiceColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchangeSecurityListServiceColorUtils;
    }

    public static DataSourceModule_ProvideExchangeSecurityListServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        DataSourceModule_ProvideExchangeSecurityListServiceFactory dataSourceModule_ProvideExchangeSecurityListServiceFactory = new DataSourceModule_ProvideExchangeSecurityListServiceFactory(provider);
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return dataSourceModule_ProvideExchangeSecurityListServiceFactory;
    }

    private static ExchangeSecurityListService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ExchangeSecurityListService exchangeSecurityListService = (ExchangeSecurityListService) Preconditions.IsEnabledMessage(DataSourceModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return exchangeSecurityListService;
        }
        obj.hashCode();
        throw null;
    }
}
