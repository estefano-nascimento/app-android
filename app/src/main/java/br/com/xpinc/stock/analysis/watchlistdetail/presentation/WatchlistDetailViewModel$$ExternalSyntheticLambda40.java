package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import br.com.xp.repository.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WatchlistDetailViewModel$$ExternalSyntheticLambda40 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ WatchlistDetailViewModel ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {this.ColorUtils, (Boolean) obj};
        Unit unit = (Unit) WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -599959325, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 599959346);
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
