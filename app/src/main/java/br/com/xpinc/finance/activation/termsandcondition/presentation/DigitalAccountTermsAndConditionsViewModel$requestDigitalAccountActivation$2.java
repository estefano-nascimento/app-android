package br.com.xpinc.finance.activation.termsandcondition.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsViewModel$requestDigitalAccountActivation$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            DigitalAccountTermsAndConditionsViewModel.FlutterError((DigitalAccountTermsAndConditionsViewModel) this.receiver, z);
            int i3 = 52 / 0;
        } else {
            DigitalAccountTermsAndConditionsViewModel.FlutterError((DigitalAccountTermsAndConditionsViewModel) this.receiver, z);
        }
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    DigitalAccountTermsAndConditionsViewModel$requestDigitalAccountActivation$2(Object obj) {
        super(1, obj, DigitalAccountTermsAndConditionsViewModel.class, "onRequestDigitalAccountActivationSuccess", "onRequestDigitalAccountActivationSuccess(Z)V", 0);
    }
}
