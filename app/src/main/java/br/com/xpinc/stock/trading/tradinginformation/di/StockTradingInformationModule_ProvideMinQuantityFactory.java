package br.com.xpinc.stock.trading.tradinginformation.di;

import br.com.xpinc.stock.trading.tradinginformation.presentation.view.StockTradingInformationFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingInformationModule_ProvideMinQuantityFactory implements Factory<Double> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<StockTradingInformationFragment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        Double dColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            dColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 0 / 0;
        } else {
            dColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return dColorUtilsCompanion;
    }

    private StockTradingInformationModule_ProvideMinQuantityFactory(Provider<StockTradingInformationFragment> provider) {
        this.FlutterError = provider;
    }

    private Double ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return Double.valueOf(ColorUtils(this.FlutterError.get()));
        }
        Double.valueOf(ColorUtils(this.FlutterError.get()));
        throw null;
    }

    public static StockTradingInformationModule_ProvideMinQuantityFactory ColorUtils(Provider<StockTradingInformationFragment> provider) {
        int i = 2 % 2;
        StockTradingInformationModule_ProvideMinQuantityFactory stockTradingInformationModule_ProvideMinQuantityFactory = new StockTradingInformationModule_ProvideMinQuantityFactory(provider);
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingInformationModule_ProvideMinQuantityFactory;
    }

    private static double ColorUtils(StockTradingInformationFragment stockTradingInformationFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return StockTradingInformationModule.IsEnabledMessageCompanion(stockTradingInformationFragment);
        }
        StockTradingInformationModule.IsEnabledMessageCompanion(stockTradingInformationFragment);
        throw null;
    }
}
