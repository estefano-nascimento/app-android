package br.com.xpinc.preferencecenter.categories.di;

import br.com.xpinc.preferencecenter.categories.data.PreferenceCenterCategoriesService;
import br.com.xpinc.preferencecenter.categories.di.PreferenceCenterCategoriesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class PreferenceCenterCategoriesModule_Companion_ProvideServiceFactory implements Factory<PreferenceCenterCategoriesService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final PreferenceCenterCategoriesModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesService preferenceCenterCategoriesServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return preferenceCenterCategoriesServiceColorUtils;
    }

    private PreferenceCenterCategoriesService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesService preferenceCenterCategoriesServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return preferenceCenterCategoriesServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PreferenceCenterCategoriesService IsEnabledMessageCompanion(PreferenceCenterCategoriesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesService preferenceCenterCategoriesService = (PreferenceCenterCategoriesService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return preferenceCenterCategoriesService;
        }
        throw null;
    }
}
