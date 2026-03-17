package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.di.DataSourceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class DataSourceModule_Companion_ProvideExchangeQuoteServiceFactory implements Factory<ExchangeQuoteService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final DataSourceModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ExchangeQuoteService exchangeQuoteServiceColorUtils = ColorUtils();
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return exchangeQuoteServiceColorUtils;
    }

    private ExchangeQuoteService ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        }
        int i3 = 42 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
    }

    private static ExchangeQuoteService ColorUtilsCompanion(DataSourceModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ExchangeQuoteService exchangeQuoteService = (ExchangeQuoteService) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return exchangeQuoteService;
        }
        obj.hashCode();
        throw null;
    }
}
