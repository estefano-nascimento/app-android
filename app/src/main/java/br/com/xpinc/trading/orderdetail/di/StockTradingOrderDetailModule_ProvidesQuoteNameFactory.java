package br.com.xpinc.trading.orderdetail.di;

import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailModule_ProvidesQuoteNameFactory implements Factory<String> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockTradingOrderDetailActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private StockTradingOrderDetailModule_ProvidesQuoteNameFactory(Provider<StockTradingOrderDetailActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.IsEnabledMessageCompanion.get());
            throw null;
        }
        String strColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i3 = IsEnabledMessage + 75;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return strColorUtils;
        }
        throw null;
    }

    public static StockTradingOrderDetailModule_ProvidesQuoteNameFactory ColorUtilsCompanion(Provider<StockTradingOrderDetailActivity> provider) {
        int i = 2 % 2;
        StockTradingOrderDetailModule_ProvidesQuoteNameFactory stockTradingOrderDetailModule_ProvidesQuoteNameFactory = new StockTradingOrderDetailModule_ProvidesQuoteNameFactory(provider);
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailModule_ProvidesQuoteNameFactory;
    }

    private static String ColorUtils(StockTradingOrderDetailActivity stockTradingOrderDetailActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(StockTradingOrderDetailModule.IsEnabledMessage(stockTradingOrderDetailActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
