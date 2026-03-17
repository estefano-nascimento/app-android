package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$7 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState.UI.Portfolio, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtilsCompanion(InvestmentAccountHomeState.UI.Portfolio portfolio) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolio, "");
            InvestmentAccountHomeActivity.IsEnabledMessage((InvestmentAccountHomeActivity) this.receiver, portfolio);
            throw null;
        }
        Intrinsics.checkNotNullParameter(portfolio, "");
        InvestmentAccountHomeActivity.IsEnabledMessage((InvestmentAccountHomeActivity) this.receiver, portfolio);
        int i3 = ColorUtils + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState.UI.Portfolio portfolio) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(portfolio);
        if (i3 == 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    InvestmentAccountHomeActivity$setupObservers$1$7(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "onPortfolio", "onPortfolio(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Portfolio;)V", 0);
    }
}
