package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class WatchlistViewModel$$ExternalSyntheticLambda54 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public static int FlutterError;
    public static int IsEnabledMessage;
    public final /* synthetic */ WatchlistViewModel IsEnabledMessageCompanion;

    public static int ColorUtilsCompanion() {
        int i = FlutterError;
        int i2 = i % 8720836;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigationHidden;
        IsEnabledMessage = i3;
        return i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatchlistViewModel watchlistViewModel = this.IsEnabledMessageCompanion;
        Throwable th = (Throwable) obj;
        if (i3 != 0) {
            return WatchlistViewModel.ToggleMessageCompanion(watchlistViewModel, th);
        }
        WatchlistViewModel.ToggleMessageCompanion(watchlistViewModel, th);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public /* synthetic */ WatchlistViewModel$$ExternalSyntheticLambda54(WatchlistViewModel watchlistViewModel) {
        this.IsEnabledMessageCompanion = watchlistViewModel;
    }
}
