package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ExchangeQuoteDetailDataSourceImpl_Factory implements Factory<ExchangeQuoteDetailDataSourceImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<ExchangeQuoteService> ColorUtils;
    private final Provider<ExchangeSecurityListService> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeQuoteDetailDataSourceImpl exchangeQuoteDetailDataSourceImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 93;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchangeQuoteDetailDataSourceImplColorUtils;
    }

    private ExchangeQuoteDetailDataSourceImpl ColorUtils() {
        int i = 2 % 2;
        ExchangeQuoteDetailDataSourceImpl exchangeQuoteDetailDataSourceImpl = new ExchangeQuoteDetailDataSourceImpl(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return exchangeQuoteDetailDataSourceImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
