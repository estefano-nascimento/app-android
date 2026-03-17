package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailModule_ProvidesQuoteNameFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<WatchlistDetailActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private WatchlistDetailModule_ProvidesQuoteNameFactory(Provider<WatchlistDetailActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.IsEnabledMessageCompanion.get());
        }
        int i3 = 52 / 0;
        return FlutterError(this.IsEnabledMessageCompanion.get());
    }

    public static WatchlistDetailModule_ProvidesQuoteNameFactory IsEnabledMessageCompanion(Provider<WatchlistDetailActivity> provider) {
        int i = 2 % 2;
        WatchlistDetailModule_ProvidesQuoteNameFactory watchlistDetailModule_ProvidesQuoteNameFactory = new WatchlistDetailModule_ProvidesQuoteNameFactory(provider);
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailModule_ProvidesQuoteNameFactory;
    }

    public static String FlutterError(WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(WatchlistDetailModule.ColorUtils(watchlistDetailActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
