package br.com.xpinc.finance.transference.service;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class TransferenceRequestHandler$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        XPDigitalAccountResponse xPDigitalAccountResponse = (XPDigitalAccountResponse) obj;
        if (i2 % 2 != 0) {
            return TransferenceRequestHandler.IsEnabledMessage(xPDigitalAccountResponse);
        }
        TransferenceRequestHandler.IsEnabledMessage(xPDigitalAccountResponse);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
