package br.com.xpinc.stock.analysis.watchlistdetail.domain;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WatchlistDetailInteractorImpl$$ExternalSyntheticLambda24 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ WatchlistDetailInteractorImpl IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = WatchlistDetailInteractorImpl.IsEnabledMessage(this.IsEnabledMessage, (Integer) obj);
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }
}
