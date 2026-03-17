package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.viewmodel;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeAction;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.state.InvestmentAccountHomeWithoutActivationIntent;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeWithoutActivationViewModel$composeState$1 extends FunctionReferenceImpl implements Function1<InvestmentAccountHomeWithoutActivationIntent, Observable<InvestmentHomeAction>> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public final Observable<InvestmentHomeAction> IsEnabledMessageCompanion(InvestmentAccountHomeWithoutActivationIntent investmentAccountHomeWithoutActivationIntent) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationIntent, "");
            return InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion((InvestmentAccountHomeWithoutActivationViewModel) this.receiver, investmentAccountHomeWithoutActivationIntent);
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeWithoutActivationIntent, "");
        InvestmentAccountHomeWithoutActivationViewModel.IsEnabledMessageCompanion((InvestmentAccountHomeWithoutActivationViewModel) this.receiver, investmentAccountHomeWithoutActivationIntent);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Observable<InvestmentHomeAction> invoke(InvestmentAccountHomeWithoutActivationIntent investmentAccountHomeWithoutActivationIntent) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Observable<InvestmentHomeAction> observableIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeWithoutActivationIntent);
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return observableIsEnabledMessageCompanion;
    }

    InvestmentAccountHomeWithoutActivationViewModel$composeState$1(Object obj) {
        super(1, obj, InvestmentAccountHomeWithoutActivationViewModel.class, "intentToActionMapper", "intentToActionMapper(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/state/InvestmentAccountHomeWithoutActivationIntent;)Lio/reactivex/Observable;", 0);
    }
}
