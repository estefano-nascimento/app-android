package br.com.xp.carteira.di;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.widgets.tabbar.domain.model.TabBarNavigation;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class XpTabBarModule_ProvidesDefaultNavigationFactory implements Factory<List<TabBarNavigation>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RemoteConfig> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private XpTabBarModule_ProvidesDefaultNavigationFactory(Provider<RemoteConfig> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private List<TabBarNavigation> ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<TabBarNavigation> listFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return listFlutterError;
        }
        throw null;
    }

    public static XpTabBarModule_ProvidesDefaultNavigationFactory IsEnabledMessageCompanion(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        XpTabBarModule_ProvidesDefaultNavigationFactory xpTabBarModule_ProvidesDefaultNavigationFactory = new XpTabBarModule_ProvidesDefaultNavigationFactory(provider);
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return xpTabBarModule_ProvidesDefaultNavigationFactory;
    }

    private static List<TabBarNavigation> FlutterError(RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<TabBarNavigation> list = (List) Preconditions.IsEnabledMessage(XpTabBarModule.IsEnabledMessage(remoteConfig), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
