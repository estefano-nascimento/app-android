package br.com.xpinc.credit.rotativeloan.presentation.payment.partial;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanPaymentPartialActivity$handleError$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentPartialActivity.FlutterError((RotativeLoanPaymentPartialActivity) this.receiver);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError();
        if (i3 == 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    RotativeLoanPaymentPartialActivity$handleError$1(Object obj) {
        super(0, obj, RotativeLoanPaymentPartialActivity.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion()V", 0);
    }
}
