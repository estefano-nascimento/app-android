package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$6 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState.UI.Disclaimer, Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void ColorUtils(InvestmentAccountHomeState.UI.Disclaimer disclaimer) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(disclaimer, "");
        InvestmentAccountHomeActivity.FlutterError((InvestmentAccountHomeActivity) this.receiver, disclaimer);
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState.UI.Disclaimer disclaimer) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(disclaimer);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    InvestmentAccountHomeActivity$setupObservers$1$6(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "FlutterError", "FlutterError(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer;)V", 0);
    }
}
