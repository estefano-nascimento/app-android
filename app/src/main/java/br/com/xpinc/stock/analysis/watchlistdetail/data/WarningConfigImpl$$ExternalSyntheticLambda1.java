package br.com.xpinc.stock.analysis.watchlistdetail.data;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WarningConfigImpl$$ExternalSyntheticLambda1 implements Callable {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ WarningConfigImpl IsEnabledMessage;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessage = WarningConfigImpl.IsEnabledMessage(this.IsEnabledMessage);
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return numIsEnabledMessage;
    }
}
