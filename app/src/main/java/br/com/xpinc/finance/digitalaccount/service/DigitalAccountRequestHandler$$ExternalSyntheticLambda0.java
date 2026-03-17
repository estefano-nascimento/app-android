package br.com.xpinc.finance.digitalaccount.service;

import br.com.xpinc.finance.digitalaccount.service.model.InsuranceAccountAndCardResponse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DigitalAccountRequestHandler$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = DigitalAccountRequestHandler.IsEnabledMessage((InsuranceAccountAndCardResponse) obj);
        int i4 = FlutterError + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return boolIsEnabledMessage;
        }
        throw null;
    }
}
