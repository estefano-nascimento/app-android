package br.com.xpinc.stock.searchasset.di;

import br.com.xpinc.stock.searchasset.data.SearchAssetService;
import br.com.xpinc.stock.searchasset.di.SearchAssetModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class SearchAssetModule_Companion_ProvideServiceFactory implements Factory<SearchAssetService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final SearchAssetModule.Companion ColorUtils;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetService searchAssetServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return searchAssetServiceIsEnabledMessageCompanion;
    }

    private SearchAssetService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetService searchAssetServiceColorUtils = ColorUtils(this.ColorUtils, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return searchAssetServiceColorUtils;
    }

    private static SearchAssetService ColorUtils(SearchAssetModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetService searchAssetService = (SearchAssetService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return searchAssetService;
        }
        throw null;
    }
}
