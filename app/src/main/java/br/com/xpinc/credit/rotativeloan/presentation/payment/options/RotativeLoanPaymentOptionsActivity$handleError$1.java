package br.com.xpinc.credit.rotativeloan.presentation.payment.options;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanPaymentOptionsActivity$handleError$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentOptionsActivity.IsEnabledMessage((RotativeLoanPaymentOptionsActivity) this.receiver);
        int i4 = FlutterError + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        throw null;
    }

    RotativeLoanPaymentOptionsActivity$handleError$1(Object obj) {
        super(0, obj, RotativeLoanPaymentOptionsActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion()V", 0);
    }
}
