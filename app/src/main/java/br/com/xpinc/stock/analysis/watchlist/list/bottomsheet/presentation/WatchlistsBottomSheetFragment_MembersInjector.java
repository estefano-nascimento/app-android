package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation;

import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistsBottomSheetFragment_MembersInjector implements MembersInjector<WatchlistsBottomSheetFragment> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static void IsEnabledMessage(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment, DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        watchlistsBottomSheetFragment.factory = daggerViewModelFactory;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
