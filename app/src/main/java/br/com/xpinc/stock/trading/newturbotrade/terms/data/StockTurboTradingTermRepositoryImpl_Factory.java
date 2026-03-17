package br.com.xpinc.stock.trading.newturbotrade.terms.data;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import java.util.Date;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingTermRepositoryImpl_Factory implements Factory<StockTurboTradingTermRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<Date> FlutterError;
    private final Provider<IFirestore> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        StockTurboTradingTermRepositoryImpl stockTurboTradingTermRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return stockTurboTradingTermRepositoryImplIsEnabledMessage;
    }

    private StockTurboTradingTermRepositoryImpl_Factory(Provider<IFirestore> provider, Provider<CustomerCache> provider2, Provider<Date> provider3) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
    }

    private StockTurboTradingTermRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTurboTradingTermRepositoryImpl stockTurboTradingTermRepositoryImpl = new StockTurboTradingTermRepositoryImpl(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTurboTradingTermRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTurboTradingTermRepositoryImpl_Factory IsEnabledMessage(Provider<IFirestore> provider, Provider<CustomerCache> provider2, Provider<Date> provider3) {
        int i = 2 % 2;
        StockTurboTradingTermRepositoryImpl_Factory stockTurboTradingTermRepositoryImpl_Factory = new StockTurboTradingTermRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradingTermRepositoryImpl_Factory;
    }
}
