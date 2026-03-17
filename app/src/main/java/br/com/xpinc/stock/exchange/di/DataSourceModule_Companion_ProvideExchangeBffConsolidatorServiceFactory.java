package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.ExchangeBffService;
import br.com.xpinc.stock.exchange.di.DataSourceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class DataSourceModule_Companion_ProvideExchangeBffConsolidatorServiceFactory implements Factory<ExchangeBffService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final DataSourceModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExchangeBffService exchangeBffServiceFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return exchangeBffServiceFlutterError;
    }

    private ExchangeBffService FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        throw null;
    }

    private static ExchangeBffService FlutterError(DataSourceModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ExchangeBffService exchangeBffService = (ExchangeBffService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return exchangeBffService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
