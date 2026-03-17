package br.com.xp.productfilterrepository.di;

import br.com.xp.productfilterrepository.data.WealthProductFiltersService;
import br.com.xp.productfilterrepository.di.WealthProductFilterRepositoryModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class WealthProductFilterRepositoryModule_Companion_ProvideWealthProductFiltersFactory implements Factory<WealthProductFiltersService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessage;
    private final WealthProductFilterRepositoryModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WealthProductFiltersService wealthProductFiltersServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return wealthProductFiltersServiceColorUtilsCompanion;
    }

    private WealthProductFiltersService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WealthProductFiltersService wealthProductFiltersServiceFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return wealthProductFiltersServiceFlutterError;
    }

    private static WealthProductFiltersService FlutterError(WealthProductFilterRepositoryModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WealthProductFiltersService wealthProductFiltersService = (WealthProductFiltersService) objIsEnabledMessage;
        int i4 = ColorUtils + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return wealthProductFiltersService;
    }
}
