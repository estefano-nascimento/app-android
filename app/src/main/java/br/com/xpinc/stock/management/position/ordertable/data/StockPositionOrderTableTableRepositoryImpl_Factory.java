package br.com.xpinc.stock.management.position.ordertable.data;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionOrderTableTableRepositoryImpl_Factory implements Factory<StockPositionOrderTableTableRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<IFirestore> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockPositionOrderTableTableRepositoryImpl stockPositionOrderTableTableRepositoryImplFlutterError = FlutterError();
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return stockPositionOrderTableTableRepositoryImplFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockPositionOrderTableTableRepositoryImpl_Factory(Provider<IFirestore> provider, Provider<CustomerCache> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private StockPositionOrderTableTableRepositoryImpl FlutterError() {
        int i = 2 % 2;
        StockPositionOrderTableTableRepositoryImpl stockPositionOrderTableTableRepositoryImpl = new StockPositionOrderTableTableRepositoryImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionOrderTableTableRepositoryImpl;
    }

    public static StockPositionOrderTableTableRepositoryImpl_Factory IsEnabledMessage(Provider<IFirestore> provider, Provider<CustomerCache> provider2) {
        int i = 2 % 2;
        StockPositionOrderTableTableRepositoryImpl_Factory stockPositionOrderTableTableRepositoryImpl_Factory = new StockPositionOrderTableTableRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionOrderTableTableRepositoryImpl_Factory;
    }
}
