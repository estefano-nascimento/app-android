package br.com.xpinc.stock.trading.newturbotrade.di;

import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingModule_ProvidesQuoteNameFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<StockTurboTradingActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = ColorUtils + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTurboTradingModule_ProvidesQuoteNameFactory(Provider<StockTurboTradingActivity> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return strIsEnabledMessage;
    }

    public static StockTurboTradingModule_ProvidesQuoteNameFactory IsEnabledMessageCompanion(Provider<StockTurboTradingActivity> provider) {
        int i = 2 % 2;
        StockTurboTradingModule_ProvidesQuoteNameFactory stockTurboTradingModule_ProvidesQuoteNameFactory = new StockTurboTradingModule_ProvidesQuoteNameFactory(provider);
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTurboTradingModule_ProvidesQuoteNameFactory;
        }
        throw null;
    }

    private static String IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(StockTurboTradingModule.IsEnabledMessage(stockTurboTradingActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return str;
    }
}
