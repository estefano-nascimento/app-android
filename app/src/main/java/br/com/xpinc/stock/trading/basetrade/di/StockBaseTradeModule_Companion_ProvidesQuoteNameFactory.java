package br.com.xpinc.stock.trading.basetrade.di;

import br.com.xpinc.stock.trading.basetrade.di.StockBaseTradeModule;
import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBaseTradeModule_Companion_ProvidesQuoteNameFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final StockBaseTradeModule.Companion ColorUtilsCompanion;
    private final Provider<StockBaseTradeActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        String strFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strFlutterError;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.ColorUtilsCompanion, this.FlutterError.get());
        }
        ColorUtils(this.ColorUtilsCompanion, this.FlutterError.get());
        throw null;
    }

    private static String ColorUtils(StockBaseTradeModule.Companion companion, StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.FlutterError(stockBaseTradeActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
        return str;
    }
}
