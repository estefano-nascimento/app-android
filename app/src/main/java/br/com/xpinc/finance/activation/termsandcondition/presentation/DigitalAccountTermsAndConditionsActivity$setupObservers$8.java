package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.termsandcondition.presentation.model.DigitalAccountActivationResultVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsActivity$setupObservers$8 extends FunctionReferenceImpl implements Function1<DigitalAccountActivationResultVO, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void FlutterError(DigitalAccountActivationResultVO digitalAccountActivationResultVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountActivationResultVO, "");
        DigitalAccountTermsAndConditionsActivity.ColorUtils((DigitalAccountTermsAndConditionsActivity) this.receiver, digitalAccountActivationResultVO);
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountActivationResultVO digitalAccountActivationResultVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(digitalAccountActivationResultVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountTermsAndConditionsActivity$setupObservers$8(Object obj) {
        super(1, obj, DigitalAccountTermsAndConditionsActivity.class, "onSuccess", "onSuccess(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;)V", 0);
    }
}
