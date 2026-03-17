package br.com.xpinc.stock.trading.order.presentation.view;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderFragment_MembersInjector implements MembersInjector<StockTradingOrderFragment> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public static void IsEnabledMessage(StockTradingOrderFragment stockTradingOrderFragment, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        stockTradingOrderFragment.flutterCrossingManager = flutterCrossingManager;
        int i4 = FlutterError + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
