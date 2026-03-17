package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda22 implements Function1 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ DinamoRegistrationInteractorImpl IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultFlutterError = DinamoRegistrationInteractorImpl.FlutterError(this.IsEnabledMessage, (Response) obj);
        int i4 = ColorUtils + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return apiResultFlutterError;
    }
}
