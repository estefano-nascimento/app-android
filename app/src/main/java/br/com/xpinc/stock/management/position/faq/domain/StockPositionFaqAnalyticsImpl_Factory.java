package br.com.xpinc.stock.management.position.faq.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionFaqAnalyticsImpl_Factory implements Factory<StockPositionFaqAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Analytics> FlutterError;
    private final Provider<XpIncBrandsRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockPositionFaqAnalyticsImpl stockPositionFaqAnalyticsImplColorUtils = ColorUtils();
        int i4 = ColorUtils + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionFaqAnalyticsImplColorUtils;
    }

    private StockPositionFaqAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        StockPositionFaqAnalyticsImpl stockPositionFaqAnalyticsImpl = new StockPositionFaqAnalyticsImpl(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionFaqAnalyticsImpl;
    }
}
