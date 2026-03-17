package br.com.xpinc.stock.domain;

import br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockMarketInteractorImpl_Factory implements Factory<StockMarketInteractorImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<MarginLoanDeeplinkRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockMarketInteractorImpl stockMarketInteractorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockMarketInteractorImplIsEnabledMessageCompanion;
    }

    private StockMarketInteractorImpl_Factory(Provider<MarginLoanDeeplinkRepository> provider) {
        this.FlutterError = provider;
    }

    private StockMarketInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockMarketInteractorImpl stockMarketInteractorImpl = new StockMarketInteractorImpl(this.FlutterError.get());
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 97 / 0;
        }
        return stockMarketInteractorImpl;
    }

    public static StockMarketInteractorImpl_Factory FlutterError(Provider<MarginLoanDeeplinkRepository> provider) {
        int i = 2 % 2;
        StockMarketInteractorImpl_Factory stockMarketInteractorImpl_Factory = new StockMarketInteractorImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockMarketInteractorImpl_Factory;
    }
}
