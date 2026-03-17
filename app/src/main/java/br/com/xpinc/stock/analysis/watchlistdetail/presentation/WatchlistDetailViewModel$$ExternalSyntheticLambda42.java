package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WatchlistDetailViewModel$$ExternalSyntheticLambda42 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ WatchlistDetailViewModel FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailViewModel watchlistDetailViewModel = this.FlutterError;
        Throwable th = (Throwable) obj;
        if (i3 != 0) {
            return WatchlistDetailViewModel.ToggleMessageCompanion(watchlistDetailViewModel, th);
        }
        Unit unitToggleMessageCompanion = WatchlistDetailViewModel.ToggleMessageCompanion(watchlistDetailViewModel, th);
        int i4 = 70 / 0;
        return unitToggleMessageCompanion;
    }
}
