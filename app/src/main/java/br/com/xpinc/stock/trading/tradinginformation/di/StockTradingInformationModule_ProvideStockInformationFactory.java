package br.com.xpinc.stock.trading.tradinginformation.di;

import br.com.xpinc.stock.trading.tradinginformation.presentation.view.StockTradingInformationFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingInformationModule_ProvideStockInformationFactory implements Factory<String> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StockTradingInformationFragment> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingInformationModule_ProvideStockInformationFactory(Provider<StockTradingInformationFragment> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    public static StockTradingInformationModule_ProvideStockInformationFactory IsEnabledMessageCompanion(Provider<StockTradingInformationFragment> provider) {
        int i = 2 % 2;
        StockTradingInformationModule_ProvideStockInformationFactory stockTradingInformationModule_ProvideStockInformationFactory = new StockTradingInformationModule_ProvideStockInformationFactory(provider);
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingInformationModule_ProvideStockInformationFactory;
    }

    private static String IsEnabledMessageCompanion(StockTradingInformationFragment stockTradingInformationFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(StockTradingInformationModule.ColorUtils(stockTradingInformationFragment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
