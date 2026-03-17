package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import com.qualtrics.digital.SamplingUtil;
import io.reactivex.SingleSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda9 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) XpTokenDinamoRegistration.FlutterError(-1114398453, new Object[]{(ApiResult) obj}, 1114398457, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }
}
