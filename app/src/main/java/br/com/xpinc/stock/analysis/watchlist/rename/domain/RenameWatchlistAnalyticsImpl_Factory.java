package br.com.xpinc.stock.analysis.watchlist.rename.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RenameWatchlistAnalyticsImpl_Factory implements Factory<RenameWatchlistAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<XpIncBrandsRepository> FlutterError;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RenameWatchlistAnalyticsImpl renameWatchlistAnalyticsImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return renameWatchlistAnalyticsImplColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RenameWatchlistAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
    }

    private RenameWatchlistAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        RenameWatchlistAnalyticsImpl renameWatchlistAnalyticsImpl = new RenameWatchlistAnalyticsImpl(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return renameWatchlistAnalyticsImpl;
    }

    public static RenameWatchlistAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        RenameWatchlistAnalyticsImpl_Factory renameWatchlistAnalyticsImpl_Factory = new RenameWatchlistAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return renameWatchlistAnalyticsImpl_Factory;
    }
}
