package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.stock.analysis.watchlistdetail.di.WatchlistDetailModule;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistDetailModule_Companion_ProvidesQuoteNameFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<WatchlistDetailActivity> ColorUtilsCompanion;
    private final WatchlistDetailModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private static String IsEnabledMessage(WatchlistDetailModule.Companion companion, WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(watchlistDetailActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
