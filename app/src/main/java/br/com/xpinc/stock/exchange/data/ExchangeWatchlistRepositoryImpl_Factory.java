package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangeWatchlistRepositoryImpl_Factory implements Factory<ExchangeWatchlistRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<ExchangeQuoteService> ColorUtils;
    private final Provider<ExchangeSecurityListService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ExchangeWatchlistRepositoryImpl exchangeWatchlistRepositoryImplColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            exchangeWatchlistRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 54 / 0;
        } else {
            exchangeWatchlistRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = FlutterError + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchangeWatchlistRepositoryImplColorUtilsCompanion;
    }

    private ExchangeWatchlistRepositoryImpl_Factory(Provider<ExchangeSecurityListService> provider, Provider<ExchangeQuoteService> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
    }

    private ExchangeWatchlistRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        ExchangeWatchlistRepositoryImpl exchangeWatchlistRepositoryImpl = new ExchangeWatchlistRepositoryImpl(this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return exchangeWatchlistRepositoryImpl;
        }
        throw null;
    }

    public static ExchangeWatchlistRepositoryImpl_Factory IsEnabledMessageCompanion(Provider<ExchangeSecurityListService> provider, Provider<ExchangeQuoteService> provider2) {
        int i = 2 % 2;
        ExchangeWatchlistRepositoryImpl_Factory exchangeWatchlistRepositoryImpl_Factory = new ExchangeWatchlistRepositoryImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return exchangeWatchlistRepositoryImpl_Factory;
    }
}
