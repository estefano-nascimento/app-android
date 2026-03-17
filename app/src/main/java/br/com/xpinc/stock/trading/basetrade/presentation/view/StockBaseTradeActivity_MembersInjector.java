package br.com.xpinc.stock.trading.basetrade.presentation.view;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeActivity_MembersInjector implements MembersInjector<StockBaseTradeActivity> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static void IsEnabledMessage(StockBaseTradeActivity stockBaseTradeActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        stockBaseTradeActivity.flutterCrossingManager = flutterCrossingManager;
        int i4 = ColorUtils + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
