package br.com.xpinc.stock.trading.newturbotrade.presentation;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingActivity_MembersInjector implements MembersInjector<StockTurboTradingActivity> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static void IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        stockTurboTradingActivity.flutterCrossingManager = flutterCrossingManager;
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
