package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeModule_ProvideCurrentCustodyQuantityLiveDataFactory implements Factory<MutableLiveData<Double>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static final StockBaseTradeModule_ProvideCurrentCustodyQuantityLiveDataFactory FlutterError = new StockBaseTradeModule_ProvideCurrentCustodyQuantityLiveDataFactory();
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveDataFlutterError = FlutterError();
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataFlutterError;
    }

    static {
        int i = IsEnabledMessage + 39;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 19 / 0;
        }
    }

    private static MutableLiveData<Double> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataIsEnabledMessage;
        }
        throw null;
    }

    private static MutableLiveData<Double> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(StockBaseTradeModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return mutableLiveData;
    }

    public static StockBaseTradeModule_ProvideCurrentCustodyQuantityLiveDataFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockBaseTradeModule_ProvideCurrentCustodyQuantityLiveDataFactory stockBaseTradeModule_ProvideCurrentCustodyQuantityLiveDataFactory = FlutterError;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return stockBaseTradeModule_ProvideCurrentCustodyQuantityLiveDataFactory;
        }
        throw null;
    }
}
