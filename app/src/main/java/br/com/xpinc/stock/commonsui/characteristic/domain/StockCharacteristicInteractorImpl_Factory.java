package br.com.xpinc.stock.commonsui.characteristic.domain;

import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import dagger.internal.Factory;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockCharacteristicInteractorImpl_Factory implements Factory<StockCharacteristicInteractorImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<BehaviorSubject<Quote>> ColorUtils;
    private final Provider<String> FlutterError;
    private final Provider<ExchangeQuoteDataSource> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        StockCharacteristicInteractorImpl stockCharacteristicInteractorImplColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            stockCharacteristicInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 40 / 0;
        } else {
            stockCharacteristicInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return stockCharacteristicInteractorImplColorUtilsCompanion;
    }

    private StockCharacteristicInteractorImpl_Factory(Provider<String> provider, Provider<BehaviorSubject<Quote>> provider2, Provider<ExchangeQuoteDataSource> provider3) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
    }

    private StockCharacteristicInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockCharacteristicInteractorImpl stockCharacteristicInteractorImpl = new StockCharacteristicInteractorImpl(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockCharacteristicInteractorImpl;
    }

    public static StockCharacteristicInteractorImpl_Factory IsEnabledMessageCompanion(Provider<String> provider, Provider<BehaviorSubject<Quote>> provider2, Provider<ExchangeQuoteDataSource> provider3) {
        int i = 2 % 2;
        StockCharacteristicInteractorImpl_Factory stockCharacteristicInteractorImpl_Factory = new StockCharacteristicInteractorImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockCharacteristicInteractorImpl_Factory;
    }
}
