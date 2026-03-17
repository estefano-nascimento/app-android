package br.com.xpinc.stock.management.position.presentation.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionFaqDetailAnalyticsImpl_Factory implements Factory<StockPositionFaqDetailAnalyticsImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IAnalyticsCache> ColorUtils;
    private final Provider<Analytics> FlutterError;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockPositionFaqDetailAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        StockPositionFaqDetailAnalyticsImpl stockPositionFaqDetailAnalyticsImpl = new StockPositionFaqDetailAnalyticsImpl(this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionFaqDetailAnalyticsImpl;
    }
}
