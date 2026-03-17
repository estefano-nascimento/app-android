package br.com.xpinc.trading.orderdetail.di;

import br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailService;
import br.com.xpinc.trading.orderdetail.di.StockTradingOrderDetailModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingOrderDetailModule_Companion_ProvideServiceFactory implements Factory<StockTradingOrderDetailService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final StockTradingOrderDetailModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailService stockTradingOrderDetailServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderDetailServiceIsEnabledMessageCompanion;
    }

    private StockTradingOrderDetailService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingOrderDetailService FlutterError(StockTradingOrderDetailModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailService stockTradingOrderDetailService = (StockTradingOrderDetailService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderDetailService;
    }
}
