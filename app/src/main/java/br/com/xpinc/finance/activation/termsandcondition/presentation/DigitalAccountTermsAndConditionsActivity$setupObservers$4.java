package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.termsandcondition.domain.model.Activate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsActivity$setupObservers$4 extends FunctionReferenceImpl implements Function1<Activate, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(Activate activate) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(activate, "");
            DigitalAccountTermsAndConditionsActivity.FlutterError((DigitalAccountTermsAndConditionsActivity) this.receiver, activate);
            int i3 = 38 / 0;
        } else {
            Intrinsics.checkNotNullParameter(activate, "");
            DigitalAccountTermsAndConditionsActivity.FlutterError((DigitalAccountTermsAndConditionsActivity) this.receiver, activate);
        }
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Activate activate) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(activate);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountTermsAndConditionsActivity$setupObservers$4(Object obj) {
        super(1, obj, DigitalAccountTermsAndConditionsActivity.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate;)V", 0);
    }
}
