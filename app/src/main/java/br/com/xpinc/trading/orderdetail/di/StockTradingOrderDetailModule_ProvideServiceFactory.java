package br.com.xpinc.trading.orderdetail.di;

import br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailModule_ProvideServiceFactory implements Factory<StockTradingOrderDetailService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailService stockTradingOrderDetailServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderDetailServiceIsEnabledMessage;
    }

    private StockTradingOrderDetailModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockTradingOrderDetailService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(this.ColorUtilsCompanion.get());
            obj.hashCode();
            throw null;
        }
        StockTradingOrderDetailService stockTradingOrderDetailServiceFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return stockTradingOrderDetailServiceFlutterError;
        }
        throw null;
    }

    public static StockTradingOrderDetailModule_ProvideServiceFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockTradingOrderDetailModule_ProvideServiceFactory stockTradingOrderDetailModule_ProvideServiceFactory = new StockTradingOrderDetailModule_ProvideServiceFactory(provider);
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderDetailModule_ProvideServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingOrderDetailService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        StockTradingOrderDetailService stockTradingOrderDetailService = (StockTradingOrderDetailService) Preconditions.IsEnabledMessage(StockTradingOrderDetailModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderDetailService;
        }
        obj.hashCode();
        throw null;
    }
}
