package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.basetrade.di.StockBaseTradeModule;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBaseTradeModule_Companion_ProvideStockTradingTermTradeStateFactory implements Factory<MutableLiveData<TermTradeState>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final StockBaseTradeModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        MutableLiveData<TermTradeState> mutableLiveDataIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveDataIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 90 / 0;
        } else {
            mutableLiveDataIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
        return mutableLiveDataIsEnabledMessageCompanion;
    }

    private MutableLiveData<TermTradeState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<TermTradeState> mutableLiveDataFlutterError = FlutterError(this.IsEnabledMessage);
        int i4 = ColorUtils + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<TermTradeState> FlutterError(StockBaseTradeModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<TermTradeState> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }
}
