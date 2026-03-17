package br.com.xpinc.widgets.tabbar.di;

import br.com.xpinc.widgets.tabbar.data.remote.TabBarService;
import br.com.xpinc.widgets.tabbar.di.TabBarFragmentModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TabBarFragmentModule_Companion_ProvideServiceFactory implements Factory<TabBarService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final TabBarFragmentModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        TabBarService tabBarServiceIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 25;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
        return tabBarServiceIsEnabledMessage;
    }

    private TabBarService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TabBarService tabBarServiceColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return tabBarServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static TabBarService ColorUtils(TabBarFragmentModule.Companion companion, Retrofit retrofit) {
        TabBarService tabBarService;
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            tabBarService = (TabBarService) objIsEnabledMessage;
            int i4 = 53 / 0;
        } else {
            tabBarService = (TabBarService) objIsEnabledMessage;
        }
        int i5 = ColorUtilsCompanion + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return tabBarService;
    }
}
