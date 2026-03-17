package br.com.xpinc.credit.servicecore.request;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RequestHandler$$ExternalSyntheticLambda0 implements Function0 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            RequestHandler.ColorUtilsCompanion();
            throw null;
        }
        RestfulRequestUnwrapper restfulRequestUnwrapperColorUtilsCompanion = RequestHandler.ColorUtilsCompanion();
        int i3 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return restfulRequestUnwrapperColorUtilsCompanion;
    }
}
