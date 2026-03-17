package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeAction;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult;
import io.reactivex.ObservableTransformer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/interactor/IInvestmentAccountHomeWithoutActivationInteractor;", "", "Lio/reactivex/ObservableTransformer;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeAction;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeResult;", "IsEnabledMessageCompanion", "()Lio/reactivex/ObservableTransformer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInvestmentAccountHomeWithoutActivationInteractor {
    ObservableTransformer<InvestmentHomeAction, InvestmentHomeResult> IsEnabledMessageCompanion();
}
