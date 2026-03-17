package br.com.xpinc.stock.management.position.table.di;

import br.com.xpinc.stock.management.position.table.di.StockPositionTableFragmentModule;
import br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn;
import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionTableFragmentModule_Companion_ProvideListColumnFactory implements Factory<List<StockTypeColumn>> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final StockPositionTableFragmentModule.Companion ColorUtils;
    private final Provider<StockPositionTableFragment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<StockTypeColumn> listColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return listColorUtilsCompanion;
    }

    private List<StockTypeColumn> ColorUtilsCompanion() {
        List<StockTypeColumn> listColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            listColorUtils = ColorUtils(this.ColorUtils, this.IsEnabledMessage.get());
            int i3 = 40 / 0;
        } else {
            listColorUtils = ColorUtils(this.ColorUtils, this.IsEnabledMessage.get());
        }
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listColorUtils;
    }

    private static List<StockTypeColumn> ColorUtils(StockPositionTableFragmentModule.Companion companion, StockPositionTableFragment stockPositionTableFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<StockTypeColumn> list = (List) Preconditions.IsEnabledMessage(companion.FlutterError(stockPositionTableFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }
}
