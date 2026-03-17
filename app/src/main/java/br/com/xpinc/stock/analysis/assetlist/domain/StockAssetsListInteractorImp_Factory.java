package br.com.xpinc.stock.analysis.assetlist.domain;

import br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepository;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import dagger.internal.Factory;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAssetsListInteractorImp_Factory implements Factory<StockAssetsListInteractorImp> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private final Provider<StockAssetsListRepository> ColorUtils;
    private final Provider<RemoteConfigRepository> ColorUtilsCompanion;
    private final Provider<ExchangeQuoteDataSource> FlutterError;
    private final Provider<Locale> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StockAssetsListInteractorImp stockAssetsListInteractorImpIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 69;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockAssetsListInteractorImpIsEnabledMessageCompanion;
    }

    private StockAssetsListInteractorImp_Factory(Provider<ExchangeQuoteDataSource> provider, Provider<Locale> provider2, Provider<StockAssetsListRepository> provider3, Provider<RemoteConfigRepository> provider4) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private StockAssetsListInteractorImp IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockAssetsListInteractorImp stockAssetsListInteractorImp = new StockAssetsListInteractorImp(this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessage + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockAssetsListInteractorImp;
    }

    public static StockAssetsListInteractorImp_Factory IsEnabledMessageCompanion(Provider<ExchangeQuoteDataSource> provider, Provider<Locale> provider2, Provider<StockAssetsListRepository> provider3, Provider<RemoteConfigRepository> provider4) {
        int i = 2 % 2;
        StockAssetsListInteractorImp_Factory stockAssetsListInteractorImp_Factory = new StockAssetsListInteractorImp_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessage + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 76 / 0;
        }
        return stockAssetsListInteractorImp_Factory;
    }
}
