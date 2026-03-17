package br.com.xpinc.stock.analysis.watchlist.list.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class WatchlistAnalyticsImpl_Factory implements Factory<WatchlistAnalyticsImpl> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Analytics> ColorUtilsCompanion;
    private final Provider<RemoteConfigRepository> IsEnabledMessage;
    private final Provider<XpIncBrandsRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WatchlistAnalyticsImpl watchlistAnalyticsImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return watchlistAnalyticsImplIsEnabledMessageCompanion;
    }

    private WatchlistAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2, Provider<RemoteConfigRepository> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
    }

    private WatchlistAnalyticsImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        WatchlistAnalyticsImpl watchlistAnalyticsImpl = new WatchlistAnalyticsImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlistAnalyticsImpl;
    }

    public static WatchlistAnalyticsImpl_Factory IsEnabledMessage(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2, Provider<RemoteConfigRepository> provider3) {
        int i = 2 % 2;
        WatchlistAnalyticsImpl_Factory watchlistAnalyticsImpl_Factory = new WatchlistAnalyticsImpl_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return watchlistAnalyticsImpl_Factory;
    }
}
