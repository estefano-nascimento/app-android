package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangeBookingDataSourceImpl_Factory implements Factory<ExchangeBookingDataSourceImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<ExchangeService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExchangeBookingDataSourceImpl exchangeBookingDataSourceImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return exchangeBookingDataSourceImplColorUtilsCompanion;
    }

    private ExchangeBookingDataSourceImpl_Factory(Provider<ExchangeService> provider) {
        this.ColorUtils = provider;
    }

    private ExchangeBookingDataSourceImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl = new ExchangeBookingDataSourceImpl(this.ColorUtils.get());
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
        return exchangeBookingDataSourceImpl;
    }

    public static ExchangeBookingDataSourceImpl_Factory FlutterError(Provider<ExchangeService> provider) {
        int i = 2 % 2;
        ExchangeBookingDataSourceImpl_Factory exchangeBookingDataSourceImpl_Factory = new ExchangeBookingDataSourceImpl_Factory(provider);
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return exchangeBookingDataSourceImpl_Factory;
    }
}
