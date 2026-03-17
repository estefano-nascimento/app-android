package br.com.xpinc.widgets.tabbar.presentation;

import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes4.dex */
public final class TabBarFragment_MembersInjector implements MembersInjector<TabBarFragment> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static void IsEnabledMessage(TabBarFragment tabBarFragment, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        tabBarFragment.navigationGraphId = i;
        int i5 = ColorUtils + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static void IsEnabledMessageCompanion(TabBarFragment tabBarFragment, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        tabBarFragment.selectedFlavor = selectedFlavor;
        if (i3 != 0) {
            throw null;
        }
    }
}
