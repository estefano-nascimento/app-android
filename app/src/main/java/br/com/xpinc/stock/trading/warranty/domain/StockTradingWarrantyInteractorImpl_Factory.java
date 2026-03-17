package br.com.xpinc.stock.trading.warranty.domain;

import br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepository;
import br.com.xpinc.stock.trading.warranty.domain.model.Warranty;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingWarrantyInteractorImpl_Factory implements Factory<StockTradingWarrantyInteractorImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<String> ColorUtils;
    private final Provider<StockTradingWarrantyRepository> ColorUtilsCompanion;
    private final Provider<Warranty> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingWarrantyInteractorImpl stockTradingWarrantyInteractorImplIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingWarrantyInteractorImplIsEnabledMessage;
    }

    private StockTradingWarrantyInteractorImpl_Factory(Provider<Warranty> provider, Provider<StockTradingWarrantyRepository> provider2, Provider<String> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.ColorUtils = provider3;
    }

    private StockTradingWarrantyInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingWarrantyInteractorImpl stockTradingWarrantyInteractorImpl = new StockTradingWarrantyInteractorImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingWarrantyInteractorImpl;
        }
        throw null;
    }

    public static StockTradingWarrantyInteractorImpl_Factory ColorUtilsCompanion(Provider<Warranty> provider, Provider<StockTradingWarrantyRepository> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        StockTradingWarrantyInteractorImpl_Factory stockTradingWarrantyInteractorImpl_Factory = new StockTradingWarrantyInteractorImpl_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 68 / 0;
        }
        return stockTradingWarrantyInteractorImpl_Factory;
    }
}
