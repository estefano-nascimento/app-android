package br.com.xpinc.stock.trading.newturbotrade.di;

import br.com.xpinc.stock.trading.newturbotrade.data.service.StockTurboTradingService;
import br.com.xpinc.stock.trading.newturbotrade.di.StockTurboTradingModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTurboTradingModule_Companion_ProvidesServiceFactory implements Factory<StockTurboTradingService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessage;
    private final StockTurboTradingModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTurboTradingService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTurboTradingService ColorUtilsCompanion(StockTurboTradingModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingService stockTurboTradingService = (StockTurboTradingService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockTurboTradingService;
    }
}
