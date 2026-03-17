package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSEService;
import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidesPositionSSEServiceFactory implements Factory<StockPositionSSEService> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockPositionModule.Companion ColorUtils;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockPositionSSEService stockPositionSSEServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionSSEServiceIsEnabledMessageCompanion;
    }

    private StockPositionSSEService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.ColorUtils, this.ColorUtilsCompanion.get());
        }
        int i3 = 50 / 0;
        return IsEnabledMessage(this.ColorUtils, this.ColorUtilsCompanion.get());
    }

    private static StockPositionSSEService IsEnabledMessage(StockPositionModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockPositionSSEService stockPositionSSEService = (StockPositionSSEService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return stockPositionSSEService;
    }
}
