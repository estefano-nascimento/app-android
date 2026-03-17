package br.com.xpinc.stock.searchasset.domain;

import br.com.xpinc.stock.searchasset.data.SearchAssetRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchAssetInteractorImpl_Factory implements Factory<SearchAssetInteractorImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<SearchAssetRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetInteractorImpl searchAssetInteractorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return searchAssetInteractorImplIsEnabledMessageCompanion;
    }

    private SearchAssetInteractorImpl_Factory(Provider<SearchAssetRepository> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private SearchAssetInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SearchAssetInteractorImpl searchAssetInteractorImpl = new SearchAssetInteractorImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return searchAssetInteractorImpl;
        }
        throw null;
    }

    public static SearchAssetInteractorImpl_Factory ColorUtilsCompanion(Provider<SearchAssetRepository> provider) {
        int i = 2 % 2;
        SearchAssetInteractorImpl_Factory searchAssetInteractorImpl_Factory = new SearchAssetInteractorImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return searchAssetInteractorImpl_Factory;
    }
}
