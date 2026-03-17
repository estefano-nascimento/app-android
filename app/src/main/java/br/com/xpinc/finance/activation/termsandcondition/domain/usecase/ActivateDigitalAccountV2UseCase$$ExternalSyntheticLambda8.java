package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ActivateDigitalAccountV2UseCase$$ExternalSyntheticLambda8 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = ActivateDigitalAccountV2UseCase.FlutterError((XPDigitalAccountBody) obj);
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        int i5 = ColorUtilsCompanion + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return boolFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
