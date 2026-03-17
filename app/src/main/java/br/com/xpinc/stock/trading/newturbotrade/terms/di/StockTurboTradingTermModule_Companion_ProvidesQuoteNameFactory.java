package br.com.xpinc.stock.trading.newturbotrade.terms.di;

import br.com.xpinc.stock.trading.newturbotrade.terms.di.StockTurboTradingTermModule;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTurboTradingTermModule_Companion_ProvidesQuoteNameFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<StockTurboTradingTermActivity> ColorUtils;
    private final StockTurboTradingTermModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        String strFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 68 / 0;
        }
        return strFlutterError;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(this.IsEnabledMessageCompanion, this.ColorUtils.get());
            throw null;
        }
        String strFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        int i3 = FlutterError + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strFlutterError;
    }

    private static String FlutterError(StockTurboTradingTermModule.Companion companion, StockTurboTradingTermActivity stockTurboTradingTermActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(stockTurboTradingTermActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
