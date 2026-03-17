package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.basetrade.di.StockBaseTradeModule;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBaseTradeModule_Companion_ProvideStockTradingSimpleTradeUIModelFactory implements Factory<MutableLiveData<StockTradingSimpleTradeUIModel>> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final StockBaseTradeModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataIsEnabledMessage;
    }

    private MutableLiveData<StockTradingSimpleTradeUIModel> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveDataIsEnabledMessage = IsEnabledMessage(this.FlutterError);
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataIsEnabledMessage;
    }

    private static MutableLiveData<StockTradingSimpleTradeUIModel> IsEnabledMessage(StockBaseTradeModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }
}
