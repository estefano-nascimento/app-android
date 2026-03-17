package br.com.xpinc.stock.management.position.ordertable.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionOrderTableAnalyticsImpl_Factory implements Factory<StockPositionOrderTableAnalyticsImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockPositionOrderTableAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private StockPositionOrderTableAnalyticsImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockPositionOrderTableAnalyticsImpl stockPositionOrderTableAnalyticsImpl = new StockPositionOrderTableAnalyticsImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionOrderTableAnalyticsImpl;
    }

    public static StockPositionOrderTableAnalyticsImpl_Factory ColorUtils(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        StockPositionOrderTableAnalyticsImpl_Factory stockPositionOrderTableAnalyticsImpl_Factory = new StockPositionOrderTableAnalyticsImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockPositionOrderTableAnalyticsImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
