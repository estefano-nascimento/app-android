package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidesStockFooterPositionFactory implements Factory<StockFooterPosition> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final StockPositionModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        StockFooterPosition stockFooterPositionFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            stockFooterPositionFlutterError = FlutterError();
            int i3 = 95 / 0;
        } else {
            stockFooterPositionFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockFooterPositionFlutterError;
    }

    private StockFooterPosition FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.IsEnabledMessageCompanion);
            throw null;
        }
        StockFooterPosition stockFooterPositionFlutterError = FlutterError(this.IsEnabledMessageCompanion);
        int i3 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return stockFooterPositionFlutterError;
        }
        throw null;
    }

    private static StockFooterPosition FlutterError(StockPositionModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockFooterPosition stockFooterPosition = (StockFooterPosition) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return stockFooterPosition;
    }
}
