package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$1 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget, Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final void FlutterError(InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget digitalAccountBalanceWidget) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountBalanceWidget, "");
        InvestmentAccountHomeActivity.IsEnabledMessageCompanion((InvestmentAccountHomeActivity) this.receiver, digitalAccountBalanceWidget);
        int i4 = FlutterError + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget digitalAccountBalanceWidget) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(digitalAccountBalanceWidget);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    InvestmentAccountHomeActivity$setupObservers$1$1(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "onDigitalAccountWidget", "onDigitalAccountWidget(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget;)V", 0);
    }
}
