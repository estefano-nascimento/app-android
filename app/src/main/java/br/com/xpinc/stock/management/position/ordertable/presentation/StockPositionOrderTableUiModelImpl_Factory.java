package br.com.xpinc.stock.management.position.ordertable.presentation;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionOrderTableUiModelImpl_Factory implements Factory<StockPositionOrderTableUiModelImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Resources> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockPositionOrderTableUiModelImpl stockPositionOrderTableUiModelImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockPositionOrderTableUiModelImplColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockPositionOrderTableUiModelImpl_Factory(Provider<Resources> provider) {
        this.FlutterError = provider;
    }

    private StockPositionOrderTableUiModelImpl ColorUtils() {
        int i = 2 % 2;
        StockPositionOrderTableUiModelImpl stockPositionOrderTableUiModelImpl = new StockPositionOrderTableUiModelImpl(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionOrderTableUiModelImpl;
    }

    public static StockPositionOrderTableUiModelImpl_Factory FlutterError(Provider<Resources> provider) {
        int i = 2 % 2;
        StockPositionOrderTableUiModelImpl_Factory stockPositionOrderTableUiModelImpl_Factory = new StockPositionOrderTableUiModelImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionOrderTableUiModelImpl_Factory;
    }
}
