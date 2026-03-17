package br.com.xpinc.trading.orderdetail.di;

import br.com.xpinc.trading.orderdetail.di.StockTradingOrderDetailModule;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingOrderDetailModule_Companion_ProvidesQuoteNameFactory implements Factory<String> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockTradingOrderDetailModule.Companion ColorUtils;
    private final Provider<StockTradingOrderDetailActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.ColorUtils, this.ColorUtilsCompanion.get());
        }
        int i3 = 3 / 0;
        return IsEnabledMessageCompanion(this.ColorUtils, this.ColorUtilsCompanion.get());
    }

    private static String IsEnabledMessageCompanion(StockTradingOrderDetailModule.Companion companion, StockTradingOrderDetailActivity stockTradingOrderDetailActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(stockTradingOrderDetailActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
