package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import io.reactivex.SingleSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda14 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ XpTokenDinamoRegistration IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SingleSource singleSourceColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            singleSourceColorUtils = XpTokenDinamoRegistration.ColorUtils(this.IsEnabledMessage, this.ColorUtils, (ApiResult) obj);
            int i3 = 97 / 0;
        } else {
            singleSourceColorUtils = XpTokenDinamoRegistration.ColorUtils(this.IsEnabledMessage, this.ColorUtils, (ApiResult) obj);
        }
        int i4 = ColorUtilsCompanion + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtils;
    }
}
