package br.com.xpinc.preferencecenter.categories.di;

import br.com.xpinc.preferencecenter.categories.data.PreferenceCenterCategoriesService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterCategoriesModule_ProvideServiceFactory implements Factory<PreferenceCenterCategoriesService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PreferenceCenterCategoriesModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private PreferenceCenterCategoriesService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesService preferenceCenterCategoriesServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return preferenceCenterCategoriesServiceIsEnabledMessageCompanion;
    }

    public static PreferenceCenterCategoriesModule_ProvideServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        PreferenceCenterCategoriesModule_ProvideServiceFactory preferenceCenterCategoriesModule_ProvideServiceFactory = new PreferenceCenterCategoriesModule_ProvideServiceFactory(provider);
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterCategoriesModule_ProvideServiceFactory;
    }

    private static PreferenceCenterCategoriesService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesService preferenceCenterCategoriesService = (PreferenceCenterCategoriesService) Preconditions.IsEnabledMessage(PreferenceCenterCategoriesModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return preferenceCenterCategoriesService;
    }
}
