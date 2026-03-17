package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$5 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.Disclaimer, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtils(DigitalAccountHomeState.Disclaimer disclaimer) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(disclaimer, "");
        DigitalAccountHomeFragment.ColorUtilsCompanion((DigitalAccountHomeFragment) this.receiver, disclaimer);
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.Disclaimer disclaimer) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(disclaimer);
        if (i3 == 0) {
            return Unit.INSTANCE;
        }
        int i4 = 90 / 0;
        return Unit.INSTANCE;
    }

    DigitalAccountHomeFragment$initStateListener$1$5(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$Disclaimer;)V", 0);
    }
}
