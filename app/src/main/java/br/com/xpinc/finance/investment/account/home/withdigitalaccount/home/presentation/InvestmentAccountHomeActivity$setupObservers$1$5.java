package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$5 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState.UI.See, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void FlutterError(InvestmentAccountHomeState.UI.See see) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(see, "");
            InvestmentAccountHomeActivity.FlutterError((InvestmentAccountHomeActivity) this.receiver, see);
        } else {
            Intrinsics.checkNotNullParameter(see, "");
            InvestmentAccountHomeActivity.FlutterError((InvestmentAccountHomeActivity) this.receiver, see);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState.UI.See see) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(see);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    InvestmentAccountHomeActivity$setupObservers$1$5(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See;)V", 0);
    }
}
