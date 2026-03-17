package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$3 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.ShowBalance, Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final void ColorUtils(DigitalAccountHomeState.ShowBalance showBalance) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(showBalance, "");
        DigitalAccountHomeFragment.IsEnabledMessageCompanion((DigitalAccountHomeFragment) this.receiver, showBalance);
        int i4 = ColorUtils + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.ShowBalance showBalance) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(showBalance);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountHomeFragment$initStateListener$1$3(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;)V", 0);
    }
}
