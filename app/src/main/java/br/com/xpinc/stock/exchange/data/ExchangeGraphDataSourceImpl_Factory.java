package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import dagger.internal.Factory;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ExchangeGraphDataSourceImpl_Factory implements Factory<ExchangeGraphDataSourceImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Locale> ColorUtilsCompanion;
    private final Provider<ExchangeService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExchangeGraphDataSourceImpl exchangeGraphDataSourceImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return exchangeGraphDataSourceImplColorUtilsCompanion;
    }

    private ExchangeGraphDataSourceImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        ExchangeGraphDataSourceImpl exchangeGraphDataSourceImpl = new ExchangeGraphDataSourceImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return exchangeGraphDataSourceImpl;
        }
        throw null;
    }
}
