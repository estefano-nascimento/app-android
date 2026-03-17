package br.com.xpinc.stock.trading.faq.di;

import br.com.xpinc.stock.trading.faq.di.StockTradingFaqModule;
import br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingFaqModule_Companion_ProvidesQuoteNameFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StockTradingFaqActivity> FlutterError;
    private final StockTradingFaqModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.IsEnabledMessage, this.FlutterError.get());
        }
        int i3 = 39 / 0;
        return ColorUtils(this.IsEnabledMessage, this.FlutterError.get());
    }

    private static String ColorUtils(StockTradingFaqModule.Companion companion, StockTradingFaqActivity stockTradingFaqActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(stockTradingFaqActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        return str;
    }
}
