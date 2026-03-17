package br.com.xpinc.stock.commonsui.booking.domain;

import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockBookingInteractorImpl_Factory implements Factory<StockBookingInteractorImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ExchangeBookingDataSource> ColorUtils;
    private final Provider<ExchangeQuoteDataSource> ColorUtilsCompanion;
    private final Provider<String> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockBookingInteractorImpl stockBookingInteractorImplIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockBookingInteractorImplIsEnabledMessage;
    }

    private StockBookingInteractorImpl_Factory(Provider<ExchangeBookingDataSource> provider, Provider<ExchangeQuoteDataSource> provider2, Provider<String> provider3) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
    }

    private StockBookingInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockBookingInteractorImpl stockBookingInteractorImpl = new StockBookingInteractorImpl(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockBookingInteractorImpl;
    }

    public static StockBookingInteractorImpl_Factory IsEnabledMessageCompanion(Provider<ExchangeBookingDataSource> provider, Provider<ExchangeQuoteDataSource> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        StockBookingInteractorImpl_Factory stockBookingInteractorImpl_Factory = new StockBookingInteractorImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockBookingInteractorImpl_Factory;
    }
}
