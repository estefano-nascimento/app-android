package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistRedirectActivity_MembersInjector implements MembersInjector<WatchlistRedirectActivity> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static void IsEnabledMessageCompanion(WatchlistRedirectActivity watchlistRedirectActivity, RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        watchlistRedirectActivity.remoteConfigRepository = remoteConfigRepository;
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
    }
}
