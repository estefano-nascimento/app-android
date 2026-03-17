package br.com.xpinc.mobile.commons.session.balanceprovider;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class BalanceProvider$$ExternalSyntheticLambda10 implements Function {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double dColorUtilsCompanion = BalanceProvider.ColorUtilsCompanion(this.ColorUtilsCompanion, obj);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return dColorUtilsCompanion;
    }
}
