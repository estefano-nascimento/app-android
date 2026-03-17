package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.basetrade.di.StockBaseTradeModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBaseTradeModule_Companion_ProvideCurrentCustodyQuantityLiveDataFactory implements Factory<MutableLiveData<Double>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final StockBaseTradeModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        MutableLiveData<Double> mutableLiveDataIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            mutableLiveDataIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 62 / 0;
        } else {
            mutableLiveDataIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = FlutterError + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataIsEnabledMessageCompanion;
        }
        throw null;
    }

    private MutableLiveData<Double> IsEnabledMessageCompanion() {
        MutableLiveData<Double> mutableLiveDataColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            mutableLiveDataColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion);
            int i3 = 51 / 0;
        } else {
            mutableLiveDataColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }
        int i4 = IsEnabledMessage + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataColorUtilsCompanion;
    }

    private static MutableLiveData<Double> ColorUtilsCompanion(StockBaseTradeModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 65 / 0;
        }
        return mutableLiveData;
    }
}
