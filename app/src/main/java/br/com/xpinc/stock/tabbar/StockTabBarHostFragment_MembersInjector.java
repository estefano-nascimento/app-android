package br.com.xpinc.stock.tabbar;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTabBarHostFragment_MembersInjector implements MembersInjector<StockTabBarHostFragment> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static void ColorUtilsCompanion(StockTabBarHostFragment stockTabBarHostFragment, RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        stockTabBarHostFragment.remoteConfig = remoteConfigRepository;
        int i4 = ColorUtils + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
    }
}
