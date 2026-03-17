package br.com.xpinc.stock.analysis.watchlist.ordination.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistOrdinationAnalyticsImpl_Factory implements Factory<WatchlistOrdinationAnalyticsImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Analytics> ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        WatchlistOrdinationAnalyticsImpl watchlistOrdinationAnalyticsImplIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            watchlistOrdinationAnalyticsImplIsEnabledMessage = IsEnabledMessage();
            int i3 = 80 / 0;
        } else {
            watchlistOrdinationAnalyticsImplIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = FlutterError + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return watchlistOrdinationAnalyticsImplIsEnabledMessage;
    }

    private WatchlistOrdinationAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private WatchlistOrdinationAnalyticsImpl IsEnabledMessage() {
        int i = 2 % 2;
        WatchlistOrdinationAnalyticsImpl watchlistOrdinationAnalyticsImpl = new WatchlistOrdinationAnalyticsImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 74 / 0;
        }
        return watchlistOrdinationAnalyticsImpl;
    }

    public static WatchlistOrdinationAnalyticsImpl_Factory IsEnabledMessageCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        WatchlistOrdinationAnalyticsImpl_Factory watchlistOrdinationAnalyticsImpl_Factory = new WatchlistOrdinationAnalyticsImpl_Factory(provider, provider2);
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return watchlistOrdinationAnalyticsImpl_Factory;
    }
}
