package br.com.xpinc.stock.trading.basetrade.di;

import androidx.view.MutableLiveData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeModule_ProvideWarrantyCurrentQuantityLiveDataFactory implements Factory<MutableLiveData<Double>> {
    private static final StockBaseTradeModule_ProvideWarrantyCurrentQuantityLiveDataFactory ColorUtils = new StockBaseTradeModule_ProvideWarrantyCurrentQuantityLiveDataFactory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveDataColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataColorUtils;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 101;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static MutableLiveData<Double> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<Double> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(StockBaseTradeModule.WakelockPlusApi(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return mutableLiveData;
    }

    public static StockBaseTradeModule_ProvideWarrantyCurrentQuantityLiveDataFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StockBaseTradeModule_ProvideWarrantyCurrentQuantityLiveDataFactory stockBaseTradeModule_ProvideWarrantyCurrentQuantityLiveDataFactory = ColorUtils;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 2 / 0;
        }
        return stockBaseTradeModule_ProvideWarrantyCurrentQuantityLiveDataFactory;
    }
}
