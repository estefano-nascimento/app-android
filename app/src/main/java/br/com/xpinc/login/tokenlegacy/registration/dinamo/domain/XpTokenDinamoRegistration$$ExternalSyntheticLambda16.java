package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import com.qualtrics.digital.SamplingUtil;
import io.reactivex.SingleSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda16 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ XpTokenDinamoRegistration ColorUtils;
    public final /* synthetic */ String ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) XpTokenDinamoRegistration.FlutterError(-1184312624, new Object[]{this.ColorUtilsCompanion, this.ColorUtils, (ApiResult) obj}, 1184312631, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        int i4 = FlutterError + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }
}
