package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ActivateDigitalAccountV2UseCase$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) obj;
        if (i2 % 2 == 0) {
            return ActivateDigitalAccountV2UseCase.IsEnabledMessage(xPDigitalAccountBody);
        }
        ActivateDigitalAccountV2UseCase.IsEnabledMessage(xPDigitalAccountBody);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
