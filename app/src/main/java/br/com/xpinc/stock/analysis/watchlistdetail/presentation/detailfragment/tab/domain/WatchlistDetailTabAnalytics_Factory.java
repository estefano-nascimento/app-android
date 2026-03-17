package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailTabAnalytics_Factory implements Factory<WatchlistDetailTabAnalytics> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Analytics> ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailTabAnalytics watchlistDetailTabAnalyticsColorUtils = ColorUtils();
        int i4 = FlutterError + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistDetailTabAnalyticsColorUtils;
        }
        throw null;
    }

    private WatchlistDetailTabAnalytics_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private WatchlistDetailTabAnalytics ColorUtils() {
        int i = 2 % 2;
        WatchlistDetailTabAnalytics watchlistDetailTabAnalytics = new WatchlistDetailTabAnalytics(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 58 / 0;
        }
        return watchlistDetailTabAnalytics;
    }

    public static WatchlistDetailTabAnalytics_Factory FlutterError(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        WatchlistDetailTabAnalytics_Factory watchlistDetailTabAnalytics_Factory = new WatchlistDetailTabAnalytics_Factory(provider, provider2);
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return watchlistDetailTabAnalytics_Factory;
        }
        throw null;
    }
}
