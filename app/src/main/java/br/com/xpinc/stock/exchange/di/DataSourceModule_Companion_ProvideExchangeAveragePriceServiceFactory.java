package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.ExchangeAveragePriceService;
import br.com.xpinc.stock.exchange.di.DataSourceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class DataSourceModule_Companion_ProvideExchangeAveragePriceServiceFactory implements Factory<ExchangeAveragePriceService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final DataSourceModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ExchangeAveragePriceService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ExchangeAveragePriceService exchangeAveragePriceServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return exchangeAveragePriceServiceIsEnabledMessage;
    }

    private static ExchangeAveragePriceService IsEnabledMessage(DataSourceModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ExchangeAveragePriceService exchangeAveragePriceService = (ExchangeAveragePriceService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchangeAveragePriceService;
    }
}
