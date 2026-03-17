package br.com.xpinc.widgets.tabbar.di;

import br.com.xpinc.widgets.tabbar.data.remote.TabBarService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class TabBarFragmentModule_ProvideServiceFactory implements Factory<TabBarService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBarService tabBarServiceColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return tabBarServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TabBarFragmentModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private TabBarService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtils.get());
        }
        ColorUtilsCompanion(this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TabBarFragmentModule_ProvideServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        TabBarFragmentModule_ProvideServiceFactory tabBarFragmentModule_ProvideServiceFactory = new TabBarFragmentModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return tabBarFragmentModule_ProvideServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static TabBarService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(TabBarFragmentModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TabBarService tabBarService = (TabBarService) objIsEnabledMessage;
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
        return tabBarService;
    }
}
