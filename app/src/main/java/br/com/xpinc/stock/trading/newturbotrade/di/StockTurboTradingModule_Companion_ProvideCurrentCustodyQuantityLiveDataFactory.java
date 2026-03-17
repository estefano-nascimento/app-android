package br.com.xpinc.stock.trading.newturbotrade.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.newturbotrade.di.StockTurboTradingModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTurboTradingModule_Companion_ProvideCurrentCustodyQuantityLiveDataFactory implements Factory<MutableLiveData<Double>> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final StockTurboTradingModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private MutableLiveData<Double> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.FlutterError);
        }
        ColorUtilsCompanion(this.FlutterError);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<Double> ColorUtilsCompanion(StockTurboTradingModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }
}
