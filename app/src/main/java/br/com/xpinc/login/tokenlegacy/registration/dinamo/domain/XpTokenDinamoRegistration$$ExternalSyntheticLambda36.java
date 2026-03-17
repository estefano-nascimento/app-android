package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import io.reactivex.SingleSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda36 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ XpTokenDinamoRegistration IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpTokenDinamoRegistration xpTokenDinamoRegistration = this.IsEnabledMessage;
        if (i3 != 0) {
            return XpTokenDinamoRegistration.FlutterError(xpTokenDinamoRegistration, this.ColorUtils, (ApiResult) obj);
        }
        SingleSource singleSourceFlutterError = XpTokenDinamoRegistration.FlutterError(xpTokenDinamoRegistration, this.ColorUtils, (ApiResult) obj);
        int i4 = 89 / 0;
        return singleSourceFlutterError;
    }
}
