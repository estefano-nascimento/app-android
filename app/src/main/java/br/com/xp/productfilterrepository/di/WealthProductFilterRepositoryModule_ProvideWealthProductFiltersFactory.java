package br.com.xp.productfilterrepository.di;

import br.com.xp.productfilterrepository.data.WealthProductFiltersService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class WealthProductFilterRepositoryModule_ProvideWealthProductFiltersFactory implements Factory<WealthProductFiltersService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private WealthProductFiltersService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.ColorUtils.get());
        }
        int i3 = 20 / 0;
        return IsEnabledMessageCompanion(this.ColorUtils.get());
    }

    private static WealthProductFiltersService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WealthProductFiltersService wealthProductFiltersService = (WealthProductFiltersService) Preconditions.IsEnabledMessage(WealthProductFilterRepositoryModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return wealthProductFiltersService;
        }
        throw null;
    }
}
