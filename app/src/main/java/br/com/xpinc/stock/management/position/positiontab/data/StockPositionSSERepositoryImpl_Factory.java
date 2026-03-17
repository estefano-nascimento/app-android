package br.com.xpinc.stock.management.position.positiontab.data;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.commons.shared.sse.SseTokenService;
import br.com.xpinc.mobile.commons.environment.Environments;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionSSERepositoryImpl_Factory implements Factory<StockPositionSSERepositoryImpl> {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<StockPositionSSEService> ColorUtilsCompanion;
    private final Provider<SseTokenService> FlutterError;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;
    private final Provider<Environments> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockPositionSSERepositoryImpl stockPositionSSERepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 107;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return stockPositionSSERepositoryImplIsEnabledMessageCompanion;
    }

    private StockPositionSSERepositoryImpl_Factory(Provider<SseTokenService> provider, Provider<StockPositionSSEService> provider2, Provider<Environments> provider3, Provider<XpIncBrandsRepository> provider4) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.IsEnabledMessage = provider4;
    }

    private StockPositionSSERepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockPositionSSERepositoryImpl stockPositionSSERepositoryImpl = new StockPositionSSERepositoryImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 43;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPositionSSERepositoryImpl;
        }
        throw null;
    }

    public static StockPositionSSERepositoryImpl_Factory FlutterError(Provider<SseTokenService> provider, Provider<StockPositionSSEService> provider2, Provider<Environments> provider3, Provider<XpIncBrandsRepository> provider4) {
        int i = 2 % 2;
        StockPositionSSERepositoryImpl_Factory stockPositionSSERepositoryImpl_Factory = new StockPositionSSERepositoryImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtils + 125;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
        return stockPositionSSERepositoryImpl_Factory;
    }
}
