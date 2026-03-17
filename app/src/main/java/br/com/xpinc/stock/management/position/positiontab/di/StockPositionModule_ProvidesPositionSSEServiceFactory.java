package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSEService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidesPositionSSEServiceFactory implements Factory<StockPositionSSEService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockPositionSSEService stockPositionSSEServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return stockPositionSSEServiceIsEnabledMessageCompanion;
    }

    private StockPositionModule_ProvidesPositionSSEServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockPositionSSEService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(this.ColorUtilsCompanion.get());
            throw null;
        }
        StockPositionSSEService stockPositionSSEServiceFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 65;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return stockPositionSSEServiceFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static StockPositionModule_ProvidesPositionSSEServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockPositionModule_ProvidesPositionSSEServiceFactory stockPositionModule_ProvidesPositionSSEServiceFactory = new StockPositionModule_ProvidesPositionSSEServiceFactory(provider);
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionModule_ProvidesPositionSSEServiceFactory;
    }

    private static StockPositionSSEService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(StockPositionModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (StockPositionSSEService) objIsEnabledMessage;
        }
        throw null;
    }
}
