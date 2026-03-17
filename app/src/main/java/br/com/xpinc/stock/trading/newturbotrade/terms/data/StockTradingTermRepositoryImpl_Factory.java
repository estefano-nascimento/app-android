package br.com.xpinc.stock.trading.newturbotrade.terms.data;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import java.util.Date;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingTermRepositoryImpl_Factory implements Factory<StockTradingTermRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IFirestore> ColorUtils;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<Date> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermRepositoryImpl stockTradingTermRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermRepositoryImplIsEnabledMessage;
    }

    private StockTradingTermRepositoryImpl_Factory(Provider<IFirestore> provider, Provider<CustomerCache> provider2, Provider<Date> provider3) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
    }

    private StockTradingTermRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingTermRepositoryImpl stockTradingTermRepositoryImpl = new StockTradingTermRepositoryImpl(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingTermRepositoryImpl;
        }
        throw null;
    }

    public static StockTradingTermRepositoryImpl_Factory ColorUtilsCompanion(Provider<IFirestore> provider, Provider<CustomerCache> provider2, Provider<Date> provider3) {
        int i = 2 % 2;
        StockTradingTermRepositoryImpl_Factory stockTradingTermRepositoryImpl_Factory = new StockTradingTermRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingTermRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
