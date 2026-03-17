package br.com.xpinc.stock.exchange.data.signalr;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangeBookSignalRDataSourceImpl_Factory implements Factory<ExchangeBookSignalRDataSourceImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<SignalRConnectManager> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImplColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            exchangeBookSignalRDataSourceImplColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 60 / 0;
        } else {
            exchangeBookSignalRDataSourceImplColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = IsEnabledMessage + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return exchangeBookSignalRDataSourceImplColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ExchangeBookSignalRDataSourceImpl_Factory(Provider<SignalRConnectManager> provider) {
        this.ColorUtils = provider;
    }

    private ExchangeBookSignalRDataSourceImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl = new ExchangeBookSignalRDataSourceImpl(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return exchangeBookSignalRDataSourceImpl;
    }

    public static ExchangeBookSignalRDataSourceImpl_Factory FlutterError(Provider<SignalRConnectManager> provider) {
        int i = 2 % 2;
        ExchangeBookSignalRDataSourceImpl_Factory exchangeBookSignalRDataSourceImpl_Factory = new ExchangeBookSignalRDataSourceImpl_Factory(provider);
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return exchangeBookSignalRDataSourceImpl_Factory;
    }
}
