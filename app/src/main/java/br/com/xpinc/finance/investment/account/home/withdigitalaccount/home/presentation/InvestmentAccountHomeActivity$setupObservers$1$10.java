package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import com.google.android.gms.internal.gtm.zzqq;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeActivity$setupObservers$1$10 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeState, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public final void FlutterError(InvestmentAccountHomeState investmentAccountHomeState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeState, "");
            InvestmentAccountHomeActivity.IsEnabledMessage(new Object[]{(InvestmentAccountHomeActivity) this.receiver, investmentAccountHomeState}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -1585468243, 1585468256, zzqq.ColorUtilsCompanion());
            return;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeState, "");
        InvestmentAccountHomeActivity.IsEnabledMessage(new Object[]{(InvestmentAccountHomeActivity) this.receiver, investmentAccountHomeState}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -1585468243, 1585468256, zzqq.ColorUtilsCompanion());
        int i3 = 56 / 0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InvestmentAccountHomeState investmentAccountHomeState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(investmentAccountHomeState);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    InvestmentAccountHomeActivity$setupObservers$1$10(Object obj) {
        super(1, obj, InvestmentAccountHomeActivity.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;)V", 0);
    }
}
