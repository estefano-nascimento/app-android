package br.com.xpinc.stock.analysis.watchlist.create.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CreateWatchlistAnalyticsImpl_Factory implements Factory<CreateWatchlistAnalyticsImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;
    private final Provider<Analytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistAnalyticsImpl createWatchlistAnalyticsImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return createWatchlistAnalyticsImplColorUtilsCompanion;
    }

    private CreateWatchlistAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private CreateWatchlistAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        CreateWatchlistAnalyticsImpl createWatchlistAnalyticsImpl = new CreateWatchlistAnalyticsImpl(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return createWatchlistAnalyticsImpl;
    }

    public static CreateWatchlistAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        CreateWatchlistAnalyticsImpl_Factory createWatchlistAnalyticsImpl_Factory = new CreateWatchlistAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return createWatchlistAnalyticsImpl_Factory;
    }
}
