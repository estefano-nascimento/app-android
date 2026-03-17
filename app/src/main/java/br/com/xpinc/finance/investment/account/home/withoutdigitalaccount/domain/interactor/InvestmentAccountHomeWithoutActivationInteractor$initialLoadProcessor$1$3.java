package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomeWithoutActivationInteractor$initialLoadProcessor$1$3 extends FunctionReferenceImpl implements Function1<InvestmentHomeResult, Observable<InvestmentHomeResult>> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final Observable<InvestmentHomeResult> IsEnabledMessage(InvestmentHomeResult investmentHomeResult) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentHomeResult, "");
        Observable<InvestmentHomeResult> observableIsEnabledMessageCompanion = InvestmentAccountHomeWithoutActivationInteractor.IsEnabledMessageCompanion((InvestmentAccountHomeWithoutActivationInteractor) this.receiver, investmentHomeResult);
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return observableIsEnabledMessageCompanion;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Observable<InvestmentHomeResult> invoke(InvestmentHomeResult investmentHomeResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Observable<InvestmentHomeResult> observableIsEnabledMessage = IsEnabledMessage(investmentHomeResult);
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return observableIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    InvestmentAccountHomeWithoutActivationInteractor$initialLoadProcessor$1$3(Object obj) {
        super(1, obj, InvestmentAccountHomeWithoutActivationInteractor.class, "FlutterError", "FlutterError(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;)Lio/reactivex/Observable;", 0);
    }
}
