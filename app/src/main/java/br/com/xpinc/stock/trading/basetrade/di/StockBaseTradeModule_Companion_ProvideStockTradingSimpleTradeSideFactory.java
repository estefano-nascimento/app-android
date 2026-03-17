package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.basetrade.di.StockBaseTradeModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBaseTradeModule_Companion_ProvideStockTradingSimpleTradeSideFactory implements Factory<MutableLiveData<Side>> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockBaseTradeModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        MutableLiveData<Side> mutableLiveDataColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            mutableLiveDataColorUtils = ColorUtils();
            int i3 = 49 / 0;
        } else {
            mutableLiveDataColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private MutableLiveData<Side> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Side> mutableLiveDataIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion);
        int i4 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataIsEnabledMessage;
    }

    private static MutableLiveData<Side> IsEnabledMessage(StockBaseTradeModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Side> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }
}
