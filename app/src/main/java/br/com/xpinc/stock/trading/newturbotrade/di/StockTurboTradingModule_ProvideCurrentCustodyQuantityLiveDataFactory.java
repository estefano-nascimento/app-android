package br.com.xpinc.stock.trading.newturbotrade.di;

import androidx.view.MutableLiveData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingModule_ProvideCurrentCustodyQuantityLiveDataFactory implements Factory<MutableLiveData<Double>> {
    private static final StockTurboTradingModule_ProvideCurrentCustodyQuantityLiveDataFactory ColorUtils = new StockTurboTradingModule_ProvideCurrentCustodyQuantityLiveDataFactory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveDataFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static MutableLiveData<Double> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveDataIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<Double> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(StockTurboTradingModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return mutableLiveData;
    }

    public static StockTurboTradingModule_ProvideCurrentCustodyQuantityLiveDataFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StockTurboTradingModule_ProvideCurrentCustodyQuantityLiveDataFactory stockTurboTradingModule_ProvideCurrentCustodyQuantityLiveDataFactory = ColorUtils;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return stockTurboTradingModule_ProvideCurrentCustodyQuantityLiveDataFactory;
    }
}
