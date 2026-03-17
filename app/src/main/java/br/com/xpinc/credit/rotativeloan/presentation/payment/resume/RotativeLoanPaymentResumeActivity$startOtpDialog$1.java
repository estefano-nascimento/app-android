package br.com.xpinc.credit.rotativeloan.presentation.payment.resume;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanPaymentResumeActivity$startOtpDialog$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ((RotativeLoanPaymentResumeViewModel) this.receiver).ColorUtils();
        int i4 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return unit;
    }

    RotativeLoanPaymentResumeActivity$startOtpDialog$1(Object obj) {
        super(0, obj, RotativeLoanPaymentResumeViewModel.class, "ColorUtils", "ColorUtils()V", 0);
    }
}
