package br.com.xpinc.finance.activation.termsandcondition.domain;

import io.reactivex.SingleSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DigitalAccountTermsAndConditionsInteractor$$ExternalSyntheticLambda2 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ DigitalAccountTermsAndConditionsInteractor ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = DigitalAccountTermsAndConditionsInteractor.IsEnabledMessageCompanion(this.ColorUtils, (Boolean) obj);
        int i4 = IsEnabledMessage + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }
}
