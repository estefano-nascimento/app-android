package br.com.xpinc.stock.trading.warranty.di;

import br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyService;
import br.com.xpinc.stock.trading.warranty.di.StockTradingWarrantyModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingWarrantyModule_Companion_ProvideWarrantyServiceFactory implements Factory<StockTradingWarrantyService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> FlutterError;
    private final StockTradingWarrantyModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingWarrantyService stockTradingWarrantyServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingWarrantyServiceIsEnabledMessage;
    }

    private StockTradingWarrantyService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError.get());
        }
        int i3 = 68 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError.get());
    }

    private static StockTradingWarrantyService ColorUtilsCompanion(StockTradingWarrantyModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingWarrantyService stockTradingWarrantyService = (StockTradingWarrantyService) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingWarrantyService;
        }
        throw null;
    }
}
