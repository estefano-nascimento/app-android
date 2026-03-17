package br.com.xpinc.stock.trading.newturbotrade.di;

import br.com.xpinc.stock.trading.newturbotrade.data.service.StockTurboTradingService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingModule_ProvidesServiceFactory implements Factory<StockTurboTradingService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTurboTradingService stockTurboTradingServiceIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessage + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return stockTurboTradingServiceIsEnabledMessage;
    }

    private StockTurboTradingModule_ProvidesServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockTurboTradingService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingService stockTurboTradingServiceColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTurboTradingServiceColorUtilsCompanion;
    }

    public static StockTurboTradingModule_ProvidesServiceFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockTurboTradingModule_ProvidesServiceFactory stockTurboTradingModule_ProvidesServiceFactory = new StockTurboTradingModule_ProvidesServiceFactory(provider);
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTurboTradingModule_ProvidesServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTurboTradingService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(StockTurboTradingModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (StockTurboTradingService) objIsEnabledMessage;
        }
        throw null;
    }
}
