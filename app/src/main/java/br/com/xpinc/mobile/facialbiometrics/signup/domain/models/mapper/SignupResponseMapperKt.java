package br.com.xpinc.mobile.facialbiometrics.signup.domain.models.mapper;

import br.com.xpinc.mobile.facialbiometrics.signup.data.models.response.SignupResponse;
import br.com.xpinc.mobile.facialbiometrics.signup.domain.models.SignupResponseVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/response/SignupResponse;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/models/SignupResponseVO;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/response/SignupResponse;)Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/models/SignupResponseVO;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SignupResponseMapperKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static final SignupResponseVO IsEnabledMessage(SignupResponse signupResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signupResponse, "");
        SignupResponseVO signupResponseVO = new SignupResponseVO(signupResponse.getSuccess(), signupResponse.getScanResultBlob(), signupResponse.getWasProcessed());
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return signupResponseVO;
    }
}
