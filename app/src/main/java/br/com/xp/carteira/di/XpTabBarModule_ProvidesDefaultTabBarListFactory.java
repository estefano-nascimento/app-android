package br.com.xp.carteira.di;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class XpTabBarModule_ProvidesDefaultTabBarListFactory implements Factory<TabBarList> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Resources> ColorUtils;
    private final Provider<SelectedFlavor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        return tabBarListColorUtils;
    }

    private XpTabBarModule_ProvidesDefaultTabBarListFactory(Provider<Resources> provider, Provider<SelectedFlavor> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private TabBarList ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return tabBarListColorUtilsCompanion;
    }

    public static XpTabBarModule_ProvidesDefaultTabBarListFactory IsEnabledMessage(Provider<Resources> provider, Provider<SelectedFlavor> provider2) {
        int i = 2 % 2;
        XpTabBarModule_ProvidesDefaultTabBarListFactory xpTabBarModule_ProvidesDefaultTabBarListFactory = new XpTabBarModule_ProvidesDefaultTabBarListFactory(provider, provider2);
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return xpTabBarModule_ProvidesDefaultTabBarListFactory;
    }

    private static TabBarList ColorUtilsCompanion(Resources resources, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(XpTabBarModule.ColorUtils(resources, selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (TabBarList) objIsEnabledMessage;
        }
        int i4 = 76 / 0;
        return (TabBarList) objIsEnabledMessage;
    }
}
