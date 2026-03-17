package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda15 implements Function {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultIsEnabledMessage = DinamoRegistrationInteractorImpl.IsEnabledMessage(this.FlutterError, obj);
        int i4 = ColorUtilsCompanion + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return apiResultIsEnabledMessage;
    }
}
