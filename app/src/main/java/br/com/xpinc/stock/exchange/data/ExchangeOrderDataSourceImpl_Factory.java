package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.service.ExchangeAveragePriceService;
import br.com.xpinc.stock.exchange.data.service.ExchangeBffService;
import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangeOrderDataSourceImpl_Factory implements Factory<ExchangeOrderDataSourceImpl> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final Provider<ExchangeBffService> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<ExchangeService> FlutterError;
    private final Provider<RemoteConfigRepository> IsEnabledMessage;
    private final Provider<ExchangeAveragePriceService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ExchangeOrderDataSourceImpl exchangeOrderDataSourceImplFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 3;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return exchangeOrderDataSourceImplFlutterError;
    }

    private ExchangeOrderDataSourceImpl_Factory(Provider<ExchangeService> provider, Provider<CustomerCache> provider2, Provider<ExchangeAveragePriceService> provider3, Provider<ExchangeBffService> provider4, Provider<RemoteConfigRepository> provider5) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessage = provider5;
    }

    private ExchangeOrderDataSourceImpl FlutterError() {
        int i = 2 % 2;
        ExchangeOrderDataSourceImpl exchangeOrderDataSourceImpl = new ExchangeOrderDataSourceImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApi + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return exchangeOrderDataSourceImpl;
    }

    public static ExchangeOrderDataSourceImpl_Factory ColorUtils(Provider<ExchangeService> provider, Provider<CustomerCache> provider2, Provider<ExchangeAveragePriceService> provider3, Provider<ExchangeBffService> provider4, Provider<RemoteConfigRepository> provider5) {
        int i = 2 % 2;
        ExchangeOrderDataSourceImpl_Factory exchangeOrderDataSourceImpl_Factory = new ExchangeOrderDataSourceImpl_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApi + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return exchangeOrderDataSourceImpl_Factory;
    }
}
