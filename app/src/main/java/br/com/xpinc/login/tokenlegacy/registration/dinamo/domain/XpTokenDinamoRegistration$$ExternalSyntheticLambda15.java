package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda15 implements Function {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.FlutterError;
        if (i3 == 0) {
            return XpTokenDinamoRegistration.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        }
        XpTokenDinamoRegistration.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        throw null;
    }
}
