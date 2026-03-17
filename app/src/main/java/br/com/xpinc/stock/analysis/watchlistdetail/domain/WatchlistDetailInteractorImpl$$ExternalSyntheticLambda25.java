package br.com.xpinc.stock.analysis.watchlistdetail.domain;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WatchlistDetailInteractorImpl$$ExternalSyntheticLambda25 implements Function {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = WatchlistDetailInteractorImpl.ColorUtils(this.IsEnabledMessage, obj);
        int i4 = FlutterError + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtils;
    }
}
