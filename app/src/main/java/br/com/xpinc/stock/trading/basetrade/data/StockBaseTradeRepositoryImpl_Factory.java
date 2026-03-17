package br.com.xpinc.stock.trading.basetrade.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeRepositoryImpl_Factory implements Factory<StockBaseTradeRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SharedPreferences> ColorUtilsCompanion;
    private final Provider<CustomerCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockBaseTradeRepositoryImpl stockBaseTradeRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockBaseTradeRepositoryImplColorUtilsCompanion;
    }

    private StockBaseTradeRepositoryImpl_Factory(Provider<SharedPreferences> provider, Provider<CustomerCache> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private StockBaseTradeRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockBaseTradeRepositoryImpl stockBaseTradeRepositoryImpl = new StockBaseTradeRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockBaseTradeRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockBaseTradeRepositoryImpl_Factory IsEnabledMessage(Provider<SharedPreferences> provider, Provider<CustomerCache> provider2) {
        int i = 2 % 2;
        StockBaseTradeRepositoryImpl_Factory stockBaseTradeRepositoryImpl_Factory = new StockBaseTradeRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockBaseTradeRepositoryImpl_Factory;
    }
}
