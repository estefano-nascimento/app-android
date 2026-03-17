package br.com.xpinc.stock.trading.externalorder.domain;

import br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingExternalOrderInteractorImpl_Factory implements Factory<StockTradingExternalOrderInteractorImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockTradingExternalOrderRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderInteractorImpl stockTradingExternalOrderInteractorImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingExternalOrderInteractorImplIsEnabledMessage;
    }

    private StockTradingExternalOrderInteractorImpl_Factory(Provider<StockTradingExternalOrderRepository> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private StockTradingExternalOrderInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingExternalOrderInteractorImpl stockTradingExternalOrderInteractorImpl = new StockTradingExternalOrderInteractorImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingExternalOrderInteractorImpl;
    }

    public static StockTradingExternalOrderInteractorImpl_Factory IsEnabledMessage(Provider<StockTradingExternalOrderRepository> provider) {
        int i = 2 % 2;
        StockTradingExternalOrderInteractorImpl_Factory stockTradingExternalOrderInteractorImpl_Factory = new StockTradingExternalOrderInteractorImpl_Factory(provider);
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingExternalOrderInteractorImpl_Factory;
    }
}
