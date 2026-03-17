package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import br.com.xpinc.mobile.commons.mvp.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$6 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.ToggleEye, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(DigitalAccountHomeState.ToggleEye toggleEye) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(toggleEye, "");
        DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, toggleEye}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 85179812, -85179800);
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.ToggleEye toggleEye) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(toggleEye);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return unit;
    }

    DigitalAccountHomeFragment$initStateListener$1$6(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "FlutterError", "FlutterError(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ToggleEye;)V", 0);
    }
}
