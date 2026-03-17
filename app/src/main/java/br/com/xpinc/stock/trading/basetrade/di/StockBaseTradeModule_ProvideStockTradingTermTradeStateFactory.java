package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeModule_ProvideStockTradingTermTradeStateFactory implements Factory<MutableLiveData<TermTradeState>> {
    private static final StockBaseTradeModule_ProvideStockTradingTermTradeStateFactory ColorUtils = new StockBaseTradeModule_ProvideStockTradingTermTradeStateFactory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<TermTradeState> mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataIsEnabledMessage;
    }

    static {
        int i = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<TermTradeState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        MutableLiveData<TermTradeState> mutableLiveDataFlutterError = FlutterError();
        int i3 = FlutterError + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return mutableLiveDataFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<TermTradeState> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        MutableLiveData<TermTradeState> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(StockBaseTradeModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = FlutterError + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveData;
    }

    public static StockBaseTradeModule_ProvideStockTradingTermTradeStateFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        StockBaseTradeModule_ProvideStockTradingTermTradeStateFactory stockBaseTradeModule_ProvideStockTradingTermTradeStateFactory = ColorUtils;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return stockBaseTradeModule_ProvideStockTradingTermTradeStateFactory;
    }
}
