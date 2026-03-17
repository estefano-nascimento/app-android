package br.com.xpinc.stock.trading.externalorder.di;

import br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingExternalOrderDataModule_ProvideServiceFactory implements Factory<StockTradingExternalOrderService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderService stockTradingExternalOrderServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingExternalOrderServiceColorUtils;
    }

    private StockTradingExternalOrderDataModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private StockTradingExternalOrderService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.IsEnabledMessage.get());
        }
        ColorUtils(this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingExternalOrderDataModule_ProvideServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockTradingExternalOrderDataModule_ProvideServiceFactory stockTradingExternalOrderDataModule_ProvideServiceFactory = new StockTradingExternalOrderDataModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingExternalOrderDataModule_ProvideServiceFactory;
    }

    private static StockTradingExternalOrderService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderService stockTradingExternalOrderService = (StockTradingExternalOrderService) Preconditions.IsEnabledMessage(StockTradingExternalOrderDataModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingExternalOrderService;
    }
}
