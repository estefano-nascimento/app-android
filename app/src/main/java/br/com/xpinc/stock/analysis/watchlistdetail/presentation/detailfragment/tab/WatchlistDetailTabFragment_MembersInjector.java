package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab;

import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailTabFragment_MembersInjector implements MembersInjector<WatchlistDetailTabFragment> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static void ColorUtils(WatchlistDetailTabFragment watchlistDetailTabFragment, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        watchlistDetailTabFragment.quoteName = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
