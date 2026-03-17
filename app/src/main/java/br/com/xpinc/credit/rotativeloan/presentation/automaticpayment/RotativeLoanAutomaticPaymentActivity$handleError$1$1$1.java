package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanAutomaticPaymentActivity$handleError$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ((RotativeLoanAutomaticPaymentViewModel) this.receiver).FlutterError();
        int i4 = FlutterError + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion();
        if (i3 == 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    RotativeLoanAutomaticPaymentActivity$handleError$1$1$1(Object obj) {
        super(0, obj, RotativeLoanAutomaticPaymentViewModel.class, "FlutterError", "FlutterError()V", 0);
    }
}
