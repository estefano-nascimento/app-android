package br.com.xpinc.stock.management.position.positiontab.presentation;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionUiModelImpl_Factory implements Factory<StockPositionUiModelImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Resources> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        StockPositionUiModelImpl stockPositionUiModelImplColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtilsCompanion + 33;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return stockPositionUiModelImplColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private StockPositionUiModelImpl_Factory(Provider<Resources> provider) {
        this.FlutterError = provider;
    }

    private StockPositionUiModelImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockPositionUiModelImpl stockPositionUiModelImpl = new StockPositionUiModelImpl(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPositionUiModelImpl;
        }
        throw null;
    }

    public static StockPositionUiModelImpl_Factory IsEnabledMessage(Provider<Resources> provider) {
        int i = 2 % 2;
        StockPositionUiModelImpl_Factory stockPositionUiModelImpl_Factory = new StockPositionUiModelImpl_Factory(provider);
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionUiModelImpl_Factory;
    }
}
