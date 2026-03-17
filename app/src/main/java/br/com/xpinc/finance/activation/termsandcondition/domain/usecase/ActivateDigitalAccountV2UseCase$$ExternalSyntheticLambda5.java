package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ActivateDigitalAccountV2UseCase$$ExternalSyntheticLambda5 implements Function {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.FlutterError;
        if (i3 != 0) {
            return ActivateDigitalAccountV2UseCase.IsEnabledMessage(function1, obj);
        }
        ActivateDigitalAccountV2UseCase.IsEnabledMessage(function1, obj);
        throw null;
    }
}
