package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class DataSourceModule_ProvideExchangeQuoteServiceFactory implements Factory<ExchangeQuoteService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ExchangeQuoteService exchangeQuoteServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return exchangeQuoteServiceIsEnabledMessage;
    }

    private DataSourceModule_ProvideExchangeQuoteServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private ExchangeQuoteService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ExchangeQuoteService exchangeQuoteServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return exchangeQuoteServiceIsEnabledMessageCompanion;
    }

    public static DataSourceModule_ProvideExchangeQuoteServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        DataSourceModule_ProvideExchangeQuoteServiceFactory dataSourceModule_ProvideExchangeQuoteServiceFactory = new DataSourceModule_ProvideExchangeQuoteServiceFactory(provider);
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return dataSourceModule_ProvideExchangeQuoteServiceFactory;
    }

    private static ExchangeQuoteService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExchangeQuoteService exchangeQuoteService = (ExchangeQuoteService) Preconditions.IsEnabledMessage(DataSourceModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        int i5 = ColorUtils + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return exchangeQuoteService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
