package br.com.xpinc.trading.orderdetail.data;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailRepositoryImpl_Factory implements Factory<StockTradingOrderDetailRepositoryImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockTradingOrderDetailService> ColorUtilsCompanion;
    private final Provider<CrashReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        StockTradingOrderDetailRepositoryImpl stockTradingOrderDetailRepositoryImplColorUtils = ColorUtils();
        int i3 = ColorUtils + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingOrderDetailRepositoryImplColorUtils;
    }

    private StockTradingOrderDetailRepositoryImpl_Factory(Provider<StockTradingOrderDetailService> provider, Provider<CrashReporter> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private StockTradingOrderDetailRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        StockTradingOrderDetailRepositoryImpl stockTradingOrderDetailRepositoryImpl = new StockTradingOrderDetailRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailRepositoryImpl;
    }

    public static StockTradingOrderDetailRepositoryImpl_Factory IsEnabledMessage(Provider<StockTradingOrderDetailService> provider, Provider<CrashReporter> provider2) {
        int i = 2 % 2;
        StockTradingOrderDetailRepositoryImpl_Factory stockTradingOrderDetailRepositoryImpl_Factory = new StockTradingOrderDetailRepositoryImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailRepositoryImpl_Factory;
    }
}
