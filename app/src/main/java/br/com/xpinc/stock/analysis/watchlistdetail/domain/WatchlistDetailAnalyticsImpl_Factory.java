package br.com.xpinc.stock.analysis.watchlistdetail.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailAnalyticsImpl_Factory implements Factory<WatchlistDetailAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> FlutterError;
    private final Provider<IAnalyticsCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImplColorUtils = ColorUtils();
        int i4 = ColorUtils + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistDetailAnalyticsImplColorUtils;
    }

    private WatchlistDetailAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2, Provider<IAnalyticsCache> provider3) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
    }

    private WatchlistDetailAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        WatchlistDetailAnalyticsImpl watchlistDetailAnalyticsImpl = new WatchlistDetailAnalyticsImpl(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return watchlistDetailAnalyticsImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static WatchlistDetailAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2, Provider<IAnalyticsCache> provider3) {
        int i = 2 % 2;
        WatchlistDetailAnalyticsImpl_Factory watchlistDetailAnalyticsImpl_Factory = new WatchlistDetailAnalyticsImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailAnalyticsImpl_Factory;
    }
}
