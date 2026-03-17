package br.com.xpinc.stock.trading.tradinginformation.di;

import br.com.xpinc.stock.trading.tradinginformation.di.StockTradingInformationModule;
import br.com.xpinc.stock.trading.tradinginformation.presentation.view.StockTradingInformationFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingInformationModule_Companion_ProvideMinQuantityFactory implements Factory<Double> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final StockTradingInformationModule.Companion FlutterError;
    private final Provider<StockTradingInformationFragment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double dIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return dIsEnabledMessageCompanion;
        }
        throw null;
    }

    private Double IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double dValueOf = Double.valueOf(IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get()));
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dValueOf;
    }

    private static double IsEnabledMessageCompanion(StockTradingInformationModule.Companion companion, StockTradingInformationFragment stockTradingInformationFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        double dIsEnabledMessage = companion.IsEnabledMessage(stockTradingInformationFragment);
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return dIsEnabledMessage;
    }
}
