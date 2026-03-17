package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$4 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState.UI.FutureWithdrawalWidget, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessageCompanion(InvestmentAccountHomeState.UI.FutureWithdrawalWidget futureWithdrawalWidget) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(futureWithdrawalWidget, "");
            InvestmentAccountHomeActivity.IsEnabledMessageCompanion((InvestmentAccountHomeActivity) this.receiver, futureWithdrawalWidget);
        } else {
            Intrinsics.checkNotNullParameter(futureWithdrawalWidget, "");
            InvestmentAccountHomeActivity.IsEnabledMessageCompanion((InvestmentAccountHomeActivity) this.receiver, futureWithdrawalWidget);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState.UI.FutureWithdrawalWidget futureWithdrawalWidget) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(futureWithdrawalWidget);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 90 / 0;
        }
        int i5 = FlutterError + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    InvestmentAccountHomeActivity$setupObservers$1$4(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget;)V", 0);
    }
}
