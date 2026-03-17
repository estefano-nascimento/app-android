package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistRedirectActivity_Factory implements Factory<WatchlistRedirectActivity> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RemoteConfigRepository> ColorUtils;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private WatchlistRedirectActivity IsEnabledMessageCompanion() {
        int i = 2 % 2;
        WatchlistRedirectActivity watchlistRedirectActivity = new WatchlistRedirectActivity();
        DaggerAppCompatActivity_MembersInjector.FlutterError(watchlistRedirectActivity, this.IsEnabledMessage.get());
        WatchlistRedirectActivity_MembersInjector.IsEnabledMessageCompanion(watchlistRedirectActivity, this.ColorUtils.get());
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistRedirectActivity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
