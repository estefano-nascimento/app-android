package br.com.xpinc.stock.analysis.watchlist.list.data;

import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class StockMarketManagerImp_Factory implements Factory<StockMarketManagerImp> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ExchangeQuoteDataSource> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private StockMarketManagerImp_Factory(Provider<ExchangeQuoteDataSource> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockMarketManagerImp ColorUtilsCompanion() {
        int i = 2 % 2;
        StockMarketManagerImp stockMarketManagerImp = new StockMarketManagerImp(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockMarketManagerImp;
    }

    public static StockMarketManagerImp_Factory IsEnabledMessageCompanion(Provider<ExchangeQuoteDataSource> provider) {
        int i = 2 % 2;
        StockMarketManagerImp_Factory stockMarketManagerImp_Factory = new StockMarketManagerImp_Factory(provider);
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockMarketManagerImp_Factory;
    }
}
