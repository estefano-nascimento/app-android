package br.com.xpinc.stock.analysis.assetlist.data;

import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAssetsListRepositoryImpl_Factory implements Factory<StockAssetsListRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<ExchangeQuoteService> ColorUtilsCompanion;
    private final Provider<ExchangeSecurityListService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockAssetsListRepositoryImpl_Factory(Provider<ExchangeQuoteService> provider, Provider<ExchangeSecurityListService> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private StockAssetsListRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockAssetsListRepositoryImpl stockAssetsListRepositoryImpl = new StockAssetsListRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockAssetsListRepositoryImpl;
    }

    public static StockAssetsListRepositoryImpl_Factory FlutterError(Provider<ExchangeQuoteService> provider, Provider<ExchangeSecurityListService> provider2) {
        int i = 2 % 2;
        StockAssetsListRepositoryImpl_Factory stockAssetsListRepositoryImpl_Factory = new StockAssetsListRepositoryImpl_Factory(provider, provider2);
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockAssetsListRepositoryImpl_Factory;
    }
}
