package br.com.xpinc.stock.searchasset.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchAssetRepositoryImpl_Factory implements Factory<SearchAssetRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<SearchAssetService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetRepositoryImpl searchAssetRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return searchAssetRepositoryImplColorUtilsCompanion;
        }
        throw null;
    }

    private SearchAssetRepositoryImpl_Factory(Provider<SearchAssetService> provider) {
        this.ColorUtils = provider;
    }

    private SearchAssetRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        SearchAssetRepositoryImpl searchAssetRepositoryImpl = new SearchAssetRepositoryImpl(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return searchAssetRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SearchAssetRepositoryImpl_Factory FlutterError(Provider<SearchAssetService> provider) {
        int i = 2 % 2;
        SearchAssetRepositoryImpl_Factory searchAssetRepositoryImpl_Factory = new SearchAssetRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 20 / 0;
        }
        return searchAssetRepositoryImpl_Factory;
    }
}
