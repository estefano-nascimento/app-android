package br.com.xpinc.stock.exchange.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes8.dex */
public final class ExchangeDataSource_Factory implements Factory<ExchangeDataSource> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final ExchangeDataSource_Factory FlutterError = new ExchangeDataSource_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExchangeDataSource exchangeDataSourceIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return exchangeDataSourceIsEnabledMessage;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 37;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static ExchangeDataSource IsEnabledMessage() {
        int i = 2 % 2;
        ExchangeDataSource exchangeDataSource = new ExchangeDataSource();
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return exchangeDataSource;
    }
}
