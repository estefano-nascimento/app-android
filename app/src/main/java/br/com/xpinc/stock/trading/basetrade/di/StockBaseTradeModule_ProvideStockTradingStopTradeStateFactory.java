package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StopTradeState;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeModule_ProvideStockTradingStopTradeStateFactory implements Factory<MutableLiveData<StopTradeState>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static final StockBaseTradeModule_ProvideStockTradingStopTradeStateFactory IsEnabledMessageCompanion = new StockBaseTradeModule_ProvideStockTradingStopTradeStateFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StopTradeState> mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataIsEnabledMessage;
    }

    static {
        int i = FlutterError + 99;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<StopTradeState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StopTradeState> mutableLiveDataFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataFlutterError;
    }

    private static MutableLiveData<StopTradeState> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (MutableLiveData) Preconditions.IsEnabledMessage(StockBaseTradeModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        }
        throw null;
    }

    public static StockBaseTradeModule_ProvideStockTradingStopTradeStateFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockBaseTradeModule_ProvideStockTradingStopTradeStateFactory stockBaseTradeModule_ProvideStockTradingStopTradeStateFactory = IsEnabledMessageCompanion;
        int i5 = i2 + 41;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockBaseTradeModule_ProvideStockTradingStopTradeStateFactory;
    }
}
