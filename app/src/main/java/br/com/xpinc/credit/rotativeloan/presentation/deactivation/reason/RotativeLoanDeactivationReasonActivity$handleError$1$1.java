package br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanDeactivationReasonActivity$handleError$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ((RotativeLoanDeactivationReasonViewModel) this.receiver).FlutterError();
        int i4 = IsEnabledMessage + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    RotativeLoanDeactivationReasonActivity$handleError$1$1(Object obj) {
        super(0, obj, RotativeLoanDeactivationReasonViewModel.class, "fetchContent", "fetchContent()V", 0);
    }
}
