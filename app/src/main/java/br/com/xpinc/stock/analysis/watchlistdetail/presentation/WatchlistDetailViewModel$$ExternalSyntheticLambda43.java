package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WatchlistDetailViewModel$$ExternalSyntheticLambda43 implements Consumer {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailViewModel.ICustomTabsCallback(this.ColorUtilsCompanion, obj);
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
