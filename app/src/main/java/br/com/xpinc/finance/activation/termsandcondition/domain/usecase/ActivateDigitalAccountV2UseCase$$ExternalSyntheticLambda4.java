package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import io.reactivex.SingleSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ActivateDigitalAccountV2UseCase$$ExternalSyntheticLambda4 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ ActivateDigitalAccountV2UseCase ColorUtilsCompanion;
    public final /* synthetic */ String IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = ActivateDigitalAccountV2UseCase.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage, (Boolean) obj);
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }
}
