package br.com.xp.carteira.di;

import android.content.res.Resources;
import br.com.xp.carteira.di.XpTabBarModule;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class XpTabBarModule_Companion_ProvidesDefaultTabBarListFactory implements Factory<TabBarList> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<SelectedFlavor> ColorUtils;
    private final Provider<Resources> FlutterError;
    private final XpTabBarModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return tabBarListFlutterError;
        }
        throw null;
    }

    private TabBarList FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarListIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get(), this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return tabBarListIsEnabledMessage;
    }

    private static TabBarList IsEnabledMessage(XpTabBarModule.Companion companion, Resources resources, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TabBarList tabBarList = (TabBarList) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(resources, selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return tabBarList;
        }
        throw null;
    }
}
