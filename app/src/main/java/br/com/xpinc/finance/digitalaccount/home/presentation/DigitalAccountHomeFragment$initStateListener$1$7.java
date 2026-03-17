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
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$7 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.NavigateBy, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtils(DigitalAccountHomeState.NavigateBy navigateBy) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(navigateBy, "");
            DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, navigateBy}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 12176718, -12176718);
        } else {
            Intrinsics.checkNotNullParameter(navigateBy, "");
            DigitalAccountHomeFragment.IsEnabledMessage(new Object[]{(DigitalAccountHomeFragment) this.receiver, navigateBy}, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 12176718, -12176718);
            int i3 = 35 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.NavigateBy navigateBy) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(navigateBy);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return unit;
    }

    DigitalAccountHomeFragment$initStateListener$1$7(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$NavigateBy;)V", 0);
    }
}
