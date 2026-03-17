package br.com.xpinc.stock.management.position.table.data;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTableRepositoryImpl_Factory implements Factory<StockTableRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Resources> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTableRepositoryImpl stockTableRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTableRepositoryImplIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTableRepositoryImpl_Factory(Provider<Resources> provider) {
        this.ColorUtils = provider;
    }

    private StockTableRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTableRepositoryImpl stockTableRepositoryImpl = new StockTableRepositoryImpl(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTableRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTableRepositoryImpl_Factory ColorUtilsCompanion(Provider<Resources> provider) {
        int i = 2 % 2;
        StockTableRepositoryImpl_Factory stockTableRepositoryImpl_Factory = new StockTableRepositoryImpl_Factory(provider);
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTableRepositoryImpl_Factory;
    }
}
