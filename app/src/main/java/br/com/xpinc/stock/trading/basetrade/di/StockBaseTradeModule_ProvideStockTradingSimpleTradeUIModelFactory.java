package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeModule_ProvideStockTradingSimpleTradeUIModelFactory implements Factory<MutableLiveData<StockTradingSimpleTradeUIModel>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final StockBaseTradeModule_ProvideStockTradingSimpleTradeUIModelFactory IsEnabledMessageCompanion = new StockBaseTradeModule_ProvideStockTradingSimpleTradeUIModelFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return mutableLiveDataIsEnabledMessage;
    }

    static {
        int i = FlutterError + 45;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<StockTradingSimpleTradeUIModel> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveDataIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<StockTradingSimpleTradeUIModel> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(StockBaseTradeModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public static StockBaseTradeModule_ProvideStockTradingSimpleTradeUIModelFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockBaseTradeModule_ProvideStockTradingSimpleTradeUIModelFactory stockBaseTradeModule_ProvideStockTradingSimpleTradeUIModelFactory = IsEnabledMessageCompanion;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockBaseTradeModule_ProvideStockTradingSimpleTradeUIModelFactory;
    }
}
