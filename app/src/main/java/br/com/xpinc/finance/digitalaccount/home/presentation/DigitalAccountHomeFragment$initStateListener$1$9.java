package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$9 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.ViewState, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final void FlutterError(DigitalAccountHomeState.ViewState viewState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(viewState, "");
            DigitalAccountHomeFragment.ColorUtils((DigitalAccountHomeFragment) this.receiver, viewState);
        } else {
            Intrinsics.checkNotNullParameter(viewState, "");
            DigitalAccountHomeFragment.ColorUtils((DigitalAccountHomeFragment) this.receiver, viewState);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.ViewState viewState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(viewState);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountHomeFragment$initStateListener$1$9(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "onViewState", "onViewState(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeState$ViewState;)V", 0);
    }
}
