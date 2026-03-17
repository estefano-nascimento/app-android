package br.com.xpinc.preferencecenter.categories.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterCategoriesRepositoryImpl_Factory implements Factory<PreferenceCenterCategoriesRepositoryImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PreferenceCenterCategoriesService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesRepositoryImpl preferenceCenterCategoriesRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return preferenceCenterCategoriesRepositoryImplIsEnabledMessageCompanion;
    }

    private PreferenceCenterCategoriesRepositoryImpl_Factory(Provider<PreferenceCenterCategoriesService> provider) {
        this.ColorUtils = provider;
    }

    private PreferenceCenterCategoriesRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PreferenceCenterCategoriesRepositoryImpl preferenceCenterCategoriesRepositoryImpl = new PreferenceCenterCategoriesRepositoryImpl(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterCategoriesRepositoryImpl;
    }

    public static PreferenceCenterCategoriesRepositoryImpl_Factory IsEnabledMessageCompanion(Provider<PreferenceCenterCategoriesService> provider) {
        int i = 2 % 2;
        PreferenceCenterCategoriesRepositoryImpl_Factory preferenceCenterCategoriesRepositoryImpl_Factory = new PreferenceCenterCategoriesRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return preferenceCenterCategoriesRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
