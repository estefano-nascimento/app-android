package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda1 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultColorUtilsCompanion = DinamoRegistrationInteractorImpl.ColorUtilsCompanion((Response) obj);
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return apiResultColorUtilsCompanion;
    }
}
