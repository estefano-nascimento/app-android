package br.com.xpinc.preferencecenter.categories.domain;

import br.com.xpinc.preferencecenter.categories.data.PreferenceCenterCategoriesRepository;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterRemoteConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterCategoriesInteractorImpl_Factory implements Factory<PreferenceCenterCategoriesInteractorImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<PreferenceCenterCategoriesRepository> FlutterError;
    private final Provider<PreferenceCenterRemoteConfigRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        PreferenceCenterCategoriesInteractorImpl preferenceCenterCategoriesInteractorImplColorUtils = ColorUtils();
        int i3 = ColorUtils + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 36 / 0;
        }
        return preferenceCenterCategoriesInteractorImplColorUtils;
    }

    private PreferenceCenterCategoriesInteractorImpl_Factory(Provider<PreferenceCenterCategoriesRepository> provider, Provider<PreferenceCenterRemoteConfigRepository> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private PreferenceCenterCategoriesInteractorImpl ColorUtils() {
        int i = 2 % 2;
        PreferenceCenterCategoriesInteractorImpl preferenceCenterCategoriesInteractorImpl = new PreferenceCenterCategoriesInteractorImpl(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterCategoriesInteractorImpl;
    }

    public static PreferenceCenterCategoriesInteractorImpl_Factory IsEnabledMessage(Provider<PreferenceCenterCategoriesRepository> provider, Provider<PreferenceCenterRemoteConfigRepository> provider2) {
        int i = 2 % 2;
        PreferenceCenterCategoriesInteractorImpl_Factory preferenceCenterCategoriesInteractorImpl_Factory = new PreferenceCenterCategoriesInteractorImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterCategoriesInteractorImpl_Factory;
    }
}
