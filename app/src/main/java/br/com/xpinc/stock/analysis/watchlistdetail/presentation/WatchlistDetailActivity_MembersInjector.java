package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionView;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailActivity_MembersInjector implements MembersInjector<WatchlistDetailActivity> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static void IsEnabledMessage(WatchlistDetailActivity watchlistDetailActivity, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        watchlistDetailActivity.quoteName = str;
        int i4 = FlutterError + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void ColorUtils(WatchlistDetailActivity watchlistDetailActivity, LoadingSelectionView loadingSelectionView) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        watchlistDetailActivity.loadingSelectionView = loadingSelectionView;
        int i4 = IsEnabledMessageCompanion + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
