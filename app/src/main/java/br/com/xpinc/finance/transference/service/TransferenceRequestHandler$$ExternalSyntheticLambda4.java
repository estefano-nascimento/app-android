package br.com.xpinc.finance.transference.service;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class TransferenceRequestHandler$$ExternalSyntheticLambda4 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyFlutterError = TransferenceRequestHandler.FlutterError((XPDigitalAccountResponse) obj);
        int i4 = IsEnabledMessage + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return xPDigitalAccountBodyFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
