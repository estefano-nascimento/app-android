package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ActivateDigitalAccountV2UseCase$$ExternalSyntheticLambda9 implements Function {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ActivateDigitalAccountV2UseCase.ColorUtils(this.IsEnabledMessage, obj);
        int i4 = FlutterError + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return boolColorUtils;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
