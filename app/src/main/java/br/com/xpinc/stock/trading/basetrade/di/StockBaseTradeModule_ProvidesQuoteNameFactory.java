package br.com.xpinc.stock.trading.basetrade.di;

import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeModule_ProvidesQuoteNameFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<StockBaseTradeActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtilsCompanion + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtilsCompanion;
    }

    private StockBaseTradeModule_ProvidesQuoteNameFactory(Provider<StockBaseTradeActivity> provider) {
        this.FlutterError = provider;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    public static StockBaseTradeModule_ProvidesQuoteNameFactory FlutterError(Provider<StockBaseTradeActivity> provider) {
        int i = 2 % 2;
        StockBaseTradeModule_ProvidesQuoteNameFactory stockBaseTradeModule_ProvidesQuoteNameFactory = new StockBaseTradeModule_ProvidesQuoteNameFactory(provider);
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockBaseTradeModule_ProvidesQuoteNameFactory;
        }
        throw null;
    }

    private static String IsEnabledMessageCompanion(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(StockBaseTradeModule.ColorUtilsCompanion(stockBaseTradeActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
