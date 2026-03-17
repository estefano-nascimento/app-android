package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$9 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState.UI.Section, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final void IsEnabledMessage(InvestmentAccountHomeState.UI.Section section) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(section, "");
        InvestmentAccountHomeActivity.IsEnabledMessage((InvestmentAccountHomeActivity) this.receiver, section);
        int i4 = FlutterError + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState.UI.Section section) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(section);
        if (i3 != 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    InvestmentAccountHomeActivity$setupObservers$1$9(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Section;)V", 0);
    }
}
