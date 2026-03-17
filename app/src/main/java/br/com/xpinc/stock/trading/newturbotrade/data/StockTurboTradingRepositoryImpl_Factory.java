package br.com.xpinc.stock.trading.newturbotrade.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.trading.newturbotrade.data.service.StockTurboTradingService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingRepositoryImpl_Factory implements Factory<StockTurboTradingRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<SharedPreferences> IsEnabledMessage;
    private final Provider<StockTurboTradingService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingRepositoryImpl stockTurboTradingRepositoryImplFlutterError = FlutterError();
        int i4 = FlutterError + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTurboTradingRepositoryImplFlutterError;
        }
        throw null;
    }

    private StockTurboTradingRepositoryImpl_Factory(Provider<SharedPreferences> provider, Provider<CustomerCache> provider2, Provider<StockTurboTradingService> provider3) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private StockTurboTradingRepositoryImpl FlutterError() {
        int i = 2 % 2;
        StockTurboTradingRepositoryImpl stockTurboTradingRepositoryImpl = new StockTurboTradingRepositoryImpl(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradingRepositoryImpl;
    }

    public static StockTurboTradingRepositoryImpl_Factory IsEnabledMessageCompanion(Provider<SharedPreferences> provider, Provider<CustomerCache> provider2, Provider<StockTurboTradingService> provider3) {
        int i = 2 % 2;
        StockTurboTradingRepositoryImpl_Factory stockTurboTradingRepositoryImpl_Factory = new StockTurboTradingRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTurboTradingRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
