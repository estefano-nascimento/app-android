package br.com.xpinc.credit.rotativeloan.presentation.feedback;

import br.com.xpinc.riskgenius.library.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanFeedbackActivity$setupError$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {(RotativeLoanFeedbackViewModel) this.receiver};
            int iColorUtils = R.drawable.ColorUtils();
            RotativeLoanFeedbackViewModel.IsEnabledMessageCompanion(R.drawable.ColorUtils(), -1886410355, R.drawable.ColorUtils(), R.drawable.ColorUtils(), iColorUtils, objArr, 1886410356);
            return;
        }
        Object[] objArr2 = {(RotativeLoanFeedbackViewModel) this.receiver};
        int iColorUtils2 = R.drawable.ColorUtils();
        RotativeLoanFeedbackViewModel.IsEnabledMessageCompanion(R.drawable.ColorUtils(), -1886410355, R.drawable.ColorUtils(), R.drawable.ColorUtils(), iColorUtils2, objArr2, 1886410356);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        throw null;
    }

    RotativeLoanFeedbackActivity$setupError$1(Object obj) {
        super(0, obj, RotativeLoanFeedbackViewModel.class, "FlutterError", "FlutterError()V", 0);
    }
}
