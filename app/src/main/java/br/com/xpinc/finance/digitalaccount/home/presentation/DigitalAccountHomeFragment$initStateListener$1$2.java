package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$2 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.ShowBalance, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void FlutterError(DigitalAccountHomeState.ShowBalance showBalance) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(showBalance, "");
            DigitalAccountHomeFragment.IsEnabledMessageCompanion((DigitalAccountHomeFragment) this.receiver, showBalance);
        } else {
            Intrinsics.checkNotNullParameter(showBalance, "");
            DigitalAccountHomeFragment.IsEnabledMessageCompanion((DigitalAccountHomeFragment) this.receiver, showBalance);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.ShowBalance showBalance) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(showBalance);
        if (i3 == 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountHomeFragment$initStateListener$1$2(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "onBalance", "onBalance(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ShowBalance;)V", 0);
    }
}
