package br.com.xpinc.credit.rotativeloan.presentation.payment.resume;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanPaymentResumeActivity$handleError$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ((RotativeLoanPaymentResumeViewModel) this.receiver).IsEnabledMessage();
        int i4 = ColorUtils + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    RotativeLoanPaymentResumeActivity$handleError$1(Object obj) {
        super(0, obj, RotativeLoanPaymentResumeViewModel.class, "IsEnabledMessage", "IsEnabledMessage()V", 0);
    }
}
