package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class WatchlistViewModel$$ExternalSyntheticLambda56 implements Consumer {
    private static int ColorUtilsCompanion = 1;
    public static int FlutterError;
    private static int IsEnabledMessage;
    public static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtils;

    public static int ColorUtilsCompanion() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 7089733;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        FlutterError = iFreeMemory;
        return iFreeMemory;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistViewModel.CoroutineDebuggingKt(this.ColorUtils, obj);
        int i4 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public /* synthetic */ WatchlistViewModel$$ExternalSyntheticLambda56(Function1 function1) {
        this.ColorUtils = function1;
    }
}
