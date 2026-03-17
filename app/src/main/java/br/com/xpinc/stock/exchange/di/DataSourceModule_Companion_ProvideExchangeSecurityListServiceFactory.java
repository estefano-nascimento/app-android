package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import br.com.xpinc.stock.exchange.di.DataSourceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class DataSourceModule_Companion_ProvideExchangeSecurityListServiceFactory implements Factory<ExchangeSecurityListService> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final DataSourceModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExchangeSecurityListService exchangeSecurityListServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return exchangeSecurityListServiceFlutterError;
    }

    private ExchangeSecurityListService FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeSecurityListService exchangeSecurityListServiceIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return exchangeSecurityListServiceIsEnabledMessage;
    }

    private static ExchangeSecurityListService IsEnabledMessage(DataSourceModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExchangeSecurityListService exchangeSecurityListService = (ExchangeSecurityListService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return exchangeSecurityListService;
    }
}
