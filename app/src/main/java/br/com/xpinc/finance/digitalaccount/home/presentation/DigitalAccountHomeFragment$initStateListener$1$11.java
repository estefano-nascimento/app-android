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
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$11 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.ShowToast, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void ColorUtils(DigitalAccountHomeState.ShowToast showToast) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(showToast, "");
            DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, showToast}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1857555737, 1857555745);
        } else {
            Intrinsics.checkNotNullParameter(showToast, "");
            DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, showToast}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -1857555737, 1857555745);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.ShowToast showToast) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(showToast);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        throw null;
    }

    DigitalAccountHomeFragment$initStateListener$1$11(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowToast;)V", 0);
    }
}
