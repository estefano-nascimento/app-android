package br.com.xpinc.stock.trading.newturbotrade.terms.di;

import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingTermModule_ProvidesQuoteNameFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<StockTurboTradingTermActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            strColorUtils = ColorUtils();
            int i3 = 93 / 0;
        } else {
            strColorUtils = ColorUtils();
        }
        int i4 = ColorUtils + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private StockTurboTradingTermModule_ProvidesQuoteNameFactory(Provider<StockTurboTradingTermActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(this.IsEnabledMessageCompanion.get());
            obj.hashCode();
            throw null;
        }
        String strColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtilsCompanion + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return strColorUtils;
        }
        throw null;
    }

    public static StockTurboTradingTermModule_ProvidesQuoteNameFactory FlutterError(Provider<StockTurboTradingTermActivity> provider) {
        int i = 2 % 2;
        StockTurboTradingTermModule_ProvidesQuoteNameFactory stockTurboTradingTermModule_ProvidesQuoteNameFactory = new StockTurboTradingTermModule_ProvidesQuoteNameFactory(provider);
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTurboTradingTermModule_ProvidesQuoteNameFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtils(StockTurboTradingTermActivity stockTurboTradingTermActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(StockTurboTradingTermModule.IsEnabledMessage(stockTurboTradingTermActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
