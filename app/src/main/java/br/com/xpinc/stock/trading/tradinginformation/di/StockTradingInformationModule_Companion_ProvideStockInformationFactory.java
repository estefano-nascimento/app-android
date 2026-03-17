package br.com.xpinc.stock.trading.tradinginformation.di;

import br.com.xpinc.stock.trading.tradinginformation.di.StockTradingInformationModule;
import br.com.xpinc.stock.trading.tradinginformation.presentation.view.StockTradingInformationFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingInformationModule_Companion_ProvideStockInformationFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final StockTradingInformationModule.Companion ColorUtilsCompanion;
    private final Provider<StockTradingInformationFragment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 82 / 0;
        }
        return strFlutterError;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtils(StockTradingInformationModule.Companion companion, StockTradingInformationFragment stockTradingInformationFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(stockTradingInformationFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return str;
    }
}
