package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda23 implements Function {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultColorUtils = DinamoRegistrationInteractorImpl.ColorUtils(this.ColorUtils, obj);
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return apiResultColorUtils;
    }
}
