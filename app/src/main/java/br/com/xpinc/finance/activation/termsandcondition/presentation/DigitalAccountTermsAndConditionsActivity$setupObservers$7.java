package br.com.xpinc.finance.activation.termsandcondition.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsActivity$setupObservers$7 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void IsEnabledMessageCompanion(long j) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion((DigitalAccountTermsAndConditionsActivity) this.receiver, j);
            throw null;
        }
        DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion((DigitalAccountTermsAndConditionsActivity) this.receiver, j);
        int i3 = FlutterError + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Long l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(l.longValue());
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountTermsAndConditionsActivity$setupObservers$7(Object obj) {
        super(1, obj, DigitalAccountTermsAndConditionsActivity.class, "onShowOtpBottomSheetDialog", "onShowOtpBottomSheetDialog(J)V", 0);
    }
}
