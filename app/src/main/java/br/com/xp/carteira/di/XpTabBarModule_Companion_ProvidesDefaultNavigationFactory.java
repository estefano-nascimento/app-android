package br.com.xp.carteira.di;

import br.com.xp.carteira.di.XpTabBarModule;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.widgets.tabbar.domain.model.TabBarNavigation;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class XpTabBarModule_Companion_ProvidesDefaultNavigationFactory implements Factory<List<TabBarNavigation>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final XpTabBarModule.Companion ColorUtils;
    private final Provider<RemoteConfig> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<TabBarNavigation> listIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return listIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private List<TabBarNavigation> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<TabBarNavigation> listColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return listColorUtilsCompanion;
        }
        throw null;
    }

    private static List<TabBarNavigation> ColorUtilsCompanion(XpTabBarModule.Companion companion, RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<TabBarNavigation> list = (List) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(remoteConfig), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
