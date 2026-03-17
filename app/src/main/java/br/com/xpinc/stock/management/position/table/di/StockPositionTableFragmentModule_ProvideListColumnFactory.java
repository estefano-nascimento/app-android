package br.com.xpinc.stock.management.position.table.di;

import br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn;
import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionTableFragmentModule_ProvideListColumnFactory implements Factory<List<StockTypeColumn>> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<StockPositionTableFragment> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<StockTypeColumn> listColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return listColorUtils;
        }
        throw null;
    }

    private StockPositionTableFragmentModule_ProvideListColumnFactory(Provider<StockPositionTableFragment> provider) {
        this.ColorUtils = provider;
    }

    private List<StockTypeColumn> ColorUtils() {
        List<StockTypeColumn> listFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            listFlutterError = FlutterError(this.ColorUtils.get());
            int i3 = 78 / 0;
        } else {
            listFlutterError = FlutterError(this.ColorUtils.get());
        }
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return listFlutterError;
        }
        throw null;
    }

    public static StockPositionTableFragmentModule_ProvideListColumnFactory ColorUtilsCompanion(Provider<StockPositionTableFragment> provider) {
        int i = 2 % 2;
        StockPositionTableFragmentModule_ProvideListColumnFactory stockPositionTableFragmentModule_ProvideListColumnFactory = new StockPositionTableFragmentModule_ProvideListColumnFactory(provider);
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionTableFragmentModule_ProvideListColumnFactory;
    }

    private static List<StockTypeColumn> FlutterError(StockPositionTableFragment stockPositionTableFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<StockTypeColumn> list = (List) Preconditions.IsEnabledMessage(StockPositionTableFragmentModule.IsEnabledMessage(stockPositionTableFragment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }
}
