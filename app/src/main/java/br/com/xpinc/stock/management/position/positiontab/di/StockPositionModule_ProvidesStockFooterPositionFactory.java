package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.credit.servicecore.R;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidesStockFooterPositionFactory implements Factory<StockFooterPosition> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final StockPositionModule_ProvidesStockFooterPositionFactory FlutterError = new StockPositionModule_ProvidesStockFooterPositionFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        StockFooterPosition stockFooterPositionColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockFooterPositionColorUtils;
    }

    static {
        int i = ColorUtils + 53;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static StockFooterPosition ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockFooterPosition stockFooterPositionIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockFooterPositionIsEnabledMessageCompanion;
    }

    private static StockFooterPosition IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (StockFooterPosition) Preconditions.IsEnabledMessage((StockFooterPosition) StockPositionModule.ColorUtilsCompanion(new Object[0], R.raw.IsEnabledMessage(), -369039752, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 369039752, R.raw.IsEnabledMessage()), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockPositionModule_ProvidesStockFooterPositionFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StockPositionModule_ProvidesStockFooterPositionFactory stockPositionModule_ProvidesStockFooterPositionFactory = FlutterError;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockPositionModule_ProvidesStockFooterPositionFactory;
    }
}
