package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.basetrade.di.StockBaseTradeModule;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StopTradeState;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBaseTradeModule_Companion_ProvideStockTradingStopTradeStateFactory implements Factory<MutableLiveData<StopTradeState>> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final StockBaseTradeModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private MutableLiveData<StopTradeState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.IsEnabledMessage);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<StopTradeState> mutableLiveDataColorUtils = ColorUtils(this.IsEnabledMessage);
        int i3 = FlutterError + 101;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 15 / 0;
        }
        return mutableLiveDataColorUtils;
    }

    private static MutableLiveData<StopTradeState> ColorUtils(StockBaseTradeModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (MutableLiveData) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
