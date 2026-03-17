package br.com.xpinc.stock.management.position.positiontab.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionAnalyticsImpl_Factory implements Factory<StockPositionAnalyticsImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<XpIncBrandsRepository> ColorUtilsCompanion;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockPositionAnalyticsImpl stockPositionAnalyticsImplColorUtils = ColorUtils();
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return stockPositionAnalyticsImplColorUtils;
    }

    private StockPositionAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private StockPositionAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        StockPositionAnalyticsImpl stockPositionAnalyticsImpl = new StockPositionAnalyticsImpl(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 37 / 0;
        }
        return stockPositionAnalyticsImpl;
    }

    public static StockPositionAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        StockPositionAnalyticsImpl_Factory stockPositionAnalyticsImpl_Factory = new StockPositionAnalyticsImpl_Factory(provider, provider2);
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
        return stockPositionAnalyticsImpl_Factory;
    }
}
