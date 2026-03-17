package br.com.xpinc.stock.trading.newturbotrade.di;

import br.com.xpinc.stock.trading.newturbotrade.di.StockTurboTradingModule;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTurboTradingModule_Companion_ProvidesQuoteNameFactory implements Factory<String> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockTurboTradingActivity> ColorUtils;
    private final StockTurboTradingModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            strColorUtils = ColorUtils();
            int i3 = 95 / 0;
        } else {
            strColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessage + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String ColorUtils() {
        String strIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            strIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils.get());
            int i3 = 30 / 0;
        } else {
            strIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        }
        int i4 = IsEnabledMessage + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessage;
        }
        throw null;
    }

    private static String IsEnabledMessage(StockTurboTradingModule.Companion companion, StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtils(stockTurboTradingActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
