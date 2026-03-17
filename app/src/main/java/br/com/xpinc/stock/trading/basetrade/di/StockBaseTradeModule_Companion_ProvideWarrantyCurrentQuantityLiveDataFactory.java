package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.basetrade.di.StockBaseTradeModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBaseTradeModule_Companion_ProvideWarrantyCurrentQuantityLiveDataFactory implements Factory<MutableLiveData<Double>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final StockBaseTradeModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Double> mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 113;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return mutableLiveDataIsEnabledMessage;
        }
        throw null;
    }

    private MutableLiveData<Double> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveDataColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage);
        int i4 = ColorUtils + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataColorUtilsCompanion;
    }

    private static MutableLiveData<Double> ColorUtilsCompanion(StockBaseTradeModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(companion.WakelockPlusApi(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }
}
