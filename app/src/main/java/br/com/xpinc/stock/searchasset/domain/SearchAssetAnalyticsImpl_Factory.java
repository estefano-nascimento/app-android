package br.com.xpinc.stock.searchasset.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchAssetAnalyticsImpl_Factory implements Factory<SearchAssetAnalyticsImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> ColorUtils;
    private final Provider<XpIncBrandsRepository> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SearchAssetAnalyticsImpl searchAssetAnalyticsImplColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return searchAssetAnalyticsImplColorUtils;
    }

    private SearchAssetAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private SearchAssetAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        SearchAssetAnalyticsImpl searchAssetAnalyticsImpl = new SearchAssetAnalyticsImpl(this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return searchAssetAnalyticsImpl;
    }

    public static SearchAssetAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        SearchAssetAnalyticsImpl_Factory searchAssetAnalyticsImpl_Factory = new SearchAssetAnalyticsImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return searchAssetAnalyticsImpl_Factory;
    }
}
