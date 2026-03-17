package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.exchange.domain.model.Side;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeModule_ProvideStockTradingSimpleTradeSideFactory implements Factory<MutableLiveData<Side>> {
    private static int ColorUtils = 1;
    private static final StockBaseTradeModule_ProvideStockTradingSimpleTradeSideFactory ColorUtilsCompanion = new StockBaseTradeModule_ProvideStockTradingSimpleTradeSideFactory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Side> mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessage + 35;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static MutableLiveData<Side> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        MutableLiveData<Side> mutableLiveDataColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveDataColorUtilsCompanion;
    }

    private static MutableLiveData<Side> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (MutableLiveData) Preconditions.IsEnabledMessage(StockBaseTradeModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockBaseTradeModule_ProvideStockTradingSimpleTradeSideFactory FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockBaseTradeModule_ProvideStockTradingSimpleTradeSideFactory stockBaseTradeModule_ProvideStockTradingSimpleTradeSideFactory = ColorUtilsCompanion;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockBaseTradeModule_ProvideStockTradingSimpleTradeSideFactory;
    }
}
