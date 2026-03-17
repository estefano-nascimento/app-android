package br.com.xpinc.stock.management.position.ordertable.domain;

import android.content.res.Resources;
import br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionOrderTableInteractorImpl_Factory implements Factory<StockPositionOrderTableInteractorImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Resources> ColorUtils;
    private final Provider<StockPositionOrderTableRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private StockPositionOrderTableInteractorImpl_Factory(Provider<StockPositionOrderTableRepository> provider, Provider<Resources> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
    }

    private StockPositionOrderTableInteractorImpl ColorUtils() {
        int i = 2 % 2;
        StockPositionOrderTableInteractorImpl stockPositionOrderTableInteractorImpl = new StockPositionOrderTableInteractorImpl(this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionOrderTableInteractorImpl;
    }

    public static StockPositionOrderTableInteractorImpl_Factory IsEnabledMessageCompanion(Provider<StockPositionOrderTableRepository> provider, Provider<Resources> provider2) {
        int i = 2 % 2;
        StockPositionOrderTableInteractorImpl_Factory stockPositionOrderTableInteractorImpl_Factory = new StockPositionOrderTableInteractorImpl_Factory(provider, provider2);
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
        return stockPositionOrderTableInteractorImpl_Factory;
    }
}
