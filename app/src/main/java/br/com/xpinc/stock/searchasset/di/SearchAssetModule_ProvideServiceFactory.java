package br.com.xpinc.stock.searchasset.di;

import br.com.xpinc.stock.searchasset.data.SearchAssetService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchAssetModule_ProvideServiceFactory implements Factory<SearchAssetService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetService searchAssetServiceFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 7 / 0;
        }
        return searchAssetServiceFlutterError;
    }

    private SearchAssetModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private SearchAssetService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetService searchAssetServiceColorUtils = ColorUtils(this.FlutterError.get());
        int i4 = ColorUtils + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return searchAssetServiceColorUtils;
    }

    public static SearchAssetModule_ProvideServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        SearchAssetModule_ProvideServiceFactory searchAssetModule_ProvideServiceFactory = new SearchAssetModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return searchAssetModule_ProvideServiceFactory;
        }
        throw null;
    }

    private static SearchAssetService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetService searchAssetService = (SearchAssetService) Preconditions.IsEnabledMessage(SearchAssetModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return searchAssetService;
    }
}
