package br.com.xpinc.stock.trading.faq.di;

import br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingFaqModule_ProvidesQuoteNameFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockTradingFaqActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        String strIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 43 / 0;
        }
        return strIsEnabledMessage;
    }

    private StockTradingFaqModule_ProvidesQuoteNameFactory(Provider<StockTradingFaqActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    public static StockTradingFaqModule_ProvidesQuoteNameFactory FlutterError(Provider<StockTradingFaqActivity> provider) {
        int i = 2 % 2;
        StockTradingFaqModule_ProvidesQuoteNameFactory stockTradingFaqModule_ProvidesQuoteNameFactory = new StockTradingFaqModule_ProvidesQuoteNameFactory(provider);
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingFaqModule_ProvidesQuoteNameFactory;
    }

    private static String ColorUtilsCompanion(StockTradingFaqActivity stockTradingFaqActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(StockTradingFaqModule.IsEnabledMessage(stockTradingFaqActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        String str = (String) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
